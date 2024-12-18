package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public class Buisson extends AreaEntity implements Interactable, ICoopInteractionVisitor {
    private final Sprite sprite;
    private int deadTimer = -1;
    private boolean isDead = false;


    /**
     * Constructs a new Buisson
     *
     * @param area (Area) The area where the Buisson is placed
     * @param orientation (Orientation) The initial orientation of the Buisson
     * @param position (DiscreteCoordinates) The coordinates of the Buisson in the area
     * @param name (String) The name used for the Buisson sprite
     */
    public Buisson(Area area, Orientation orientation, DiscreteCoordinates position, String name) {
        super(area, orientation, position);
        this.sprite = new Sprite(name, 1.f, 1.f, this);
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
        sprite.draw(canvas);
    }

    @Override
    public void update(float deltaTime) {

        deadTimer -=deltaTime;

        if(deadTimer <= 0 && isDead){
            leaveArea();
            Branch branch = new Branch(getOwnerArea(), Orientation.DOWN, getCurrentMainCellCoordinates(), 300);
            getOwnerArea().registerActor(branch);
            branch.setTimerBranchImune(4);

        }
        super.update(deltaTime);
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }
    
    /**
     * Removes the Buisson from the area.
     */
    public void leaveArea(){
        getOwnerArea().unregisterActor(this);
    }


    /**
     * Sets the timer for the Buisson's death countdown.
     *
     * @param timer (int) The countdown time for the Buisson's death
     */
    public void setDeadTimer(int timer) {
        deadTimer = timer;
    }

    /**
     * Sets whether the Buisson is dead or not.
     *
     * @param isDead (boolean) True if the Buisson is dead, false otherwise
     */
    public void setIsDead(boolean isDead) {
        this.isDead = isDead;
    }
}