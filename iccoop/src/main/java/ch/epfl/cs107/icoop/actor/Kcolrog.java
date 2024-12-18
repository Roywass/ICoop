package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class Kcolrog extends Foe{
    public Kcolrog(Area area, Orientation orientation, DiscreteCoordinates position){
        super(area, orientation, position);
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {

    }
    @Override
    public boolean isCellInteractable(){
        return true;
    }
}
