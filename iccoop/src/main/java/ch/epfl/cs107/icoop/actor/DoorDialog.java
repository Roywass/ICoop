package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.List;

public class DoorDialog extends Door implements ICoopInteractionVisitor {
    private Logic logicDialogue;

    public DoorDialog(Area area, Orientation orientation, DiscreteCoordinates cellPrincipale, String destination, Logic signal, DiscreteCoordinates [] coordinates, List<DiscreteCoordinates> otherCell, Logic logicDialogue ) {
        super(area, orientation, cellPrincipale, destination, signal, coordinates, otherCell);
        this.logicDialogue = logicDialogue;
    }

    public Dialog getDialogue() {
        if(logicDialogue == Logic.FALSE) {
            return new Dialog("key_required");

        }
        else {
            return new Dialog("victory");
        }
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }
}
