package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/**
 * Represents a collectable Branch object in the ICoop game
 */
public class Branch extends ICoopCollectable implements ICoopInteractionVisitor {
    private final int amount;
    private final Sprite sprite;
    private int timerBranchImune = -1;

    /**
     * Constructor for the Branch object.
     * Initializes the sprite and sets the amount of the branch.
     *
     * @param area (Area) The area where the branch is located
     * @param orientation (Orientation) The orientation of the branch
     * @param position (DiscreteCoordinates) The position of the branch
     * @param amount (int) The amount of the branch
     */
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

    @Override
    public void update(float deltaTime) {
        timerBranchImune -= deltaTime;
        super.update(deltaTime);
    }

    /**
     * Gets the current timer for the branch's immunity state.
     *
     * @return (int) The current timer for immunity
     */
    public int getTimerBranchImune() {
        return timerBranchImune;
    }

    /**
     * Sets the timer for the branch's immunity state.
     *
     * @param timerBranchImune (int) The timer value for immunity
     */
    public void setTimerBranchImune(int timerBranchImune) {
        this.timerBranchImune = timerBranchImune;
    }

    /**
     * Gets the amount of the branch.
     *
     * @return (int) The amount of the branch
     */
    public int getAmount() {
        return amount;
    }
}