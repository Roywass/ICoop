package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/**
 * Represents a coin object that can be collected
 */
public class Coin extends ICoopCollectable implements ICoopInteractionVisitor {
    private final int amount;
    private final Animation animation;
    private final static int ANIMATION_DURATION = 24;

    /**
     * Constructor for the Coin object.
     * Initializes the animation and sets the amount of the coin.
     *
     * @param area (Area) The area where the coin is placed
     * @param orientation (Orientation) The orientation of the coin
     * @param position (DiscreteCoordinates) The position of the coin
     * @param amount (int) The amount of the coin
     */
    public Coin(Area area, Orientation orientation, DiscreteCoordinates position, int amount) {
        super(area, orientation, position);
        this.amount = amount;
        animation = new Animation("icoop/coin", 4, 1, 1, this , 16, 16, ANIMATION_DURATION/4, true);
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
        animation.draw(canvas);
    }

    @Override
    public void update(float deltaTime) {
        animation.update(deltaTime);
        super.update(deltaTime);
    }

    /**
     * Returns the amount of the coin.
     *
     * @return (int) The amount of the coin
     */
    public int getAmount() {
        return amount;
    }
}
