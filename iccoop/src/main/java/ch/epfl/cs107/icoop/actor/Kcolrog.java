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
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static ch.epfl.cs107.play.math.Orientation.*;
import static ch.epfl.cs107.play.math.Orientation.LEFT;
import static java.util.Collections.singletonList;

public class Kcolrog extends Foe implements ICoopInteractionVisitor, Interactor, DamageType {
    private OrientedAnimation currentAnimation;
    private OrientedAnimation animationAttack;
    private OrientedAnimation animation;
    private int timer;
    private static final float FIRE_MIN = 2f;
    private static final float FIRE_MAX = 5f;
    private float nextFireTime = 0.0f;
    private final static int ANIMATION_DURATION = 12;
    private ICoopPlayer playerICoop;
    private boolean inFieldOfView = false;
    private KcolrogIntercationHandler handler;
    private List<DiscreteCoordinates> othercell;


    public Kcolrog(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);
        this.othercell = othercell;

        this.handler = new KcolrogIntercationHandler();

        final Vector anchor = new Vector(0.0f, 0);
        final Orientation[] orders = {DOWN , RIGHT , UP, LEFT};

        timer = 30;

        currentAnimation = new OrientedAnimation("icoop/darkLord", ANIMATION_DURATION/2, this , anchor , orders , 3, 2, 2, 32, 32, true);
        animationAttack = new OrientedAnimation("icoop/darkLord.spell", ANIMATION_DURATION/2, this , anchor , orders , 3, 2, 2, 32, 32, true);
        animation = animationAttack;
    }

    @Override
    public void update(float deltaTim){
        timer -= deltaTim;
        nextFireTime -= deltaTim;

        if(inFieldOfView){
            animation = animationAttack;
            inFieldOfView = false;
        } else {
            animation = currentAnimation;
        }

        if (nextFireTime <= 0 && getHealth().isOn()) {
            DiscreteCoordinates firePosition = getCurrentMainCellCoordinates().jump(getOrientation().toVector());
            fire(firePosition);
            nextFireTime = RandomGenerator.getInstance().nextFloat(FIRE_MIN, FIRE_MAX);
        }

        animation.update(deltaTim);
        super.update(deltaTim);
    }

    @Override
    public void draw (Canvas canvas){
        animation.draw(canvas);
        super.draw(canvas);
    }

    private void fire(DiscreteCoordinates firePosition) {

        Fire fire = new Fire(getOwnerArea(), Orientation.DOWN , firePosition, 4, 7);

        getOwnerArea().registerActor(fire);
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
        return false;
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
        return false;
    }

    @Override
    public boolean wantsViewInteraction() {
        return true;
    }
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }


    private class KcolrogIntercationHandler implements ICoopInteractionVisitor {

        /**
         * Changes the BombFoe's state to ATTACK if it's not in PROTECT state upon interacting with a player.
         *
         * @param player the player interacting with the BombFoe
         * @param isCellInteraction (boolean) Whether the interaction is based on cell coordinates
         */
        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            playerICoop = player;
            inFieldOfView = true;
        }
    }
}
