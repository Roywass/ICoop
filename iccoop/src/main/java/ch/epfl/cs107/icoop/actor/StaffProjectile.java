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
 * StaffProjectile is a projectile that interacts with some entities
 */
public class StaffProjectile extends Projectile implements ICoopInteractionVisitor, Interactor {

    private Animation animation;
    private final static int ANIMATION_DURATION = 12;
    private final StaffProjectileIntercationHandler handler;
    private DamageType.DAMAGE_TYPE damageType = DamageType.DAMAGE_TYPE.FIRE;

    public StaffProjectile(Area area, Orientation orientation, DiscreteCoordinates position, double speed, int maxDist, ElementalEntity.Element element) {
        super(area, orientation, position, speed, maxDist);

        this.handler = new StaffProjectileIntercationHandler();

        if(element == ElementalEntity.Element.FIRE) {
            animation =  new Animation("icoop/magicFireProjectile" , 4, 1, 1, this , 32, 32, ANIMATION_DURATION/4, true);
            damageType = DamageType.DAMAGE_TYPE.FIRE;

        } else if (element == ElementalEntity.Element.WATER) {
            animation =  new Animation("icoop/magicWaterProjectile" , 4, 1, 1, this , 32, 32, ANIMATION_DURATION/4, true);
            damageType = DamageType.DAMAGE_TYPE.WATER;

        }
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
        fieldOfView.add(getCurrentMainCellCoordinates().jump(Orientation.UP.toVector()));
        return fieldOfView;
    }

    @Override
    public boolean wantsCellInteraction() {
        return true;
    }

    @Override
    public boolean wantsViewInteraction() {
        return false;
    }

    private class StaffProjectileIntercationHandler implements ICoopInteractionVisitor {

        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            if(player.getIsNotImmune() &&  player.canTakeDamages(damageType)) {
                leaveArea();
                player.getHealth().decrease(1);
                player.setIsImmune(true);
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
        public void interactWith(Rock rock, boolean isCellInteraction) {
            rock.leaveArea();
        }

        @Override
        public void interactWith(HellSkull hellSkull, boolean isCellInteraction) {
            if(hellSkull.getIsNotImmune() &&  hellSkull.canTakeDamages(damageType)) {
                hellSkull.getHealth().decrease(1);
                hellSkull.setIsImmune(true);
                leaveArea();
            }
        }

        @Override
        public void interactWith(BombFoe bombFoe, boolean isCellInteraction) {
            if(bombFoe.getIsNotImmune() &&  bombFoe.canTakeDamages(damageType)) {
                bombFoe.getHealth().decrease(1);
                bombFoe.setIsImmune(true);
                leaveArea();

            }
        }
    }
}

