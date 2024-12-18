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
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.engine.actor.Sprite;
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

public class PNJ extends MovableAreaEntity implements Interactable, ICoopInteractionVisitor {
   private final int MOVE_DURATION = 10;

    private Logic logicDialog;
    private OrientedAnimation animation;
    private OrientedAnimation animationWalking;
    private OrientedAnimation animationSleeping;
    private boolean isActivated = false;
    private Sprite sprite;
    private Sprite spriteTalking;
    private Sprite spriteHappy;
    private Animation[] animations = new Animation[12];
    private Sprite testSprite;
    private Orientation orientation = Orientation.DOWN;
    private int timer = 45000;

    public  PNJ(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);

        final Vector anchor = new Vector(-.5f, -.20f);
        final Orientation[] orders = {DOWN , UP, RIGHT , LEFT};

        sprite = new Sprite("icoop/logMonster", 1.f, 1.f, this);
        animationWalking = new OrientedAnimation("icoop/logMonster" , MOVE_DURATION , this , anchor , orders , 4, 2, 2, 32, 32);

        //animationSleeping = new OrientedAnimation("icoop/logMonster.sleeping", MOVE_DURATION, this, anchor, orders, 4, 2, 2, 32, 32);


        this.logicDialog = Logic.FALSE;

    }
    public Dialog getDialogueNon() {
        return new Dialog("pas_echange");
    }
    public Dialog getDialogueOui() {
        return new Dialog("echange");
    }
    public Logic getLogicDialog() {
        return logicDialog;
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public boolean takeCellSpace() {
        return true;
    }

    @Override
    public boolean isCellInteractable() {
        return false;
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
        timer -= deltaTime;


        if(timer <= 0){
            animation = animationWalking;
            animation.update(deltaTime);
            moveRandom();
        }

        super.update(deltaTime);
    }

    private void setRandomTimer() {
        timer = RandomGenerator.getInstance().nextInt(100);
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
        sprite.draw(canvas);
        animationWalking.draw(canvas);
        super.draw(canvas);
    }

    public boolean getIsActivated() {
        return isActivated;
    }

    public void setIsActivated(boolean isActivated) {
        this.isActivated = isActivated;
    }
}

