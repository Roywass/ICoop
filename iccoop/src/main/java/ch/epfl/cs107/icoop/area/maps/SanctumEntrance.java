package ch.epfl.cs107.icoop.area.maps;

import ch.epfl.cs107.icoop.actor.DoorDialog;
import ch.epfl.cs107.icoop.actor.Kcolrog;
import ch.epfl.cs107.icoop.actor.PNJ;
import ch.epfl.cs107.icoop.area.ICoopArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;


import java.util.List;

/**
 * Represents the SanctumEntrance area in the game.
 */
public class SanctumEntrance extends ICoopArea {

    @Override
    public DiscreteCoordinates[] getPlayerSpawnPosition() {
        return new DiscreteCoordinates [] {new DiscreteCoordinates(9,5), new DiscreteCoordinates(10,5)};
    }

    @Override
    protected void createArea() {

        registerActor(new Background(this));

        Kcolrog kcolrog = new Kcolrog(this, Orientation.UP, new DiscreteCoordinates(9, 14), 100);
        registerActor(kcolrog);

        List<DiscreteCoordinates> otherCell = List.of(new DiscreteCoordinates(10,14));
        DiscreteCoordinates [] coords = {new DiscreteCoordinates(5,10), new DiscreteCoordinates(7,10)};
        registerActor(new DoorDialog(this, Orientation.DOWN, new DiscreteCoordinates(9,14), "Spawn", TRUE , coords, otherCell, kcolrog));

        registerActor(new PNJ(this, Orientation.RIGHT, new DiscreteCoordinates(6,6), "sanctum_pas_echange", "sanctum_echange",true));

    }

    @Override
    public String getTitle() {
        return "SanctumEntrance";
    }

    @Override
    public void addRock(int x, int y) {}

    @Override
    public void addObstacle(int x, int y) {}

    @Override
    public boolean isOn() {
        return true;
    }

    @Override
    public boolean isOff() {
        return false;
    }

}