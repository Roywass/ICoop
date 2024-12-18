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
    private final DiscreteCoordinates[] coordinates;
    protected Logic signal;
    private final List<DiscreteCoordinates> otherCell;
    private final String destination;

    /**
     * Create a new Door instance
     *
     * @param area (Area) area to which the door belongs
     * @param orientation (Orientation) the initial orientation of the door
     * @param cellPrincipale (DiscreteCoordinates) the main position in the grid
     * @param destination (String) areaKey where the door sends
     * @param signal (Logic) if the door is activated
     * @param coordinates (DiscreteCoordinates[]) The positions of players upon arrival
     * @param otherCell (List<DiscreteCoordinates>) Additional cells occupied by the door
     */
    public Door( Area area, Orientation orientation, DiscreteCoordinates cellPrincipale, String destination, Logic signal, DiscreteCoordinates [] coordinates, List<DiscreteCoordinates> otherCell ) {
        super(area, orientation, cellPrincipale);
        this.coordinates = coordinates;
        this.signal = signal;
        this.destination = destination;
        this.otherCell = otherCell;
    }


    /**
     * @return (DiscreteCoordinates[]): An array of discrete coordinates
     * representing the destination positions for players.
     */
    public DiscreteCoordinates[] getCoordinates() {return coordinates;}

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        List<DiscreteCoordinates> allCells = new ArrayList<>(otherCell);
        allCells.add(getCurrentMainCellCoordinates());
        return allCells;
    }


    /**
     * @return (String): The areaKey to which this door leads
     */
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
