package ch.epfl.cs107.icoop;


import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.area.ICoopArea;
import ch.epfl.cs107.icoop.area.maps.*;
import ch.epfl.cs107.icoop.handler.DialogHandler;
import ch.epfl.cs107.play.areagame.AreaGame;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.MultipleAnd;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.window.Window;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;


/**
 * The main class for the ICoop game
 */
public class ICoop extends AreaGame implements DialogHandler {

    private ICoopPlayer playerFire;
    private ICoopPlayer playerWater;
    private CenterOfMass centerOfMass;
    public static float DEFAULT_SCALE_FACTOR = 20.f;
    private Dialog dialogActif= null;
    private boolean verifDialogUpdate = true;
    private Arena arena = new Arena();
    private Maze maze = new Maze();
    private OrbWay orbWay = new OrbWay();
    private SanctumEntrance sanctumEntrance = new SanctumEntrance();
    private Spawn spawn = new Spawn(this, new MultipleAnd(orbWay, maze, arena ));


    /**
     * Add all the ICoop areas
     */
    private void createAreas() {
        addArea(spawn);
        addArea(orbWay);
        addArea(maze);
        addArea(sanctumEntrance);
        addArea(arena);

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
            initArea();
            centerOfMass = new CenterOfMass(playerFire, playerWater);
            centerOfMass.centerCamera(getCurrentArea());
            return true;
        }
        return false;
    }

    /**
     * Updates the game state, handling player interactions, area transitions, dialog updates,
     * camera scaling, and resets for the game or the current area.
     *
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
        Keyboard keyboard = getCurrentArea().getKeyboard();
        if(keyboard.get(KeyBindings.RESET_GAME).isPressed()){
            getCurrentArea().unregisterActor(playerFire);
            getCurrentArea().unregisterActor(playerWater);
            arena = new Arena();
            maze = new Maze();
            orbWay = new OrbWay();
            sanctumEntrance = new SanctumEntrance();
            spawn = new Spawn(this, new MultipleAnd(orbWay, maze, arena ));
            begin(getWindow(), getFileSystem());
            verifDialogUpdate = true;
        }
        if(keyboard.get(KeyBindings.RESET_AREA).isPressed() || playerFire.getHealth().isOff() || playerWater.getHealth().isOff()) {
            getCurrentArea().begin(getWindow(), getFileSystem());
            playerFire.getHealth().resetHealth();
            playerWater.getHealth().resetHealth();
            playerWater.setTimerImmune(0);
            playerFire.setTimerImmune(0);
            playerFire.enterArea(getCurrentArea(), ((ICoopArea) getCurrentArea()).getPlayerSpawnPosition()[0]);
            playerWater.enterArea(getCurrentArea(), ((ICoopArea) getCurrentArea()).getPlayerSpawnPosition()[1]);
            centerOfMass = new CenterOfMass(playerFire, playerWater);
            centerOfMass.centerCamera(getCurrentArea());
            dialogActif = null;
        }


        Vector position_playerA = playerFire.getPosition();
        Vector position_playerB = playerWater.getPosition();
        float distance = (position_playerA.sub(position_playerB)).getLength();

        float cameraScaleFactor = (float) Math.max(DEFAULT_SCALE_FACTOR, DEFAULT_SCALE_FACTOR * 0.75 + distance / 2);
        setCameraScaleFactor(cameraScaleFactor);

        if (verifDialogUpdate || playerFire.getDialogueFin() || playerWater.getDialogueFin()) {
            super.update(deltaTime);
            verifDialogUpdate = false;
            playerFire.clearDialogueFin();
            playerWater.clearDialogueFin();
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

    /**
     * Sets the active dialog
     * @param dialog (Dialog): the dialog to display, Not null
     */
    public void setActiveDialog(Dialog dialog) {
        dialogActif = dialog;
    }

    private void initArea() {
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

    /**
     * Plays background music in a continuous loop
     * Exceptions handled
     * - {@link UnsupportedAudioFileException}: Triggered if the audio format is unsupported
     * - {@link IOException}: Triggered if the file is not found or cannot be read
     * - {@link LineUnavailableException}: Triggered if the audio line cannot be accessed
     */
    public static void jouerMusiqueDeFond() {
        try {

            File audioFile = new File("iccoop\\src\\main\\resources\\background_sound.wav");
            if (!audioFile.exists()) {
                throw new IOException("Fichier audio introuvable : " + audioFile.getPath());
            }


            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(audioFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);

            // Put the music in loop
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (UnsupportedAudioFileException e) {

            // If the file format is not supported
            System.out.println("Le fichier audio n'est pas au format supporté (priorisé format wav)");
        } catch (IOException e) {

            // If the file can't be read
            System.out.println("Impossible de lire le fichier audio");
        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        }
    }
}
