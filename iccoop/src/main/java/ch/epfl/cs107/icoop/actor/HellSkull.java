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
import java.util.Collections;
import java.util.List;

/**
 * Represents a HellSkull foe in the game
 */
public class HellSkull extends Foe implements ICoopInteractionVisitor, Interactor, DamageType {
    private final static int ANIMATION_DURATION = 12;
    private final OrientedAnimation orientedAnimation;
    private static final float FIRE_MIN = 0.5f;
    private static final float FIRE_MAX = 2f;
    private float nextFireTime = 0.0f;
    private final HellSkullIntercationHandler handler;

    /**
     * Constructs a HellSkull and initializes the animation for HellSkull's sprite
     *
     * @param area (Area): The area to which the HellSkull belongs
     * @param orientation (Orientation): The orientation of the HellSkull
     * @param position (DiscreteCoordinates): The position of the HellSkull in the area
     */
    public HellSkull(Area area, Orientation orientation, DiscreteCoordinates position, int MAX_LIFE) {
        super(area, orientation, position, MAX_LIFE);
        this.handler = new HellSkullIntercationHandler();
        dropCoin = true;

        Orientation[] orders = new Orientation []{ Orientation.UP, Orientation.LEFT , Orientation.DOWN , Orientation.RIGHT};
        orientedAnimation = new OrientedAnimation("icoop/flameskull", ANIMATION_DURATION/3, this , new Vector(-0.5f, -0.5f), orders , 3, 2, 2, 32, 32, true);
    }


    @Override
    public void update(float deltaTime) {

        nextFireTime -= deltaTime;

        if (nextFireTime <= 0 && getHealth().isOn()) {
            fire();
            nextFireTime = RandomGenerator.getInstance().nextFloat(FIRE_MIN, FIRE_MAX);
        }
        if(getHealth().isOff()){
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
            orientedAnimation.draw(canvas);
        } else if (timerImmune <= 0) {
            orientedAnimation.draw(canvas);
        }}
        super.draw(canvas);
    }

    private void fire() {
        DiscreteCoordinates firePosition = getCurrentMainCellCoordinates().jump(getOrientation().toVector());

        Fire fire = new Fire(getOwnerArea(), getOrientation(), firePosition, 6, 5);

        getOwnerArea().registerActor(fire);
    }

    @Override
    public boolean takeCellSpace() {
        return false;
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
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        List<DiscreteCoordinates> fieldOfView = new ArrayList<>();
        fieldOfView.add(getCurrentMainCellCoordinates().jump(Orientation.UP.toVector()));
        fieldOfView.add(getCurrentMainCellCoordinates().jump(Orientation.DOWN.toVector()));
        fieldOfView.add(getCurrentMainCellCoordinates().jump(Orientation.LEFT.toVector()));
        fieldOfView.add(getCurrentMainCellCoordinates().jump(Orientation.RIGHT.toVector()));
        return fieldOfView;
    }

    @Override
    public boolean wantsCellInteraction() {
        return true;
    }

    @Override
    public boolean wantsViewInteraction() {
        return false;
    }

    @Override
    public boolean canTakeDamages(DAMAGE_TYPE damageType) {
        return (damageType == DAMAGE_TYPE.PHYSICAL || damageType == DAMAGE_TYPE.WATER);
    }

    private class HellSkullIntercationHandler implements ICoopInteractionVisitor {

        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            if(player.getIsNotImmune() && (player.getElement() != ElementalEntity.Element.FIRE || player.getElement() == ElementalEntity.Element.FIRE && player.getOrbNotCollected())){
                player.getHealth().decrease(3);
                player.setIsImmune(true);
            }
        }
    }
}


