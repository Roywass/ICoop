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

public class BombFoe extends Foe implements ICoopInteractionVisitor, Interactor, DamageType {

    private final static int MAX_LIFE = 2;
    private State state;

    private final static int TEMPS_INACTION = 24;
    private final static int MOVE_DURATION = 5;
    private int speedFactor = 2;
    private int timer;
    private float hp;
    private Health health;
    private OrientedAnimation animation;
    private OrientedAnimation animationProtecting;
    private final static int ANIMATION_DURATION = 24;
    private BombFoeIntercationHandler handler;
    private ICoopPlayer playerICoop;
    private Vector vector;
    private Orientation orientation = Orientation.DOWN;
    private DAMAGE_TYPE damageType;
    private int timerProtectingImmune = -1;

    public enum State {
        IDLE,
        PROTECT,
        ATTACK;

        State(){}
    }

    private void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return state;
    }

    public BombFoe(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);
        this.hp = MAX_LIFE;

        this.handler = new BombFoeIntercationHandler();
        this.state = State.IDLE;

        timer = TEMPS_INACTION;


        final Vector anchor = new Vector(-0.5f, 0);
        final Orientation[] orders = {Orientation.DOWN , Orientation.RIGHT , Orientation.UP, Orientation.LEFT};

        animation = new OrientedAnimation("icoop/bombFoe", ANIMATION_DURATION / 3, this, anchor, orders, 4, 2, 2, 32, 32, true);

        animationProtecting = new OrientedAnimation("icoop/bombFoe.protecting", ANIMATION_DURATION/3, this , anchor , orders , 4, 2, 2, 32, 32, false);
    }

    @Override
    public DAMAGE_TYPE getDamageType() {
        return damageType;
    }

    @Override
    public boolean canTakeDamages(DAMAGE_TYPE damageType) {
        if(damageToElement(damageType) == ElementalEntity.Element.FIRE || damageToElement(damageType) == null) {
            return true;
        }
        return true;
    }

    @Override
    public void update(float deltaTime) {
        timer -= deltaTime;

        if(timer <= 0 && !getIsImmune())  {
            if(this.state == State.IDLE) {
                speedFactor = 2;
                moveRandom();
                setRandomTimer();
            }
            else if (this.state == State.ATTACK) {
                speedFactor = 6;
                moveCible();
                if(distanceBetween(playerICoop.getCurrentMainCellCoordinates(), getCurrentMainCellCoordinates()) <= 2.6) {
                    Explosives explosives = new Explosives(getOwnerArea(), Orientation.UP, getFieldOfViewCells().get(0));
                    if(getOwnerArea().canEnterAreaCells(explosives, getFieldOfViewCells())){
                        getOwnerArea().registerActor(explosives);
                        explosives.isActivated();
                    }
                    animation = animationProtecting;
                    setState(State.PROTECT);
                }
            }
            else if (this.state == State.PROTECT) {
                timerProtectingImmune -= deltaTime;
                if(timerProtectingImmune <= 0){
                    setTimerProtectingImmune();
                    timer = RandomGenerator.getInstance().nextInt(120 - 72 + 1) + 72;
                    setState(State.IDLE);
                }
            }
        }

        System.out.println(getState().toString());
        animation.update(deltaTime);
        super.update(deltaTime);
    }

    private void moveRandom() {
        double randomDouble = RandomGenerator.getInstance().nextDouble();

        if (randomDouble < 0.4) {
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

    public void setTimerProtectingImmune() {
        timerProtectingImmune = 24/3;
    }

    public void setIsImmune(boolean immune){
        isImmune = immune;
        if(immune){
            timerImmune = 24
            ;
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

        if(state == State.ATTACK) {
            fieldOfView.add(getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
        } else {
            DiscreteCoordinates current = getCurrentMainCellCoordinates();
            Vector direction = getOrientation().toVector();

            for (int i = 1; i <= 8; i++) {
                fieldOfView.add(current.jump(direction.mul(i)));
            }
        }
        return fieldOfView;
    }

    @Override
    public boolean wantsCellInteraction() {
        return false;
    }

    @Override
    public boolean wantsViewInteraction() {
        return true;
    }

    private class BombFoeIntercationHandler implements ICoopInteractionVisitor {

        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            playerICoop = player;
            if(playerICoop != null && getState() == State.IDLE) {
                setState(State.ATTACK);
            }

        }
    }
}