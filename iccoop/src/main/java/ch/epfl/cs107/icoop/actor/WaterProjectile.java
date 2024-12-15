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

public class WaterProjectile extends Projectile implements ICoopInteractionVisitor, Interactor {

    private Animation animation;
    private ICoopPlayer playerICoop;
    private Rock brokenRock;
    private Explosives bombActivated;
    private final static int ANIMATION_DURATION = 12;
    private WaterProjectileIntercationHandler handler;
    private DamageType.DAMAGE_TYPE damageType = DamageType.DAMAGE_TYPE.WATER;


    public WaterProjectile(Area area, Orientation orientation, DiscreteCoordinates position, double speed, int maxDist) {
        super(area, orientation, position, speed, maxDist);

        this.handler = new WaterProjectileIntercationHandler();

        animation =  new Animation("icoop/magicWaterProjectile" , 4, 1, 1, this , 32, 32, ANIMATION_DURATION/4, true);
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
        fieldOfView.add(getCurrentMainCellCoordinates().jump(Orientation.DOWN.toVector()));
        fieldOfView.add(getCurrentMainCellCoordinates().jump(Orientation.LEFT.toVector()));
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

    private class WaterProjectileIntercationHandler implements ICoopInteractionVisitor {

        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            playerICoop = player;
            leaveArea();
            if(!playerICoop.getIsImmune() && playerICoop.canTakeDamages(damageType) && !playerICoop.getOrbCollected()) {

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
            brokenRock = rock;
            brokenRock.leaveArea();
            leaveArea();
        }
    }
}
