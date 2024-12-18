package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/**
 * The Projectile class represents a projectile in the game that can move through the area.
 */
public class Projectile extends MovableAreaEntity implements ICoopInteractionVisitor, Unstoppable {

    private final double speed;
    private int remainingDist;
    private final static int MOVE_DURATION = 20;

    /**
     * Creates a projectile
     *
     * @param area (Area) the area where the projectile is created
     * @param orientation (Orientation) initial direction of the projectile
     * @param position (DiscreteCoordinates) initial position of the projectile
     * @param speed (double) speed of the projectile
     * @param maxDist (int) maximum distance the projectile can travel
     */
    public Projectile(Area area, Orientation orientation, DiscreteCoordinates position, double speed, int maxDist) {
        super(area, orientation, position);
        this.speed = speed;
        remainingDist = maxDist;
    }

    /**
     * Updates the projectile's movement and checks if it has traveled its remaining distance.
     *
     * @param deltaTime (float): The time elapsed since the last update
     */

    @Override
    public void update(float deltaTime) {
        if (remainingDist >= 0) {
            if (move((int) (MOVE_DURATION / speed))) {
                remainingDist--;
            }
            if(!isDisplacementOccurs()){
                leaveArea();
            }
        }
        else {
            leaveArea();
        }
        super.update(deltaTime);
    }

    /**
     * unregister the porjectile from the area
     */
    public void leaveArea() {
        getOwnerArea().unregisterActor(this);
    }

    @Override
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override
    public boolean takeCellSpace() {
        return false;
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
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }
}


