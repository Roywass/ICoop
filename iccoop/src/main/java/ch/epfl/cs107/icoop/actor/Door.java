package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.ArrayList;
import java.util.List;

/**
 * A Door is a door for the ICoop game.
 */
public class Door extends AreaEntity implements ICoopInteractionVisitor {
    private DiscreteCoordinates[] coordinates;
    protected Logic signal;
    private List<DiscreteCoordinates> otherCell;
    private String destination;

    public Door( Area area, Orientation orientation, DiscreteCoordinates cellPrincipale, String destination, Logic signal, DiscreteCoordinates [] coordinates, List<DiscreteCoordinates> otherCell ) {
        super(area, orientation, cellPrincipale);
        this.coordinates = coordinates;
        this.signal = signal;
        this.destination = destination;
        this.otherCell = otherCell;
    }
    public DiscreteCoordinates[] getCoordinates() {return coordinates;}

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        List<DiscreteCoordinates> allCells = new ArrayList<>(otherCell);
        allCells.add(getCurrentMainCellCoordinates());
        return allCells;
    }

    public String getDestination() {
        return this.destination;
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
}
