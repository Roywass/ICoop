package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.actor.CollectableAreaEntity;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

/**
 * Abstract class representing a collectable item in the ICoop game
 */
abstract class ICoopCollectable extends CollectableAreaEntity implements Interactable {

    /**
     * Default constructor for ICoopCollectable.
     *
     * @param area (Area): The area to which the collectable belongs
     * @param orientation (Orientation): The initial orientation of the collectable
     * @param position (DiscreteCoordinates): The initial position of the collectable in the area
     */
    public ICoopCollectable(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);

    }
    @Override
    public boolean takeCellSpace() {
        return false;
    }

    @Override
    public boolean isCellInteractable() {
        return !isCollected();
    }

    @Override
    public boolean isViewInteractable() {
        return false;
    }
    /**
     * Unregisters the collectable from the owner area.
     */
    public void leaveArea(){
        getOwnerArea().unregisterActor(this);
    }

}
