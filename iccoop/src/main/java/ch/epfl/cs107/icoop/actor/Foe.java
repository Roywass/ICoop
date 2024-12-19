package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

abstract class Foe extends MovableAreaEntity implements ICoopInteractionVisitor {

    private final Health health;
    protected Animation animationDead;
    private final static int ANIMATION_DURATION = 12;
    protected int timerImmune = -1;
    protected boolean isImmune = false;
    protected int deadTimer = -1;
    protected boolean isDead = false;
    protected boolean dropCoin;


    /**
     * Constructor for the Foe.
     *
     * @param area (Area) the area to which the foe belongs
     * @param orientation (Orientation) the initial orientation of the foe
     * @param position (DiscreteCoordinates) the position of the foe in the grid
     */
    public Foe(Area area, Orientation orientation, DiscreteCoordinates position, int  MAX_LIFE) {
        super(area, orientation, position);

        animationDead = new Animation("icoop/vanish", 7, 2, 2, this, 32, 32, new Vector(-0.5f, 0f), ANIMATION_DURATION / 5, false);

        health = new Health(this , Transform.I.translated(0.5f, 2.4f), MAX_LIFE , false);
    }

    @Override
    public void update(float deltaTime) {

        timerImmune -= deltaTime;
        deadTimer -=deltaTime;

        if(timerImmune <= 0){
            setIsImmune(false);
        }
        else if(deadTimer >= 0 && isDead){
            animationDead.update(deltaTime);
        }
        if(deadTimer <= 0 && isDead){
            leaveArea();
            if(dropCoin){
                getOwnerArea().registerActor(new Coin(getOwnerArea(), Orientation.DOWN, getCurrentMainCellCoordinates(), 25));
            }
        }


        super.update(deltaTime);
    }

    /**
     * Makes the foe leave the current area.
     */
    public void leaveArea() {
        getOwnerArea().unregisterActor(this);
    }

    @Override
    public void draw(Canvas canvas) {
        if(health.isOff()){
            animationDead.draw(canvas);
        }
        super.draw(canvas);
    }

    /**
     * @return (boolean) true if the foe is not immune
     */
    public boolean getIsNotImmune(){
        return !isImmune;
    }
    /**
     * Sets the immune state of the foe
     *
     * @param immune (boolean) true if the foe should become immune, false otherwise
     */
    public void setIsImmune(boolean immune){
        isImmune = immune;
        if(immune){
            timerImmune = 24;
        }
    }

    /**
     * @return (Health) the health object of the foe
     */
    public Health getHealth() {
        return health;
    }

    @Override
    public boolean takeCellSpace() {
        return true;
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction){
    }

    @Override
    public boolean isCellInteractable(){
        return false;
    }
    @Override
    public boolean isViewInteractable(){
        return false;
    }


    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    /**
     * Sets the timer for the foe's death animation
     *
     * @param deadTimer (int) the timer duration for the death animation
     */
    public void setDeadTimer(int deadTimer) {
        this.deadTimer = deadTimer;
    }

    /**
     * Sets the death state of the foe
     *
     * @param isDead (boolean) true if the foe is dead, false otherwise
     */
    public void setIsDead(boolean isDead) {
        this.isDead = isDead;
    }
}

