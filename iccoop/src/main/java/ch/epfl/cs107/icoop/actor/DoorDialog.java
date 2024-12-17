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
    private Logic logicDialog;
    private boolean isCompleted;

    public DoorDialog(Area area, Orientation orientation, DiscreteCoordinates cellPrincipale, String destination, Logic signal, DiscreteCoordinates [] coordinates, List<DiscreteCoordinates> otherCell, Logic logicDialog ) {
        super(area, orientation, cellPrincipale, destination, signal, coordinates, otherCell);
        this.logicDialog = logicDialog;
    }

    public Dialog getDialogue() {
        if(logicDialog.isOff()) {
            return new Dialog("key_required");
        }
        else {
            return new Dialog("victory");
        }
    }

    public void setLogicDialog(Logic logicDialog) {
        this.logicDialog = logicDialog;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    public Logic getLogicDialog() {
        return logicDialog;
    }
}
