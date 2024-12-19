package ch.epfl.cs107.icoop.area.maps;

import ch.epfl.cs107.icoop.actor.Kcolrog;
import ch.epfl.cs107.icoop.actor.PNJ;
import ch.epfl.cs107.icoop.actor.Teleporter;
import ch.epfl.cs107.icoop.area.ICoopArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.ArrayList;
import java.util.Arrays;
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

        Kcolrog kcolrog = new Kcolrog(this, Orientation.UP, new DiscreteCoordinates(9, 14), 10);
        registerActor(kcolrog);

        List<DiscreteCoordinates> otherCell = List.of();
        DiscreteCoordinates [] coords = {new DiscreteCoordinates(5,10), new DiscreteCoordinates(7,100)};
        registerActor(new Teleporter(this, Orientation.DOWN, new DiscreteCoordinates(9,14), "Spawn", kcolrog, coords, otherCell));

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
        return false;
    }

    @Override
    public boolean isOff() {
        return false;
    }
}