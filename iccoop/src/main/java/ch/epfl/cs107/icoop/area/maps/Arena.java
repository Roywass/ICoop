package ch.epfl.cs107.icoop.area.maps;

import ch.epfl.cs107.icoop.actor.ElementalEntity;
import ch.epfl.cs107.icoop.actor.Key;
import ch.epfl.cs107.icoop.actor.Teleporter;
import ch.epfl.cs107.icoop.area.ICoopArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.List;

public class Arena extends ICoopArea {
    List<DiscreteCoordinates> teleporterOtherCell;

    @Override
    public DiscreteCoordinates [] getPlayerSpawnPosition() {
        return new DiscreteCoordinates [] {new DiscreteCoordinates(4,5), new DiscreteCoordinates(14,5)};
    }

    @Override
    public void createArea() {

        registerActor(new Background(this));
        registerActor(new Foreground(this));

        registerActor(new Key(this, Orientation.DOWN, new DiscreteCoordinates(9,16), ElementalEntity.Element.FIRE));
        registerActor(new Key(this, Orientation.DOWN, new DiscreteCoordinates(9,4), ElementalEntity.Element.WATER));


        DiscreteCoordinates [] coords = {new DiscreteCoordinates(9,8), new DiscreteCoordinates(9,10)};
        teleporterOtherCell = List.of(new DiscreteCoordinates(10,10));

        registerActor(new Teleporter(this, Orientation.DOWN, new DiscreteCoordinates(10,10), "Spawn", Logic.FALSE, coords, teleporterOtherCell));
    }

    @Override
    public String getTitle() {
        return "Arena";
    }
}
