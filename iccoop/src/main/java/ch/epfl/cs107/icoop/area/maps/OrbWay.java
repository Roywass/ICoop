package ch.epfl.cs107.icoop.area.maps;

import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.area.ICoopArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.Arrays;
import java.util.List;

/**
 * A specific ICoop area
 */
public final class OrbWay extends ICoopArea {
    private ICoopPlayer player;
    List<DiscreteCoordinates> doorOtherCell1;
    List<DiscreteCoordinates> doorOtherCell2;
    private PressurePlate pressurePlate1;
    private PressurePlate pressurePlate2;
    private List<ElementalWall> linkedWallsFire;
    private List<ElementalWall> linkedWallsWater;
    private Orb fireOrb = new Orb(this, Orientation.UP, new DiscreteCoordinates(17,12), Orb.OrbType.FIRE);
    private Orb waterOrb = new Orb(this, Orientation.UP, new DiscreteCoordinates(17,6), Orb.OrbType.WATER);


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
        registerActor(fireOrb);
        registerActor(waterOrb);

        pressurePlate1 = new PressurePlate(this, Orientation.DOWN, new DiscreteCoordinates(5,7));
        pressurePlate2 = new PressurePlate(this, Orientation.DOWN, new DiscreteCoordinates(5,10));
        registerActor(pressurePlate1);
        registerActor(pressurePlate2);

        ElementalWall w1F = new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(12,10), pressurePlate1, "fire_wall");
        ElementalWall w2F = new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(12,11), pressurePlate1, "fire_wall");
        ElementalWall w3F = new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(12,12), pressurePlate1, "fire_wall");
        ElementalWall w4F = new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(12,13), pressurePlate1, "fire_wall");
        ElementalWall w5F = new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(12,14), pressurePlate1, "fire_wall");

        registerActor(w1F);
        registerActor(w2F);
        registerActor(w3F);
        registerActor(w4F);
        registerActor(w5F);

        ElementalWall w1W = new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(12,4), pressurePlate2, "water_wall");
        ElementalWall w2W = new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(12,5), pressurePlate2, "water_wall");
        ElementalWall w3W = new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(12,6), pressurePlate2, "water_wall");
        ElementalWall w4W = new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(12,7), pressurePlate2, "water_wall");
        ElementalWall w5W = new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(12,8), pressurePlate2, "water_wall");

        registerActor(w1W);
        registerActor(w2W);
        registerActor(w3W);
        registerActor(w4W);
        registerActor(w5W);

        registerActor(new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(7,12), Logic.TRUE, "water_wall"));
        registerActor(new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(7,6), Logic.TRUE, "fire_wall"));

        linkedWallsFire = Arrays.asList(w1F, w2F, w3F, w4F, w5F);
        linkedWallsWater = Arrays.asList(w1W, w2W, w3W, w4W, w5W);


        registerActor(new Heart(this, Orientation.DOWN, new DiscreteCoordinates(8,4)));
        registerActor(new Heart(this, Orientation.DOWN, new DiscreteCoordinates(10,6)));
        registerActor(new Heart(this, Orientation.DOWN, new DiscreteCoordinates(5,13)));
        registerActor(new Heart(this, Orientation.DOWN, new DiscreteCoordinates(10,11)));
    }

    @Override
    public String getTitle() {
        return "OrbWay";
    }


    @Override
    public void addRock(int x, int y) {

    }

    @Override
    public void addObstacle(int x, int y) {

    }

    @Override
    public boolean isOn() {
        return fireOrb.isOn()&&waterOrb.isOn();
    }

    @Override
    public boolean isOff() {
        return !isOn();
    }
}
