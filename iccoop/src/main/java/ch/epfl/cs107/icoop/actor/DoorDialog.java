package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.List;

/**
 * Represents a Door that provides dialogues based on its activation state
 */
public class DoorDialog extends Door implements ICoopInteractionVisitor {
    private final Logic logicDialog;

    /**
     * Create a new DoorDialogue instance
     *
     * @param area (Area) area to which the door belongs
     * @param orientation (Orientation) the initial orientation of the door
     * @param cellPrincipale (DiscreteCoordinates) the main position in the grid
     * @param destination (String) areaKey where the door sends
     * @param signal (Logic) if the door is activated
     * @param coordinates (DiscreteCoordinates[]) The positions of players upon arrival
     * @param otherCell (List<DiscreteCoordinates>) Additional cells occupied by the door
     */
    public DoorDialog(Area area, Orientation orientation, DiscreteCoordinates cellPrincipale, String destination, Logic signal, DiscreteCoordinates [] coordinates, List<DiscreteCoordinates> otherCell, Logic logicDialog ) {
        super(area, orientation, cellPrincipale, destination, signal, coordinates, otherCell);
        this.logicDialog = logicDialog;
    }

    /**
     * Gets the dialogue associated with the door's current state.
     *
     * @return (Dialog) "key_required" if the logic is off, otherwise "victory"
     */
    public Dialog getDialogue() {
        if(logicDialog.isOff()) {
            return new Dialog("key_required");
        }
        else {
            return new Dialog("victory");
        }
    }

    public Dialog getDialogueSanctum() {
        return new Dialog("finish");
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    /**
     * Gets the logic signal associated with the door's dialogue state.
     *
     * @return (Logic) the logic determining the dialogue state
     */
    public Logic getLogicDialog() {
        return logicDialog;
    }

    @Override
    public Area getOwnerArea() {
        return super.getOwnerArea();
    }
}
