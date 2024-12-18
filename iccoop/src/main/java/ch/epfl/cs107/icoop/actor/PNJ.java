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
    private Animation sleepingAnimation;
    private boolean isActivated = false;
    private Orientation orientation = Orientation.DOWN;
    private int timer = -1;
    private RPGSprite [] sprites = new RPGSprite[MOVE_DURATION];


    public  PNJ(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);

        final Vector anchor = new Vector(-0.5f, 0);
        final Orientation[] orders = {DOWN , UP, RIGHT , LEFT};

        animationWalking = new OrientedAnimation("icoop/logMonster" , MOVE_DURATION/3 , this , anchor , orders , 4, 2, 2, 32, 32);

        this.logicDialog = Logic.FALSE;

    }
    public Dialog getDialogueNon() {
        return new Dialog("pas_echange");
    }
    public Dialog getDialogueOui() {
        return new Dialog("echange");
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
    public void update(float deltaTime){
        //if(!isDisplacementOccurs()){
        //  moveRandom();
        // }
        //else{
        //resetMotion();
        //}

        super.update(deltaTime);
    }

    private void moveRandom() {
        double randomDouble = RandomGenerator.getInstance().nextDouble();

        if (randomDouble <= 0.4) {
            int randomInt = RandomGenerator.getInstance().nextInt(4);

            switch (randomInt) {
                case 0:
                    orientation = Orientation.UP;
                    break;
                case 1:
                    orientation = Orientation.DOWN;
                    break;
                case 2:
                    orientation = Orientation.LEFT;
                    break;
                case 3:
                    orientation = Orientation.RIGHT;
                    break;
            }
        }
        if (!isDisplacementOccurs()) {
            orientate(orientation);
            move(MOVE_DURATION);
        }
    }

    @Override
    public void draw(Canvas canvas) {
        animationWalking.draw(canvas);
    }
}