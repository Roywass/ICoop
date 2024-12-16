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

public class StaffProjectile extends Projectile implements ICoopInteractionVisitor, Interactor {

    private Animation animation;
    private ICoopPlayer playerICoop;
    private HellSkull hellSkullICoop;
    private BombFoe bombFoeICoop;
    private Rock brokenRock;
    private Explosives bombActivated;
    private final static int ANIMATION_DURATION = 12;
    private StaffProjectileIntercationHandler handler;
    private DamageType.DAMAGE_TYPE damageType = DamageType.DAMAGE_TYPE.FIRE;
    private ElementalEntity.Element element;

    public StaffProjectile(Area area, Orientation orientation, DiscreteCoordinates position, double speed, int maxDist, ElementalEntity.Element element) {
        super(area, orientation, position, speed, maxDist);

        this.element = element;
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
        super.update(deltaTime);
    }

    @Override
    public void draw(Canvas canvas) {
        animation.draw(canvas);
        super.draw(canvas);
    }

    @Override
    public boolean takeCellSpace() {
        return false;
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
    public boolean isViewInteractable(){
        return false;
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
            playerICoop = player;
            leaveArea();
            if(!playerICoop.getIsImmune() &&  playerICoop.canTakeDamages(damageType) && !playerICoop.getOrbCollected()) {
                playerICoop.getHealth().decrease(1);
                playerICoop.setIsImmune(true);
            }
        }

        @Override
        public void interactWith(Explosives explosive, boolean isCellInteraction) {
            bombActivated = explosive;
            leaveArea();
            if(isCellInteractable()) {
                bombActivated.isActivated();
                if(bombActivated.gethasExploded()) {
                    bombActivated.leaveArea();
                }
            }
        }

        @Override
        public void interactWith(Rock rock, boolean isCellInteraction) {
            leaveArea();
            brokenRock = rock;
            brokenRock.leaveArea();
        }

        @Override
        public void interactWith(HellSkull hellSkull, boolean isCellInteraction) {
            hellSkullICoop = hellSkull;
            leaveArea();
            if(!hellSkullICoop.getIsImmune() &&  hellSkullICoop.canTakeDamages(damageType)) {
                hellSkullICoop.getHealth().decrease(1);
                hellSkullICoop.setIsImmune(true);

            }
        }

        @Override
        public void interactWith(BombFoe bombFoe, boolean isCellInteraction) {
            bombFoeICoop = bombFoe;
            leaveArea();
            System.out.println("bite");
            if(!bombFoeICoop.getIsImmune() &&  bombFoeICoop.canTakeDamages(damageType)) {
                System.out.println("yallah");
                bombFoeICoop.getHealth().decrease(1);
                bombFoeICoop.setIsImmune(true);

            }
        }
    }
}

