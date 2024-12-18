package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.*;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;

import static ch.epfl.cs107.play.math.Orientation.*;
import static java.util.Collections.singletonList;

/**
 * Represents a Non-Player Character (PNJ) in the game
 */
public class PNJ extends MovableAreaEntity implements Interactable, ICoopInteractionVisitor {
    private final int MOVE_DURATION = 12;

    private final OrientedAnimation animationWalking;
    private final String dialogName;
    private String dialogNameEnd;
    private final boolean twoSteps;
    private final boolean echange;


    /**
     * Constructs a PNJ with a two-step dialogue
     *
     * @param area (Area): The area in which the PNJ exists, not null
     * @param orientation (Orientation): The orientation of the PNJ, not null
     * @param position (DiscreteCoordinates): The position of the PNJ in the area, not null
     * @param dialogNameBegin (String): The name of the starting dialogue, not null
     * @param dialogNameEnd (String): The name of the ending dialogue, not null
     * @param echange (boolean): Indicates if the PNJ causes any changes in the game
     */
    public PNJ(Area area, Orientation orientation, DiscreteCoordinates position, String dialogNameBegin, String dialogNameEnd, boolean echange) {
        super(area, orientation, position);
        this.dialogName = dialogNameBegin;
        this.dialogNameEnd = dialogNameEnd;
        this.echange = echange;
        this.twoSteps = true;


        final Vector anchor = new Vector(-0.5f, 0);
        final Orientation[] orders = {DOWN , UP, RIGHT , LEFT};

        animationWalking = new OrientedAnimation("icoop/logMonster" , MOVE_DURATION/3 , this , anchor , orders , 4, 2, 2, 32, 32);

    }
    /**
     * Constructs a PNJ with a two-step dialogue
     *
     * @param area (Area) The area in which the PNJ exists, not null
     * @param orientation (Orientation) The orientation of the PNJ, not null
     * @param position (DiscreteCoordinates) The position of the PNJ in the area, not null
     * @param dialogName (String) The name of the dialogue, not null
     * @param echange (boolean) Indicates if the PNJ causes any changes in the game
     */
    public PNJ(Area area, Orientation orientation, DiscreteCoordinates position, String dialogName, boolean echange) {
        super(area, orientation, position);
        this.dialogName = dialogName;
        this.echange = echange;
        twoSteps = false;

        final Vector anchor = new Vector(-0.5f, 0);
        final Orientation[] orders = {DOWN , UP, RIGHT , LEFT};

        animationWalking = new OrientedAnimation("icoop/logMonster" , MOVE_DURATION/3 , this , anchor , orders , 4, 2, 2, 32, 32);

    }

    /**
     * Returns whether the PNJ allows for exchange interactions
     *
     * @return (boolean) true if the PNJ allows an exchange, false otherwise
     */
    public boolean getEchange() {
        return echange;
    }
    /**
     * Returns whether the PNJ has a two-step dialogue
     *
     * @return (boolean) true if the PNJ has a two-step dialogue, false otherwise
     */
    public boolean getTwoSteps() {
        return twoSteps;
    }
    /**
     * Returns the dialogue to be displayed when the player interacts with the PNJ
     *
     * @return (Dialog) the dialogue or the starting dialogue
     */
    public Dialog getDialogue() {
        return new Dialog(dialogName);
    }
    /**
     * Returns the ending dialogue to be displayed
     *
     * @return (Dialog) the ending dialogue
     */
    public Dialog getDialogueEnd() {
        return new Dialog(dialogNameEnd);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public boolean takeCellSpace() {
        return true;
    }

    @Override
    public boolean isCellInteractable() {
        return true;
    }

    @Override
    public boolean isViewInteractable() {
        return true;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    @Override
    public void draw(Canvas canvas) {
        animationWalking.draw(canvas);
    }
}