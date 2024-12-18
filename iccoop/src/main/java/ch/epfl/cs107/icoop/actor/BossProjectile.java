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

public class BossProjectile extends  Projectile implements ICoopInteractionVisitor, Interactor {
    private final Animation animation;
    private final BossProjectileIntercationHandler handler;

    public BossProjectile (Area area, Orientation orientation, DiscreteCoordinates position, double speed, int maxDist) {
        super(area, orientation, position, speed, maxDist);
        this.handler = new BossProjectileIntercationHandler();

        animation = new Animation("rock.2", 7, 1, 1, this , 16, 16, 4, true);
    }

    @Override
    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        List<DiscreteCoordinates> fieldOfView = new ArrayList<>();
        fieldOfView.add(getCurrentMainCellCoordinates().jump(Orientation.RIGHT.toVector()));
        return fieldOfView;
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }
    
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    @Override
    public boolean wantsCellInteraction() {
        return true;
    }

    @Override
    public boolean wantsViewInteraction() {
        return true;
    }

    private class BossProjectileIntercationHandler implements ICoopInteractionVisitor {

        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            System.out.println("aaaaa");
            if(player.getIsNotImmune()) {
                player.getHealth().decrease(3);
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
