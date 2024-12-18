package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.window.Canvas;
import java.util.ArrayList;
import java.util.List;

public class Arrow extends Projectile implements ICoopInteractionVisitor, Interactor {
    private Animation animation;
    private ICoopPlayer playerICoop;
    private Explosives bombActivated;
    private ArrowIntercationHandler handler;
    private Sprite sprite;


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

    private class ArrowIntercationHandler implements ICoopInteractionVisitor {

        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            playerICoop = player;
            if(playerICoop.getIsNotImmune() && !playerICoop.getArcher()) {
                playerICoop.getHealth().decrease(1);
                playerICoop.setIsImmune(true);
                leaveArea();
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
    }
}