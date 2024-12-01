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
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.icoop.actor.ICoopPlayer;
import ch.epfl.cs107.play.window.Keyboard;

import java.util.Collections;
import java.util.List;

public class Explosives extends AreaEntity implements Interactor, ICoopInteractionVisitor, Interactable {
    private Sprite sprite;
    private String spriteName;
    private final static int ANIMATION_DURATION = 24;
    private Animation animation;
    private boolean isActivated;
    private int timer;
    private Animation animationExplosion;
    private boolean hasExploded = false;

    public Explosives(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);
        animation = new Animation("icoop/explosive", 2, 1, 1, this , 16, 16,
                ANIMATION_DURATION/2, true);
        timer = 50;
        isActivated = false;
        animationExplosion = new Animation("icoop/explosion", 7, 1, 1, this , 32, 32,
                ANIMATION_DURATION/7, false);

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
        return true;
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
        Collections.singletonList(getCurrentMainCellCoordinates().jump(Orientation.UP.toVector()));
        Collections.singletonList(getCurrentMainCellCoordinates().jump(Orientation.DOWN.toVector()));
        Collections.singletonList(getCurrentMainCellCoordinates().jump(Orientation.LEFT.toVector()));
        Collections.singletonList(getCurrentMainCellCoordinates().jump(Orientation.RIGHT.toVector()));
        return List.of();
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

    }
    public boolean gethasExploded() {
        return hasExploded;
    }

    @Override
    public void update(float deltaTime) {
        if((isActivated)) {
            timer -= deltaTime;
            animation.update(deltaTime);
            if(timer <= 0) {
                animation = animationExplosion;
                isActivated = false;
                hasExploded = true;


            }
            animation.update(deltaTime);
        }
        super.update(deltaTime);
    }

    public void isActivated() {
        isActivated = true;
    }
    public void leaveArea(){
        getOwnerArea().unregisterActor(this);
    }
}
