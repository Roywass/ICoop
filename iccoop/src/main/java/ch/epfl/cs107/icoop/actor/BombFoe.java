package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.math.random.RandomGenerator;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.List;

import static ch.epfl.cs107.play.math.DiscreteCoordinates.distanceBetween;
import static ch.epfl.cs107.play.math.Orientation.*;
import static java.util.Collections.singletonList;


/**
 * BombFoe is an enemy actor with states (IDLE, PROTECT, ATTACK)
 */
public class BombFoe extends Foe implements ICoopInteractionVisitor, Interactor, DamageType {

    /**
     * Represents the possible states of the BombFoe (IDLE,PROTECT and ATTACK)
     */
    public enum StateFoe {
        IDLE,
        PROTECT,
        ATTACK;

        StateFoe() {}
    }
    private final static int ANIMATION_DURATION = 24;
    private final static int TEMPS_INACTION = 24;
    private final static int MOVE_DURATION = 18;

    private OrientedAnimation animation;
    private final OrientedAnimation currentAnimation;
    private final OrientedAnimation animationProtect;
    private Orientation orientation = Orientation.DOWN;
    private Vector foePosition;
    private int speedFactor = 1;
    private StateFoe stateFoe = StateFoe.IDLE;
    private ICoopPlayer playerICoop;
    private final BombFoeIntercationHandler handler;
    private int timer = 0;


    /**
     * Creates a BombFoe instance
     *
     * @param area (Area) The area where the BombFoe is located
     * @param orientation (Orientation) The initial orientation of the BombFoe
     * @param position (DiscreteCoordinates) The position of the BombFoe
     */
    public BombFoe(Area area, Orientation orientation, DiscreteCoordinates position, int MAX_LIFE){
        super(area, orientation, position, MAX_LIFE);

        this.handler = new BombFoeIntercationHandler();
        dropCoin = true;


        final Vector anchor = new Vector(-0.5f, 0);
        final Orientation[] orders = {DOWN , RIGHT , UP, LEFT};

        currentAnimation = new OrientedAnimation("icoop/bombFoe", ANIMATION_DURATION/3, this , anchor , orders , 4, 2, 2, 32, 32, true);
        animationProtect = new OrientedAnimation("icoop/bombFoe.protecting", ANIMATION_DURATION/3, this , anchor , orders , 4, 2, 2, 32, 32, false);
        animation = currentAnimation;
    }

    private void setStateFoe(StateFoe stateFoe) {
        this.stateFoe = stateFoe;
    }

    /**
     * Gets the current state of the BombFoe
     *
     * @return (StateFoe) The current state
     */
    public StateFoe getStateFoe() {
        return stateFoe;
    }


    /**
     * Updates the BombFoe's behavior based on elapsed time and current state
     * - In IDLE state, the BombFoe moves randomly
     * - In ATTACK state, it checks for nearby players and uses explosives or moves toward the player
     * - In PROTECT state, it stays inactive for a set period before returning to IDLE
     *
     * @param deltaTime (float) The time elapsed since the last update, used to adjust animations and timers
     */
    @Override
    public void update(float deltaTime) {
        timer -= deltaTime;

        foePosition = getPosition();
        if(getHealth().isOn()) {
            if(timer <= 0 && getIsNotImmune() && getHealth().isOn()){
                switch(stateFoe){
                    case IDLE:
                        speedFactor = 2;
                        moveRandom();
                        setRandomTimer();
                        break;

                    case ATTACK:
                        speedFactor = 3;
                        Explosives explosives = new Explosives(getOwnerArea(), Orientation.UP, getFieldOfViewCells().getFirst());
                        if(playerICoop!= null && distanceBetween(playerICoop.getCurrentMainCellCoordinates(), getCurrentMainCellCoordinates()) <= 2 && getOwnerArea().canEnterAreaCells(explosives, getFieldOfViewCells())){
                            getOwnerArea().registerActor(explosives);
                            explosives.isActivated();
                            animation = animationProtect;
                            animation.update(deltaTime);
                            setStateFoe(StateFoe.PROTECT);
                            timer = 55;
                            playerICoop = null;

                        } else {
                            moveCible();
                        }
                        break;

                    case PROTECT:
                        animation = currentAnimation;
                        animation.update(deltaTime);
                        speedFactor = 1;
                        moveRandom();
                        playerICoop = null;
                        timer = RandomGenerator.getInstance().nextInt(120 - 72 + 1) + 72;
                        setStateFoe(StateFoe.IDLE);
                        break;
                }
            }
            animation.update(deltaTime);
        }
        else if( getHealth().isOff()){
            if(!isDead){
                setDeadTimer(10);
                setIsDead(true);
            }
        }

        super.update(deltaTime);
    }

    @Override
    public void draw(Canvas canvas) {
        if(getHealth().isOn()){
            if(timerImmune >= 0 && timerImmune % 6 == 0 ){
                animation.draw(canvas);
            }else if (timerImmune <= 0) {
                animation.draw(canvas);
            }
        }
        super.draw(canvas);
    }


    private void setRandomTimer() {
        timer = RandomGenerator.getInstance().nextInt(TEMPS_INACTION);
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
            move(MOVE_DURATION / speedFactor);
        }
    }

    private void moveCible() {
        Vector playerPosition = playerICoop.getPosition();

        Vector distance = playerPosition.sub(foePosition);

        float deltaX = distance.getX();
        float deltaY = distance.getY();

        if (Math.abs(deltaX) > Math.abs(deltaY)) {
            Vector vectorDeltaX = new Vector(deltaX, 0);
            orientation = Orientation.fromVector(vectorDeltaX);
        } else {
            Vector vectorDeltaY = new Vector(0, deltaY);
            orientation = Orientation.fromVector(vectorDeltaY);
        }

        if (!isDisplacementOccurs()) {
            orientate(orientation);
            move(MOVE_DURATION / speedFactor);
        }
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction);
    }

    @Override
    public boolean isCellInteractable(){
        return true;
    }
    @Override
    public boolean isViewInteractable(){
        return true;
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        if(stateFoe == StateFoe.IDLE || stateFoe == StateFoe.ATTACK) {
            ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
        }
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return singletonList(getCurrentMainCellCoordinates());
    }

    /**
     * Returns the list of cells of the BombFoe's field of view
     * If the state is ATTACK, the field of view is the adjacent cell in the current direction
     * - Otherwise, the field of view consists of the next 8 cells in the current direction
     *
     * @return (List<DiscreteCoordinates>) A list of coordinates within the BombFoe's field of view
     */
    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        List<DiscreteCoordinates> fieldOfView = new ArrayList<>();

        if(stateFoe == StateFoe.ATTACK) {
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
    public boolean wantsCellInteraction() {return false;}

    @Override
    public boolean wantsViewInteraction() {
        return true;
    }

    @Override
    public boolean canTakeDamages(DAMAGE_TYPE damageType) {
        return (damageType == DAMAGE_TYPE.PHYSICAL || damageType == DAMAGE_TYPE.FIRE);
    }


    private class BombFoeIntercationHandler implements ICoopInteractionVisitor {

        /**
         * Changes the BombFoe's state to ATTACK if it's not in PROTECT state upon interacting with a player.
         *
         * @param player the player interacting with the BombFoe
         * @param isCellInteraction (boolean) Whether the interaction is based on cell coordinates
         */
        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            playerICoop = player;
            if(stateFoe != StateFoe.PROTECT) {
                setStateFoe(StateFoe.ATTACK);
            }

        }
    }
}