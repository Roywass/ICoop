package ch.epfl.cs107.icoop.area.maps;

import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.area.ICoopArea;
import ch.epfl.cs107.icoop.area.ICoopBehavior;

import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.List;

public class Arena extends ICoopArea {
    List<DiscreteCoordinates> teleporterOtherCell;
    Logic keyCombined;



    @Override
    public DiscreteCoordinates [] getPlayerSpawnPosition() {
        return new DiscreteCoordinates [] {new DiscreteCoordinates(4,5), new DiscreteCoordinates(14,5)};
    }

    @Override
    public void createArea() {

        registerActor(new Background(this));
        registerActor(new Foreground(this));

        Key keyRed = new Key(this, Orientation.DOWN,new DiscreteCoordinates(9,16), ElementalEntity.Element.FIRE);
        registerActor(keyRed);
        Key keyBlue =new Key(this, Orientation.DOWN, new DiscreteCoordinates(9,4), ElementalEntity.Element.WATER);
        registerActor(keyBlue);

        DiscreteCoordinates [] coords = {new DiscreteCoordinates(9,8), new DiscreteCoordinates(9,10)};
        teleporterOtherCell = List.of(new DiscreteCoordinates(10,10));

        keyCombined = new Logic() {
            @Override
            public boolean isOn() {
                return keyRed.isOn() && keyBlue.isOn(); // Les deux clés doivent être activées
            }

            @Override
            public boolean isOff() {
                return !isOn();
            }

            @Override
            public float getIntensity() {
                return isOn() ? 1.0f : 0.0f;
            }
        };


        registerActor(new Teleporter(this, Orientation.DOWN, new DiscreteCoordinates(10,10), "Spawn", keyCombined, coords, teleporterOtherCell));
    }

    @Override
    public String getTitle() {
        return "Arena";
    }

    @Override
    public void addRock(int x, int y) {
        registerActor(new Rock(this, Orientation.DOWN, new DiscreteCoordinates(x,y)));
    }

    @Override
    public void addObstacle(int x, int y) {
        registerActor(new Obstacle(this, Orientation.DOWN, new DiscreteCoordinates(x,y)));
    }
}
