package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.ICoop;
import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.math.random.RandomGenerator;
import ch.epfl.cs107.play.window.Button;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static ch.epfl.cs107.play.math.DiscreteCoordinates.distanceBetween;
import static java.util.Collections.singletonList;

public class BombFoe extends Foe implements ICoopInteractionVisitor, Interactor {

    private final static int MAX_LIFE = 2;
    private final static int TEMPS_INACTION = 24;
    private final static int MOVE_DURATION = 5;
    private int speedFactor = 2;
    private int timer;
    private float hp;
    private Health health;
    private OrientedAnimation animation;
    private OrientedAnimation animationProtecting;
    private final static int ANIMATION_DURATION = 24;
    private boolean active = false;
    private boolean protecting = false;
    private BombFoeIntercationHandler handler;
    private ICoopPlayer playerICoop;
    private Vector vector;
    private Orientation orientation = Orientation.DOWN;

    public boolean isActive() {
        return active;
    }

    public boolean protecting() {
        return protecting;
    }

    public BombFoe(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation,position);
        this.hp = MAX_LIFE;

        this.handler = new BombFoeIntercationHandler();

        timer = TEMPS_INACTION;


        final Vector anchor = new Vector(-0.5f, 0);
        final Orientation[] orders = {Orientation.DOWN , Orientation.RIGHT , Orientation.UP, Orientation.LEFT};

        animation = new OrientedAnimation("icoop/bombFoe", ANIMATION_DURATION / 3, this, anchor, orders, 4, 2, 2, 32, 32, true);

        animationProtecting = new OrientedAnimation("icoop/bombFoe.protecting", ANIMATION_DURATION/3, this , anchor , orders , 4, 2, 2, 32, 32, false);
    }


    @Override
    public void update(float deltaTime) {
        timer -= deltaTime;

        if(timer <= 0 && !getIsImmune())  {
            if(!isActive()) {
                speedFactor = 2;
                moveRandom();
                setRandomTimer();
            }
            else if (isActive() && !protecting()) {
                speedFactor = 6;
                if(distanceBetween(playerICoop.getCurrentMainCellCoordinates(), getCurrentMainCellCoordinates()) <= Math.pow(3, 6)) {
                    Explosives explosives = new Explosives(getOwnerArea(), Orientation.UP, getFieldOfViewCells().get(0));

                    if(getOwnerArea().canEnterAreaCells(explosives, getFieldOfViewCells())){
                        protecting = true;
                        animation = animationProtecting;
                        getOwnerArea().registerActor(explosives);
                        explosives.isActivated();
                    }
                }
                else {
                    moveCible();
                }
            }
            else if (isActive() && protecting()) {
                timer  = RandomGenerator.getInstance().nextInt(120 - 72 + 1) + 72;
                active = false;
            }
        }
        animation.update(deltaTime);
        super.update(deltaTime);
    }

    private void moveRandom() {
        double randDouble = RandomGenerator.getInstance().nextDouble();

        if (randDouble < 0.4) {
            int randomInt = RandomGenerator.getInstance().nextInt(4);
            System.out.println(randomInt);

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
            move(MOVE_DURATION / speedFactor);
        }
    }

    private void moveCible() {
        if(vector != null) {
            vector.sub(playerICoop.getPosition().getX(), playerICoop.getPosition().getY());

            if (Math.abs(playerICoop.getPosition().getX()) > Math.abs(playerICoop.getPosition().getY())) {
                Vector vectorDeltaX = new Vector(playerICoop.getPosition().getX(), 0);
                orientation = Orientation.fromVector(vectorDeltaX);
            } else if(Math.abs(playerICoop.getPosition().getX()) < Math.abs(playerICoop.getPosition().getY())) {
                Vector vectorDeltaY = new Vector(0, playerICoop.getPosition().getY());
                orientation = Orientation.fromVector(vectorDeltaY);
            } else {
                speedFactor = 6;
            }
        }

        if (!isDisplacementOccurs()) {
            orientate(orientation);
            move(MOVE_DURATION/ speedFactor);
        }
    }

    private void setRandomTimer() {
        timer = RandomGenerator.getInstance().nextInt(24);
    }

    public void setIsImmune(boolean immune){
        isImmune = immune;
        if(immune){
            timerImmune = 24;
        }
    }

    @Override
    public void draw(Canvas canvas) {
        if(timerImmune >= 0 && timerImmune % 6 == 0 ){
            animation.draw(canvas);
        } else if (timerImmune <= 0) {
            animation.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override
    public boolean takeCellSpace() {
        return true;
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction);
    }

    @Override
    public boolean isCellInteractable(){
        return false;
    }
    @Override
    public boolean isViewInteractable(){
        return true;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        List<DiscreteCoordinates> fieldOfView = new ArrayList<>();


        if(isActive() && !protecting()) {
            fieldOfView.add(getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
        } else {
            fieldOfView.add(getCurrentMainCellCoordinates().jump(Orientation.UP.toVector()));
            fieldOfView.add(getCurrentMainCellCoordinates().jump(Orientation.DOWN.toVector()));
            fieldOfView.add(getCurrentMainCellCoordinates().jump(Orientation.LEFT.toVector()));
            fieldOfView.add(getCurrentMainCellCoordinates().jump(Orientation.RIGHT.toVector()));
        }
        return fieldOfView;
    }

    @Override
    public boolean wantsCellInteraction() {
        return true;
    }

    @Override
    public boolean wantsViewInteraction() {
        return true;
    }

    private class BombFoeIntercationHandler implements ICoopInteractionVisitor {

        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            if(playerICoop != null && !protecting() || !isActive()) {
                active = true;
                protecting = false;
            }

            playerICoop = player;

        }
    }
}
