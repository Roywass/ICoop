package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.window.Canvas;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents an arrow projectile in the game.
 */
public class Arrow extends Projectile implements ICoopInteractionVisitor, Interactor {
    private final ArrowIntercationHandler handler;
    private Sprite sprite;
    private DamageType.DAMAGE_TYPE damageType = DamageType.DAMAGE_TYPE.PHYSICAL;

    /**
     * Creates an Arrow
     *
     * @param area (Area) the area where the arrow is created
     * @param orientation (Orientation) initial direction of the arrow
     * @param position (DiscreteCoordinates) initial position of the arrow
     * @param speed (double) speed of the arrow
     * @param maxDist (int) maximum distance the arrow can travel
     */
    public Arrow(Area area, Orientation orientation, DiscreteCoordinates position, double speed, int maxDist) {
        super(area, orientation, position, speed, maxDist);

        this.handler = new ArrowIntercationHandler();

        if(orientation == Orientation.UP) {
            RegionOfInterest roi = new RegionOfInterest(0, 0, 32, 32);
            sprite = new Sprite("icoop/arrow",1.f, 1.f, this, roi);

        }
        else if(orientation == Orientation.RIGHT) {
            RegionOfInterest roi = new RegionOfInterest(32, 0, 32, 32);
            sprite = new Sprite("icoop/arrow",1.f, 1.f, this, roi);

        }
        else if(orientation == Orientation.DOWN) {
            RegionOfInterest roi = new RegionOfInterest(64, 0, 32, 32);
            sprite = new Sprite("icoop/arrow",1.f, 1.f, this, roi);

        }
        else if(orientation == Orientation.LEFT) {
            RegionOfInterest roi = new RegionOfInterest(98, 0, 32, 32);
            sprite = new Sprite("icoop/arrow",1.f, 1.f, this, roi);

        }
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
    }

    @Override
    public void draw(Canvas canvas) {
        if(sprite != null) {
            sprite.draw(canvas);
        }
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
        return new ArrayList<>();
    }

    @Override
    public boolean wantsCellInteraction() {
        return true;
    }

    @Override
    public boolean wantsViewInteraction() {
        return true;
    }

    private class ArrowIntercationHandler implements ICoopInteractionVisitor {

        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            if(player.getIsNotImmune() && !player.getArcher()) {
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

        @Override
        public void interactWith(BombFoe bombFoe, boolean isCellInteraction) {
            if (bombFoe.getIsNotImmune() && bombFoe.getStateFoe() != BombFoe.StateFoe.PROTECT && bombFoe.canTakeDamages(damageType)) {
                bombFoe.getHealth().decrease(3);
                bombFoe.setIsImmune(true);
            }
        }

        @Override
        public void interactWith(HellSkull hellSkull, boolean isCellInteraction) {
            if (hellSkull.getIsNotImmune() && hellSkull.canTakeDamages(damageType)) {
                hellSkull.getHealth().decrease(3);
                hellSkull.setIsImmune(true);
            }
        }

        @Override
        public void interactWith(Kcolrog kcolrog, boolean isCellInteraction) {
                kcolrog.getHealth().decrease(3);
                kcolrog.setIsImmune(true);
        }
    }
}