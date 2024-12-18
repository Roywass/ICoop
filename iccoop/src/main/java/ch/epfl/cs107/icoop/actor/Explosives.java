package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;

import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;

import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents an explosive object that can be activated and explode, causing damage to some nearby entities.
 */
public class Explosives extends ICoopCollectable implements Interactor, ICoopInteractionVisitor, Interactable{
    private final static int ANIMATION_DURATION = 24;
    private Animation animation;
    private boolean isActivated;
    private int timer;
    private final Animation animationExplosion;
    private boolean hasExploded = false;
    private final ExplosivesIntercationHandler handler;
    private int timer2;
    private final DamageType.DAMAGE_TYPE damageType = DamageType.DAMAGE_TYPE.PHYSICAL;

    /**
     * Constructor for the Explosives object.
     *
     * @param area (Area) The area where the explosive is placed
     * @param orientation (Orientation) The orientation of the explosive
     * @param position (DiscreteCoordinates) The position of the explosive in the area
     */
    public Explosives(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);
        animation = new Animation("icoop/explosive", 2, 1, 1, this , 16, 16,
                ANIMATION_DURATION/2, true);
        timer = 50;
        timer2 = ANIMATION_DURATION/3;
        isActivated = false;
        animationExplosion = new Animation("icoop/explosion", 7, 1, 1, this , 32, 32,
                ANIMATION_DURATION/7, false);
        this.handler = new ExplosivesIntercationHandler();

    }

    @Override
    public boolean takeCellSpace() {
        return false;
    }

    @Override
    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public boolean isCellInteractable() {
        if(hasExploded) {
            return false;
        }
        else return !isCollected();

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
        return true;
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }

    /**
     * Returns whether the explosive has exploded.
     *
     * @return (boolean) True if the explosive has exploded
     */
    public boolean gethasExploded() {
        return hasExploded;
    }

    /**
     * Updates the explosive's state, including its timer and animation.
     *
     * @param deltaTime (float) The time elapsed since the last update
     */
    @Override
    public void update(float deltaTime) {
        if((isActivated)) {
            timer -= deltaTime;
            animation.update(deltaTime);
            if(timer <= 0 && !hasExploded) {
                animation = animationExplosion;
                timer2 -= deltaTime;
            }
            animation.update(deltaTime);
        }
        if(timer2 <= 0) {
            this.leaveArea();
            hasExploded = true;
        }
        super.update(deltaTime);
    }

    /**
     * Activates the explosive
     */
    public void isActivated() {
        isActivated = true;
    }

    /**
     * Returns whether the explosive is activated.
     *
     * @return (boolean) True if the explosive is activated
     */
    public boolean getIsActivated() {
        return isActivated;
    }

    private class ExplosivesIntercationHandler implements ICoopInteractionVisitor {

        /**
         * Handles the interaction with a rock when the explosive has exploded.
         * If the explosive has exploded, the rock is removed from the area.
         *
         * @param rock (Rock) The rock being interacted with
         * @param isCellInteraction (boolean) Whether the interaction is based on cell coordinates
         */
        @Override
        public void interactWith(Rock rock, boolean isCellInteraction) {
            if(hasExploded){
                rock.leaveArea();
            }
        }

        /**
         * Handles the interaction with another explosive when the current explosive has exploded.
         * If the explosive has exploded, the other explosive is activated.
         *
         * @param explosives (Explosives) The other explosive being interacted with
         * @param isCellInteraction (boolean) Whether the interaction is based on cell coordinates
         */
        @Override
        public void interactWith(Explosives explosives, boolean isCellInteraction) {
            if(hasExploded){
                explosives.isActivated();
            }

        }
        /**
         * Handles the interaction with an elemental wall when the explosive has exploded.
         * If the explosive has exploded, the wall's logic is set to false and the wall is removed from the area.
         *
         * @param wall (ElementalWall) The elemental wall being interacted with
         * @param isCellInteraction (boolean) Whether the interaction is based on cell coordinates
         */
        @Override
        public void interactWith(ElementalWall wall, boolean isCellInteraction) {
            if(hasExploded){
                wall.setLogic(Logic.FALSE);
                wall.leaveArea();

            }
        }
        /**
         * Handles the interaction with a player when the explosive has exploded.
         * If the player is not immune, the player receives damage and becomes immune for a short period.
         *
         * @param player (ICoopPlayer) The player being interacted with
         * @param isCellInteraction (boolean) Whether the interaction is based on cell coordinates
         */
        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            if(hasExploded) {
                if(player.getIsNotImmune() && player.canTakeDamages(damageType)) {
                    player.getHealth().decrease(2);
                    player.setIsImmune(true);
                }
            }
        }
    }
}
