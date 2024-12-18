package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

abstract class Foe extends MovableAreaEntity implements ICoopInteractionVisitor {

    private float hp;
    private Health health;
    private final static int MAX_LIFE = 4;
    private Animation animation;
    protected Animation animationDead;
    private final static int ANIMATION_DURATION = 12;
    protected int timerImmune = -1;
    protected boolean isImmune = false;
    protected int deadTimer = -1;
    protected boolean isDead = false;


    public Foe(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);
        this.hp = MAX_LIFE;

        animationDead = new Animation("icoop/vanish", 7, 2, 2, this, 32, 32, new Vector(-0.5f, 0f), ANIMATION_DURATION / 5, false);

        health = new Health(this , Transform.I.translated(0, 1.75f), MAX_LIFE , false);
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
            getOwnerArea().registerActor(new Coin(getOwnerArea(), Orientation.DOWN, getCurrentMainCellCoordinates(), 10));

        }


        super.update(deltaTime);
    }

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

    public void setTimerImmune(int timer){
        timerImmune = timer;
    }

    public boolean getIsImmune(){
        return isImmune;
    }
    public void setIsImmune(boolean immune){
        isImmune = immune;
        if(immune){
            timerImmune = 24;
        }
    }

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
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    public void setDeadTimer(int deadTimer) {
        this.deadTimer = deadTimer;
    }
    public void setIsDead(boolean isDead) {
        this.isDead = isDead;
    }
}

