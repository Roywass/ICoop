package ch.epfl.cs107.icoop.area.maps;



import ch.epfl.cs107.icoop.KeyBindings;
import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.area.ICoopArea;
import ch.epfl.cs107.icoop.handler.DialogHandler;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.And;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Keyboard;

import java.util.List;

import java.util.ArrayList;

/**
 * A specific ICoop area
 */
public final class Spawn extends ICoopArea {
    private ICoopPlayer player;
    private DialogHandler dialog ;
    List<DiscreteCoordinates> otherCell1;
    List<DiscreteCoordinates> otherCell2;
    List<DiscreteCoordinates> otherCell3;
    private Logic logic;

    public Spawn(DialogHandler dialog, Logic logic) {
        this.dialog = dialog;
        this.logic = logic;
    }

    /**
     * @return the player's spawn position in the area
     */
    @Override
    public DiscreteCoordinates [] getPlayerSpawnPosition() {
        return new DiscreteCoordinates [] {new DiscreteCoordinates(13,6), new DiscreteCoordinates(14,6)};
    }

    @Override
    protected void createArea() {

        registerActor(new Background(this));
        registerActor(new Foreground(this));
        otherCell1 = List.of(new DiscreteCoordinates(19, 16));
        DiscreteCoordinates [] coords1 = {new DiscreteCoordinates(1,12), new DiscreteCoordinates(1,5)};
        registerActor(new Door(this, Orientation.DOWN, new DiscreteCoordinates(19, 15), "OrbWay", Logic.TRUE, coords1 , otherCell1));
        otherCell2 = List.of(new DiscreteCoordinates(5,0));
        DiscreteCoordinates [] coords2 = {new DiscreteCoordinates(2,39), new DiscreteCoordinates(3,39)};
        registerActor(new Door(this, Orientation.DOWN, new DiscreteCoordinates(4,0), "Maze", Logic.TRUE, coords2 , otherCell2));
        registerActor(new Rock(this, Orientation.DOWN, new DiscreteCoordinates(10,10)));
        registerActor(new Explosives(this, Orientation.UP, new DiscreteCoordinates(11,10)));
        registerActor(new Explosives(this, Orientation.DOWN, new DiscreteCoordinates(12,10)));

        otherCell3 = List.of();
        DiscreteCoordinates [] coords3 = {new DiscreteCoordinates(9,5), new DiscreteCoordinates(10,5)};
        registerActor(new DoorDialog(this, Orientation.DOWN, new DiscreteCoordinates(6,11), "SanctumEntrance", Logic.TRUE, coords3, otherCell3, logic));

        registerActor(new Coin(this, Orientation.DOWN, new DiscreteCoordinates(10,7), 10));
        registerActor(new Coin(this, Orientation.DOWN, new DiscreteCoordinates(11,7), 1));

        registerActor(new Buisson(this, Orientation.DOWN, new DiscreteCoordinates(4,4), "Snow_christmass_tree3"));
        registerActor(new Buisson(this, Orientation.DOWN, new DiscreteCoordinates(5,4), "Snow_christmass_tree3"));

        registerActor(new PNJ(this, Orientation.DOWN, new DiscreteCoordinates(13,16)));
        registerActor(new Buisson(this, Orientation.DOWN, new DiscreteCoordinates(11,16), "Snow_christmass_tree3"));
        registerActor(new Buisson(this, Orientation.DOWN, new DiscreteCoordinates(15,16), "Snow_christmass_tree3"));
        registerActor(new Buisson(this, Orientation.DOWN, new DiscreteCoordinates(13,17), "Snow_christmass_tree3"));


        dialog.publish(new Dialog("welcome"));
    }

    @Override
    public String getTitle() {
        return "Spawn";
    }

    @Override
    public void addRock(int x, int y) {
    }

    @Override
    public void addObstacle(int x, int y) {
    }

    @Override
    public boolean isOff() {
        return false;
    }

    @Override
    public boolean isOn() {
        return false;
    }
}