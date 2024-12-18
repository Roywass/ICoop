package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.ICoop;
import ch.epfl.cs107.icoop.area.ICoopBehavior;
import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.*;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.math.random.RandomGenerator;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.signal.logic.Or;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static ch.epfl.cs107.play.math.Orientation.*;
import static java.nio.file.Files.move;
import static java.util.Collections.singletonList;

public class PNJ extends MovableAreaEntity implements Interactable, ICoopInteractionVisitor {
    private final int MOVE_DURATION = 12;

    private Logic logicDialog;
    private OrientedAnimation animationWalking;
    private Orientation orientation = Orientation.DOWN;
    private int timer = -1;
    private String dialogName;
    private String dialogNameEnd;
    private boolean twoSteps;
    private boolean changer;


    public PNJ(Area area, Orientation orientation, DiscreteCoordinates position, String dialogNameBegin, String dialogNameEnd, boolean changer) {
        super(area, orientation, position);
        this.dialogName = dialogNameBegin;
        this.dialogNameEnd = dialogNameEnd;
        this.changer = changer;
        this.twoSteps = true;


        final Vector anchor = new Vector(-0.5f, 0);
        final Orientation[] orders = {DOWN , UP, RIGHT , LEFT};

        animationWalking = new OrientedAnimation("icoop/logMonster" , MOVE_DURATION/3 , this , anchor , orders , 4, 2, 2, 32, 32);

        this.logicDialog = Logic.FALSE;
    }

    public PNJ(Area area, Orientation orientation, DiscreteCoordinates position, String dialogName, boolean changer) {
        super(area, orientation, position);
        this.dialogName = dialogName;
        this.changer = changer;
        twoSteps = false;

        final Vector anchor = new Vector(-0.5f, 0);
        final Orientation[] orders = {DOWN , UP, RIGHT , LEFT};

        animationWalking = new OrientedAnimation("icoop/logMonster" , MOVE_DURATION/3 , this , anchor , orders , 4, 2, 2, 32, 32);

        this.logicDialog = Logic.FALSE;
    }

    public boolean getChanger() {
        return changer;
    }
    public boolean getTwoSteps() {
        return twoSteps;
    }
    public Dialog getDialogue() {
        return new Dialog(dialogName);
    }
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