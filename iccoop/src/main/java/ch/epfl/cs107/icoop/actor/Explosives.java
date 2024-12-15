package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.icoop.actor.ICoopPlayer;
import ch.epfl.cs107.play.window.Keyboard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Explosives extends ICoopCollectable implements Interactor, ICoopInteractionVisitor, Interactable{
    private Sprite sprite;
    private String spriteName;
    private final static int ANIMATION_DURATION = 24;
    private Animation animation;
    private boolean isActivated;
    private int timer;
    private Animation animationExplosion;
    private boolean hasExploded = false;
    private Rock brokenRock;
    private boolean rockIsBroken = false;
    private ExplosivesIntercationHandler handler;
    private int timer2;
    private ICoopPlayer playerICoop;
    private HellSkull hellskullICoop;
    private BombFoe bombFoeICoop;
    private DamageType.DAMAGE_TYPE damageType = DamageType.DAMAGE_TYPE.PHYSICAL;

    public Explosives(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);
        animation = new Animation("icoop/explosive", 2, 1, 1, this , 16, 16,
                ANIMATION_DURATION/2, true);
        timer = 50;
        timer2 = ANIMATION_DURATION/3;
        isActivated = false;
        animationExplosion = new Animation("icoop/explosion", 7, 1, 1, this , 32, 32,
                ANIMATION_DURATION/7, false);
        this.handler = new ExplosivesIntercationHandler();

    }

    @Override
    public boolean takeCellSpace() {
        return false;
    }

    @Override
    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public boolean isCellInteractable() {
        if(hasExploded) {
            return false;
        }
        else if (isCollected()) {
            return false;
        }
        else {
            return true;
        }

    }

    @Override
    public boolean isViewInteractable() {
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

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }
    public boolean gethasExploded() {
        return hasExploded;
    }
    public void setHasExploded(boolean hasExploded) {
        this.hasExploded = hasExploded;
    }

    @Override
    public void update(float deltaTime) {
        if((isActivated)) {
            timer -= deltaTime;
            animation.update(deltaTime);
            if(timer <= 0 && !hasExploded) {
                animation = animationExplosion;
                timer2 -= deltaTime;
            }
            animation.update(deltaTime);
        }
        if(timer2 <= 0) {
            this.leaveArea();
            hasExploded = true;
        }
        super.update(deltaTime);
    }

    public void isActivated() {
        isActivated = true;
    }
    public void leaveArea(){
        getOwnerArea().unregisterActor(this);
    }

    public Rock getBrokenRock() {
        return brokenRock;
    }
    public void clearBrokenRock(){brokenRock = null;}

    public int getTimer2(){
        return timer2;
    }

    public ICoopPlayer getPlayerICoop() {
        return playerICoop;
    }
    public void clearPlayerICoop(){playerICoop = null;}

    private class ExplosivesIntercationHandler implements ICoopInteractionVisitor {
        @Override
        public void interactWith(Rock rock, boolean isCellInteraction) {
            brokenRock = rock;
            if(hasExploded){
                brokenRock.leaveArea();
            }
        }

        @Override
        public void interactWith(Explosives explosives, boolean isCellInteraction) {
            if(hasExploded){
                explosives.isActivated();
            }

        }

        @Override
        public void interactWith(ElementalWall wall, boolean isCellInteraction) {
            if(hasExploded){
                wall.setLogic(Logic.FALSE);
                wall.leaveArea();

            }
        }

        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            if(hasExploded) {
                playerICoop = player;
                if(!playerICoop.getIsImmune() && playerICoop.canTakeDamages(damageType)) {
                    playerICoop.getHealth().decrease(2);
                    playerICoop.setIsImmune(true);
                }
            }
        }
        @Override
        public void interactWith(HellSkull hellSkull, boolean isCellInteraction) {
            if(hasExploded) {
                 hellskullICoop = hellSkull;
                if(!hellskullICoop.getIsImmune()) {
                    hellskullICoop.getHealth().decrease(2);
                    hellskullICoop.setIsImmune(true);
                }
            }
        }

        @Override
        public void interactWith(BombFoe bombFoe, boolean isCellInteraction) {
            if(hasExploded) {
                bombFoeICoop = bombFoe;
                if(!bombFoeICoop.getIsImmune() && bombFoeICoop.getStateFoe() != BombFoe.StateFoe.PROTECT ) {
                    bombFoeICoop.getHealth().decrease(2);
                    bombFoeICoop.setIsImmune(true);
                }
            }
        }
    }
}
