package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public class Buisson extends AreaEntity implements Interactable, ICoopInteractionVisitor {
    private Sprite sprite;
    private int deadTimer = -1;
    private boolean isDead = false;
    private Animation animation;
    private int ANIMATION_DURATION = 12;

    public Buisson(Area area, Orientation orientation, DiscreteCoordinates position, String name) {
        super(area, orientation, position);
        this.sprite = new Sprite(name, 1.f, 1.f, this);
        this.animation = new Animation("icoop/vanish", 7, 2, 2, this, 32, 32, new Vector(-0.5f, 0f), ANIMATION_DURATION / 5, false);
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
    public void draw(Canvas canvas) {
        if(isDead) {
            animation.draw(canvas);
        }
        else{
            sprite.draw(canvas);
        }

    }

    @Override
    public void update(float deltaTime) {

        deadTimer -=deltaTime;

        if(deadTimer >= 0 && isDead){
            animation.update(deltaTime);
        }
        if(deadTimer <= 0 && isDead){
            leaveArea();
            getOwnerArea().registerActor(new Branch(getOwnerArea(), Orientation.DOWN, getCurrentMainCellCoordinates()));



        }
        super.update(deltaTime);
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    public void leaveArea(){
        getOwnerArea().unregisterActor(this);
    }
    public void setDeadTimer(int timer) {
        deadTimer = timer;
    }
    public void setIsDead(boolean isDead) {
        this.isDead = isDead;
    }
}