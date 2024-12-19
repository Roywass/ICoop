package ch.epfl.cs107.icoop.actor;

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
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static ch.epfl.cs107.play.math.Orientation.*;
import static ch.epfl.cs107.play.math.Orientation.LEFT;

/**
 * Represents Kcolrog, th boss of the Game
 */
public class Kcolrog extends Foe implements ICoopInteractionVisitor, Interactor, DamageType, Logic {
    private final OrientedAnimation currentAnimation;
    private final OrientedAnimation animationAttack;
    private OrientedAnimation animation;
    private static final float FIRE_MIN = 0.5f;
    private static final float FIRE_MAX = 1.5f;
    private float nextFireTime1 = 0.0f;
    private float nextFireTime2 = 0.0f;
    private final static int ANIMATION_DURATION = 12;
    private boolean inFieldOfView = false;
    private final KcolrogIntercationHandler handler;
    private final DiscreteCoordinates position1;
    private final DiscreteCoordinates position2;
    private final DiscreteCoordinates position3;
    private final DiscreteCoordinates position4;


    /**
     * @param area (Area) area to which Kcorlog belongs
     * @param orientation (Orientation) the initial orientation of Kcorlog
     * @param position (DiscreteCoordinates) the postition of Kcorlog
     * @param MAX_LIFE (int) the maximum health of Kcorlog
     */
    public Kcolrog(Area area, Orientation orientation, DiscreteCoordinates position, int MAX_LIFE) {
        super(area, orientation, position, MAX_LIFE);

        this.handler = new KcolrogIntercationHandler();
        dropCoin = false;

        final Vector anchor = new Vector(0.0f, 0);
        final Orientation[] orders = {DOWN , RIGHT , UP, LEFT};

        currentAnimation = new OrientedAnimation("icoop/darkLord", ANIMATION_DURATION/2, this , anchor , orders , 3, 2, 2, 32, 32, true);
        animationAttack = new OrientedAnimation("icoop/darkLord.spell", ANIMATION_DURATION/2, this , anchor , orders , 3, 2, 2, 32, 32, true);
        animation = animationAttack;

        position1 = getCurrentMainCellCoordinates().jump(getOrientation().toVector());
        position2 = position1.jump(Orientation.RIGHT.toVector());
        position3 = position1.jump(LEFT.toVector());
        position4 = position2.jump(RIGHT.toVector());
    }

    /**
     * Updates the state of the Kcolrog, including animations and interactions.
     *
     * @param deltaTim (float) Time elapsed since the last update
     */
    @Override
    public void update(float deltaTim){
        nextFireTime1 -= deltaTim;
        nextFireTime2 -= deltaTim;

        if(inFieldOfView){
            animation = animationAttack;

            if (nextFireTime1 <= 0 && getHealth().isOn()) {
                bossProjectile(position1);
                bossProjectile(position4);
                nextFireTime1 = RandomGenerator.getInstance().nextFloat(FIRE_MIN, FIRE_MAX);
            }
            if (nextFireTime2 <= 0 && getHealth().isOn()) {
                bossProjectile(position2);
                bossProjectile(position3);
                nextFireTime2 = RandomGenerator.getInstance().nextFloat(FIRE_MIN, FIRE_MAX);
            }

            inFieldOfView = false;
        } else {
            animation = currentAnimation;
        }

        if(getHealth().isOff()){
            leaveArea();
        }

        animation.update(deltaTim);
        super.update(deltaTim);
    }

    @Override
    public void draw (Canvas canvas){
        animation.draw(canvas);
        getHealth().draw(canvas);
        super.draw(canvas);
    }

    private void bossProjectile(DiscreteCoordinates position) {

        BossProjectile bossProjectile = new BossProjectile(getOwnerArea(), Orientation.DOWN , position, 6, 8);

        getOwnerArea().registerActor(bossProjectile);
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }
    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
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
    public boolean canTakeDamages(DAMAGE_TYPE damageType) {
        return true;
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        List<DiscreteCoordinates> fieldOfView = new ArrayList<>();

        DiscreteCoordinates current1 = getCurrentMainCellCoordinates();
        DiscreteCoordinates current2 = getCurrentMainCellCoordinates().jump(DOWN.toVector().counterClockwise());
        DiscreteCoordinates current3 = getCurrentMainCellCoordinates().jump(DOWN.toVector().clockwise());
        DiscreteCoordinates current4 = getCurrentMainCellCoordinates().jump(DOWN.toVector().clockwise().mul(2));
        Vector direction = DOWN.toVector();

        for (int i = 1; i <= 7; i++) {
            fieldOfView.add(current1.jump(direction.mul(i)));
            fieldOfView.add(current2.jump(direction.mul(i)));
            fieldOfView.add(current3.jump(direction.mul(i)));
            fieldOfView.add(current4.jump(direction.mul(i)));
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
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public boolean isOn() {
        return !getHealth().isOn();
    }

    @Override
    public boolean isOff() {
        return !isOn();
    }


    private class KcolrogIntercationHandler implements ICoopInteractionVisitor {

        /**
         * Changes the BombFoe's state to ATTACK if it's not in PROTECT state upon interacting with a player.
         *
         * @param player the player interacting with the BombFoe
         */
        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            inFieldOfView = true;
        }
    }
}
