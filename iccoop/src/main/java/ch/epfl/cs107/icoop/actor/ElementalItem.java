package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

abstract class ElementalItem extends ICoopCollectable implements ElementalEntity, Logic {
    private Element element;
    private ICoopPlayer player;


    public ElementalItem(Area area, Orientation orientation, DiscreteCoordinates position, Element element) {
        super(area, orientation, position);
        this.element = element;
    }

    @Override
    public boolean isOn(){
        return true;
    }

    @Override
    public boolean isOff(){
        return false;
    }

    public Element getElement(){
        return this.element;
    }
    public void leaveArea(){
        getOwnerArea().unregisterActor(this);
    }

}
