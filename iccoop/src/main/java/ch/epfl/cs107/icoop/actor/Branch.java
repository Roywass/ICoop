package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public class Branch extends ICoopCollectable implements ICoopInteractionVisitor {
    private int deadTimer = -1;
    private boolean isDead = false;
    private int amount;
    private Sprite sprite;
    private Animation animation;
    private final static int ANIMATION_DURATION = 24;
    private int timerBranchImune = -1;

    public Branch(Area area, Orientation orientation, DiscreteCoordinates position, int amount) {
        super(area, orientation, position);
        this.amount = amount;
        this.sprite = new Sprite("icoop/Broken_tree5", 1.f, 1.f, this);
    }
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    @Override
    public void draw(Canvas canvas) {
        sprite.draw(canvas);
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

    public void update(float deltaTime) {

        deadTimer -= deltaTime;
        timerBranchImune -= deltaTime;

        if(deadTimer >= 0 && isDead){
            animation.update(deltaTime);
        }
        if(deadTimer <= 0 && isDead && timerBranchImune == 0) {
            leaveArea();
        }
        super.update(deltaTime);
    }

    public void setDeadTimer(int timer) {
        deadTimer = timer;
    }
    public void setIsDead(boolean isDead) {
        this.isDead = isDead;
    }

    public int getDeadTimer() {
        return deadTimer;
    }

    public boolean getIsDead() {
        return isDead;
    }

    public int getTimerBranchImune() {
        return timerBranchImune;
    }

    public void setTimerBranchImune(int timerBranchImune) {
        this.timerBranchImune = timerBranchImune;
    }

    public int getAmount() {
        return amount;
    }
}