package ch.epfl.cs107.icoop.area.maps;


import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.area.ICoopArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;
import java.util.List;

/**
 * A specific ICoop area
 */
public final class Maze extends ICoopArea{
    List<DiscreteCoordinates> doorOtherCell;
    private final Staff staffFire = new Staff(this, Orientation.DOWN, new DiscreteCoordinates(13, 2), ElementalEntity.Element.FIRE);
    private final Staff staffWater = new Staff(this, Orientation.DOWN, new DiscreteCoordinates(8, 2), ElementalEntity.Element.WATER);

    /**
     * @return the player's spawn position in the area
     */
    @Override
    public DiscreteCoordinates [] getPlayerSpawnPosition() {
        return new DiscreteCoordinates [] {new DiscreteCoordinates(2,39), new DiscreteCoordinates(3,39)};
    }

    @Override
    protected void createArea() {

        registerActor(new Background(this));
        registerActor(new Foreground(this));

        DiscreteCoordinates [] coords = {new DiscreteCoordinates(4,5), new DiscreteCoordinates(14,15)};
        doorOtherCell = List.of(new DiscreteCoordinates(19, 7));
        registerActor(new Door(this, Orientation.DOWN, new DiscreteCoordinates(19, 6), "Arena", Logic.TRUE, coords, doorOtherCell));


        registerActor(new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(4,35),Logic.TRUE, "water_wall" ));
        registerActor(new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(4,36),Logic.TRUE, "water_wall" ));
        registerActor(new ElementalWall(this, Orientation.DOWN, new DiscreteCoordinates(5,24),Logic.TRUE, "water_wall" ));
        registerActor(new ElementalWall(this, Orientation.DOWN, new DiscreteCoordinates(6,24),Logic.TRUE, "water_wall" ));
        registerActor(new ElementalWall(this, Orientation.DOWN, new DiscreteCoordinates(8,4),Logic.TRUE, "water_wall" ));

        registerActor(new ElementalWall(this, Orientation.DOWN, new DiscreteCoordinates(2,34),Logic.TRUE, "fire_wall" ));
        registerActor(new ElementalWall(this, Orientation.DOWN, new DiscreteCoordinates(3,34),Logic.TRUE, "fire_wall" ));
        registerActor(new ElementalWall(this, Orientation.DOWN, new DiscreteCoordinates(13,4),Logic.TRUE, "fire_wall" ));

        registerActor(new Heart(this, Orientation.DOWN, new DiscreteCoordinates(15,18)));
        registerActor(new Heart(this, Orientation.DOWN, new DiscreteCoordinates(16,19)));
        registerActor(new Heart(this, Orientation.DOWN, new DiscreteCoordinates(14,19)));
        registerActor(new Heart(this, Orientation.DOWN, new DiscreteCoordinates(14,17)));
        registerActor(new Heart(this, Orientation.DOWN, new DiscreteCoordinates(16,17)));



        PressurePlate pressurePlate1 = new PressurePlate(this, Orientation.DOWN, new DiscreteCoordinates(6, 33));
        registerActor(pressurePlate1);

        ElementalWall w1F = new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(6,35), pressurePlate1, "fire_wall");
        ElementalWall w2F = new ElementalWall(this, Orientation.LEFT, new DiscreteCoordinates(6,36), pressurePlate1, "fire_wall");

        registerActor(w1F);
        registerActor(w2F);

        PressurePlate pressurePlate2 = new PressurePlate(this, Orientation.DOWN, new DiscreteCoordinates(9, 25));
        registerActor(pressurePlate2);
        ElementalWall w3F = new ElementalWall(this, Orientation.DOWN, new DiscreteCoordinates(8,21), pressurePlate2, "fire_wall");
        registerActor(w3F);

        registerActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12,33), 4));
        registerActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12,31),4));
        registerActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12,29), 4));
        registerActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12,27), 4));
        registerActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12,25), 4));
        registerActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(10,33), 4));
        registerActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(10,32), 4));
        registerActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(10,30), 4));
        registerActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(10,28), 4));
        registerActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(10,26), 4));

        registerActor(new BombFoe(this, Orientation.DOWN, new DiscreteCoordinates(5,15), 4));
        registerActor(new BombFoe(this, Orientation.DOWN, new DiscreteCoordinates(6,17), 4));
        registerActor(new BombFoe(this, Orientation.DOWN, new DiscreteCoordinates(10,17), 4));
        registerActor(new BombFoe(this, Orientation.DOWN, new DiscreteCoordinates(5,14), 4));

        registerActor(staffFire);
        registerActor(staffWater);

        registerActor(new Coin(this, Orientation.DOWN, new DiscreteCoordinates(19,6), 10));
        registerActor(new Coin(this, Orientation.DOWN, new DiscreteCoordinates(18,7), 10));
        registerActor(new Coin(this, Orientation.DOWN, new DiscreteCoordinates(17,6), 10));
        registerActor(new Coin(this, Orientation.DOWN, new DiscreteCoordinates(16,7), 10));
        registerActor(new Coin(this, Orientation.DOWN, new DiscreteCoordinates(15,6), 10));
        registerActor(new Coin(this, Orientation.DOWN, new DiscreteCoordinates(14,7), 10));


    }

    @Override
    public String getTitle() {
        return "Maze";
    }

    @Override
    public void addRock(int x, int y) {

    }

    @Override
    public void addObstacle(int x, int y) {

    }

    @Override
    public boolean isOn() {
        return staffFire.isOn() && staffWater.isOn();
    }

    @Override
    public boolean isOff() {
        return !isOn();
    }
}

