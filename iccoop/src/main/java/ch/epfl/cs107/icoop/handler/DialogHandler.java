package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.play.engine.actor.Dialog;
/**
 * Interface for handling dialog-related actions.
 */
public interface DialogHandler {

    /**
     * Publishes a dialog
     * This method allows the dialog to be displayed
     *
     * @param dialog (Dialog): the dialog to be published, not null
     */
    void publish(Dialog dialog);
}
