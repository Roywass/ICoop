package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

abstract class ElementalItem extends ICoopCollectable implements ElementalEntity, Logic {
    private final Element element;
    private Logic logic;

    /**
     * Constructor for ElementalItem.
     *
     * @param area (Area) The area where the item is placed
     * @param orientation (Orientation) The initial orientation of the item
     * @param position (DiscreteCoordinates) The position of the item in the area
     * @param element (Element) The element associated with the item
     */
    public ElementalItem(Area area, Orientation orientation, DiscreteCoordinates position, Element element) {
        super(area, orientation, position);
        this.element = element;
        this.logic = Logic.FALSE;
    }
    @Override
    public Element getElement(){
        return this.element;
    }

    /**
     * Sets the logic state to true.
     */
    public void setLogicTrue(){
        this.logic = Logic.TRUE;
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
