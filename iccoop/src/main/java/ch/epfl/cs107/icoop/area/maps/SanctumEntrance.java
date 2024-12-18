package ch.epfl.cs107.icoop.area.maps;

import ch.epfl.cs107.icoop.actor.Door;
import ch.epfl.cs107.icoop.area.ICoopArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.List;

public class SanctumEntrance extends ICoopArea {
    private List<DiscreteCoordinates> otherCell;

    @Override
    public DiscreteCoordinates[] getPlayerSpawnPosition() {
        return new DiscreteCoordinates [] {new DiscreteCoordinates(9,5), new DiscreteCoordinates(10,5)};
    }

    @Override
    protected void createArea() {

        registerActor(new Background(this));

        otherCell = List.of(new DiscreteCoordinates(9,1));
        DiscreteCoordinates [] coords = {new DiscreteCoordinates(5,10), new DiscreteCoordinates(7,10)};
        registerActor(new Door(this, Orientation.DOWN, new DiscreteCoordinates(10,1), "Spawn", Logic.TRUE, coords , otherCell));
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