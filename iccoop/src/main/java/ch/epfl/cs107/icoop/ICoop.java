package ch.epfl.cs107.icoop;


import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.area.ICoopArea;
import ch.epfl.cs107.icoop.area.maps.Maze;
import ch.epfl.cs107.icoop.area.maps.OrbWay;
import ch.epfl.cs107.icoop.area.maps.Spawn;
import ch.epfl.cs107.icoop.handler.DialogHandler;
import ch.epfl.cs107.play.areagame.AreaGame;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.window.Window;



public class ICoop extends AreaGame implements DialogHandler {

    private final String[] areas = {"Spawn", "OrbWay"};
    private ICoopPlayer playerFire;
    private ICoopPlayer playerWater;
    private int areaIndex;
    private CenterOfMass centerOfMass;
    public static float DEFAULT_SCALE_FACTOR = 19.f;
    private Explosives explosives;
    private Dialog dialogActif= null;
    private boolean verif = true;
    private Door door;


    /**
     * Add all the ICoop areas
     */

    private void createAreas() {
        addArea(new Spawn(this));
        addArea(new OrbWay());
        addArea(new Maze());
    }

    /**
     * @param window (Window): display context. Not null
     * @param fileSystem (FileSystem): given file system. Not null
     * @return true if the game begins properly
     */
    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            createAreas();
            areaIndex = 0;
            initArea(areas[areaIndex]);
            centerOfMass = new CenterOfMass(playerFire, playerWater);
            centerOfMass.centerCamera(getCurrentArea());
            return true;
        }
        return false;
    }

    /**
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     */
    @Override
    public void update(float deltaTime) {
        if(playerWater.getInDoor() || playerFire.getInDoor()) {
            if(playerWater.getInDoor()) {
                changeArea(playerWater.getPassedDoor());
            } else if (playerFire.getInDoor()) {
                changeArea(playerFire.getPassedDoor());
            }
        }
        if(playerFire.getbombIsActivated() || playerWater.getbombIsActivated()) {
            if(playerFire.getbombIsActivated()) {
                explosives = playerFire.getBombActivated();
                explosives.isActivated();
            }
            if(playerWater.getbombIsActivated()) {
                explosives = playerWater.getBombActivated();
                explosives.isActivated();
            }
            if(explosives.getTimer2() <= 0){
                explosives.leaveArea();
                explosives.clearBrokenRock();
                playerFire.clearBombActivated();
                playerWater.clearBombActivated();
                playerWater.clearBombIsActivated();
                playerFire.clearBombIsActivated();
            }
        }
        Keyboard keyboard = getCurrentArea().getKeyboard();
        if(keyboard.get(KeyBindings.RESET_GAME).isPressed()){
            begin(getWindow(), getFileSystem());
            verif = true;
        }
        if(keyboard.get(KeyBindings.RESET_AREA).isPressed() || playerFire.getHealth().isOff() || playerWater.getHealth().isOff()) {
            getCurrentArea().begin(getWindow(), getFileSystem());
            playerFire.getHealth().resetHealth();
            playerWater.getHealth().resetHealth();
            playerWater.setTimerImmune(0);
            playerFire.setTimerImmune(0);
            playerFire.enterArea(getCurrentArea(), ((ICoopArea) getCurrentArea()).getPlayerSpawnPosition()[0]);
            playerWater.enterArea(getCurrentArea(), ((ICoopArea) getCurrentArea()).getPlayerSpawnPosition()[1]);
            dialogActif = null;

        }

        if(playerFire.getOnPressurePlate() || playerWater.getOnPressurePlate()) {
            if(playerFire.getOnPressurePlate() && playerWater.getOnPressurePlate()){
                playerFire.getPressurePlate().desactivateWalls();
                playerWater.getPressurePlate().desactivateWalls();
            }

            else if(playerFire.getOnPressurePlate() && !playerWater.getOnPressurePlate()) {
                playerFire.getPressurePlate().desactivateWalls();
                if(playerWater.getPressurePlate() != null){
                    playerWater.getPressurePlate().activateWalls();
                }
            }
            else if(playerWater.getOnPressurePlate() && !playerFire.getOnPressurePlate()) {
                playerWater.getPressurePlate().desactivateWalls();
                if(playerFire.getPressurePlate() != null){
                    playerFire.getPressurePlate().activateWalls();
                }
            }
        }
        else{
            if(playerFire.getPressurePlate() != null && playerWater.getPressurePlate() != null){
                playerWater.getPressurePlate().activateWalls();
                playerFire.getPressurePlate().activateWalls();
            }
            else if(playerFire.getPressurePlate() != null){
                playerFire.getPressurePlate().activateWalls();
            }
            else if (playerWater.getPressurePlate() != null) {
                playerWater.getPressurePlate().activateWalls();
            }
        }
        playerWater.clearOnPressurePlate();
        playerFire.clearOnPressurePlate();

        Vector position_playerA = playerFire.getPosition();
        Vector position_playerB = playerWater.getPosition();
        float distance = (position_playerA.sub(position_playerB)).getLength();

        float cameraScaleFactor = (float) Math.max(DEFAULT_SCALE_FACTOR, DEFAULT_SCALE_FACTOR * 0.75 + distance / 2);
        setCameraScaleFactor(cameraScaleFactor);

        if (verif){
            super.update(deltaTime);
            verif = false;
        }
        else {
            if (!(dialogActif == null)) {
                dialogActif.draw(getWindow());
                if (keyboard.get(KeyBindings.NEXT_DIALOG).isPressed()) {
                    dialogActif.update(deltaTime);
                }
                if (dialogActif.isCompleted()) {
                    dialogActif = null;
                }
            } else {
                super.update(deltaTime);
            }
        }



    }

    @Override
    public void end() {
    }
    public void setActiveDialog(Dialog dialog) {
        dialogActif = dialog;
    }

    /**
     * sets the area named `areaKey` as current area in the game ICoop
     * @param areaKey (String) title of an area
     */
    private void initArea(String areaKey) {
        ICoopArea area = (ICoopArea) setCurrentArea("Spawn", true);
        DiscreteCoordinates coordsFire = new DiscreteCoordinates(13, 6);
        DiscreteCoordinates coordsWater = new DiscreteCoordinates(14,6);
        playerFire = new ICoopPlayer(area, Orientation.DOWN, coordsFire, "icoop/player", ElementalEntity.Element.FIRE, this);
        playerWater = new ICoopPlayer(area, Orientation.DOWN, coordsWater, "icoop/player2", ElementalEntity.Element.WATER, this);
        playerFire.enterArea(area, coordsFire);
        playerWater.enterArea(area, coordsWater);
    }

    /**
     * switches from one area to the other
     * the player is healed when moving to a new area
     */
    private void changeArea(Door door) {
        playerFire.leaveArea();
        playerWater.leaveArea();
        ICoopArea currentArea = (ICoopArea) setCurrentArea(door.getDestination(), false);
        playerFire.enterArea(currentArea, door.getCoordinates()[0]);
        playerWater.enterArea(currentArea, door.getCoordinates()[1]);
        playerFire.clearPassedDoor();
        playerFire.clearInDoor();
        playerWater.clearPassedDoor();
        playerWater.clearInDoor();
        centerOfMass = new CenterOfMass(playerFire, playerWater);
        centerOfMass.centerCamera(getCurrentArea());
    }

    @Override
    public void publish(Dialog dialog) {
        setActiveDialog(dialog);
    }

    private void setCameraScaleFactor(float cameraScaleFactor) {
        ICoopArea currentArea = (ICoopArea) getCurrentArea();
        currentArea.setCameraScaleFactor(cameraScaleFactor);
    }

    @Override
    public String getTitle() {
        return "ICoop";
    }
}
