package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/**
 * The PressurePlate class represents a pressure plate, It activates or deactivates its logic
 */
public class PressurePlate extends AreaEntity implements ICoopInteractionVisitor, Logic {
    private final RPGSprite sprite;
    private Logic logic;


    /**
     * Constructors of a PressurePlate
     *
     *@param area (Area) The area in which the PressurePlate is located
     * @param orientation (Orientation) The orientation of the PressurePlate
     * @param position (DiscreteCoordinates) The position of the PressurePlate in the area
     */
    public PressurePlate(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);
        sprite = new RPGSprite("GroundPlateOff",1.f, 1.f, this);
        this.logic = Logic.TRUE;
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }
    @Override
    public boolean takeCellSpace() {
        return false;
    }

    @Override
    public boolean isCellInteractable() {
        return true;
    }

    @Override
    public boolean isViewInteractable() {
        return false;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    @Override
    public void draw(Canvas canvas) {
        sprite.draw(canvas);
    }

    /**
     * Deactivates the walls associated with the PressurePlate, setting its logic to false
     */
    public void desactivateWalls() {
        this.logic = Logic.FALSE;
    }
    /**
     * Activates the walls associated with the PressurePlate, setting its logic to true
     */
    public void activateWalls() {
        this.logic = Logic.TRUE;
    }
    /**
     * Returns the current logic state of the PressurePlate
     *
     * @return (Logic) the logic of the PressurePlate (TRUE or FALSE)
     */
    public Logic getLogic() {
        return logic;
    }

    @Override
    public boolean isOn() {
        return logic.isOn();
    }
    @Override
    public boolean isOff() {
        return logic.isOff();
    }
}
