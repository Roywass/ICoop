package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;
import java.util.ArrayList;
import java.util.List;

/**
 * Fire is a projectile that interacts with players and explosives.
 */
public class Fire extends Projectile implements ICoopInteractionVisitor, Interactor {
    private final Animation animation;
    private final FireIntercationHandler handler;

    /**
     * Creates a fire projectile
     *
     * @param area (Area) the area where the fire is created
     * @param orientation (Orientation) initial direction of the fire
     * @param position (DiscreteCoordinates) initial position of the fire
     * @param speed (double) speed of the fire
     * @param maxDist (int) maximum distance the fire can travel
     */
    public Fire(Area area, Orientation orientation, DiscreteCoordinates position, double speed, int maxDist) {
        super(area, orientation, position, speed, maxDist);

        this.handler = new Fire.FireIntercationHandler();

        animation = new Animation("icoop/fire", 7, 1, 1, this , 16, 16, 4, true);
    }

    @Override
    public void update(float deltaTime) {
        animation.update(deltaTime);
        super.update(deltaTime);
    }

    @Override
    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction);
    }

    @Override
    public boolean isCellInteractable(){
        return true;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }



    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        List<DiscreteCoordinates> fieldOfView = new ArrayList<>();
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

    private class FireIntercationHandler implements ICoopInteractionVisitor {

        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {

            if(player.getIsNotImmune() && player.getElement() != ElementalEntity.Element.FIRE) {
                player.getHealth().decrease(1);
                player.setIsImmune(true);
                leaveArea();
            }
        }

        @Override
        public void interactWith(Explosives explosive, boolean isCellInteraction) {
            leaveArea();
            if(isCellInteractable()) {
                explosive.isActivated();

                if(explosive.gethasExploded()) {
                    explosive.leaveArea();
                }
            }
        }
    }
}
