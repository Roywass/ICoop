package ch.epfl.cs107.icoop.area.maps;



import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.area.ICoopArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;
import java.util.List;

import java.util.ArrayList;

/**
 * A specific ICoop area
 */
public final class Spawn extends ICoopArea {
    private ICoopPlayer player;
    List<DiscreteCoordinates> otherCell;

    /**
     * @return the player's spawn position in the area
     */
    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        if(player.getElement() == ElementalEntity.Element.WATER){
            return new DiscreteCoordinates(14, 6);
        } else if (player.getElement() == ElementalEntity.Element.FIRE) {
            return new DiscreteCoordinates(13, 6);
        }
        return new DiscreteCoordinates(-1, -1);
    }

    @Override
    protected void createArea() {

        registerActor(new Background(this));
        registerActor(new Foreground(this));
        otherCell = List.of(new DiscreteCoordinates(19, 16));
        DiscreteCoordinates [] coords = {new DiscreteCoordinates(1,12), new DiscreteCoordinates(1,5)};
        registerActor(new Door(this, Orientation.DOWN, new DiscreteCoordinates(19, 15), "OrbWay", Logic.TRUE, coords , otherCell));
        registerActor(new Rock(this, Orientation.DOWN, new DiscreteCoordinates(10,10)));
        registerActor(new Obstacle(this, Orientation.UP, new DiscreteCoordinates(10,9)));
        registerActor(new Explosives(this, Orientation.UP, new DiscreteCoordinates(10,8)));
    }

    @Override
    public String getTitle() {
        return "Spawn";
    }

}
