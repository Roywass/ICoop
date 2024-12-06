package ch.epfl.cs107.icoop.area.maps;

import ch.epfl.cs107.icoop.actor.Door;
import ch.epfl.cs107.icoop.actor.ElementalEntity;
import ch.epfl.cs107.icoop.actor.ICoopPlayer;
import ch.epfl.cs107.icoop.actor.Orb;
import ch.epfl.cs107.icoop.area.ICoopArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.List;

/**
 * A specific ICoop area
 */
public final class OrbWay extends ICoopArea {
    private ICoopPlayer player;
    List<DiscreteCoordinates> doorOtherCell1;
    List<DiscreteCoordinates> doorOtherCell2;
    /**
     * @return the player's spawn position in the area
     */
    @Override
    public DiscreteCoordinates [] getPlayerSpawnPosition() {
        return new DiscreteCoordinates [] {new DiscreteCoordinates(1,12), new DiscreteCoordinates(1,5)};
    }

    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        DiscreteCoordinates [] coords = {new DiscreteCoordinates(18,16), new DiscreteCoordinates(18,15)};
        doorOtherCell1 = List.of(new DiscreteCoordinates(0, 12), new DiscreteCoordinates(0,13), new DiscreteCoordinates(0,11), new DiscreteCoordinates(0,10));
        registerActor(new Door(this, Orientation.DOWN, new DiscreteCoordinates(0, 14), "Spawn", Logic.TRUE, coords, doorOtherCell1));
        doorOtherCell2 = List.of(new DiscreteCoordinates(0, 4), new DiscreteCoordinates(0,5), new DiscreteCoordinates(0,6), new DiscreteCoordinates(0,7));
        registerActor(new Door(this, Orientation.DOWN, new DiscreteCoordinates(0, 8), "Spawn", Logic.TRUE, coords, doorOtherCell2));
        registerActor(new Orb(this, Orientation.UP, new DiscreteCoordinates(17,12), Orb.OrbType.FIRE));
        registerActor(new Orb(this, Orientation.UP, new DiscreteCoordinates(17,6), Orb.OrbType.WATER));

    }

    @Override
    public String getTitle() {
        return "OrbWay";
    }

}
