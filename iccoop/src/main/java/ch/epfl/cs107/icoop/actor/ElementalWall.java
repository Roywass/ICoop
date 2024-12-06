package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Entity;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ElementalWall extends AreaEntity implements ElementalEntity, Interactable, Interactor {
    private Logic logic;
    private WallIntercationHandler handler;
    private Sprite[] wallSprites;
    private String spriteName;
    private ICoopPlayer playerICoop;



    public ElementalWall(Area area, Orientation orientation, DiscreteCoordinates position, Logic logic, String spriteName) {
        super(area, orientation, position);
        this.logic = logic;
        this.handler = new WallIntercationHandler();
        this.spriteName = spriteName;
        wallSprites = RPGSprite.extractSprites(spriteName , 4, 1, 1, this , Vector.ZERO , 256, 256);
    }

    @Override
    public void draw(Canvas canvas) {
        if(logic.isOn()) {
            wallSprites[getOrientation().ordinal()].draw(canvas);
        }
    }

    public void setLogic(Logic logic) {
        this.logic = logic;
    }

    @Override
    public Element getElement() {
        if(spriteName.equals("fire_wall")){
            return Element.FIRE;
        }
        else{
            return Element.WATER;
        }
    }

    @Override
    public boolean takeCellSpace(){
        if(playerICoop == null){
            return true;
        }
        else if(playerICoop.getElement().equals(this.getElement())){
            return false;
        }
        else{
            return true;
        }

    }
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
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
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }

    public boolean isCellInteractable() {
        return true;
    }
    @Override
    public boolean isViewInteractable() {
        return false;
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


    private class WallIntercationHandler implements ICoopInteractionVisitor {

        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            playerICoop = player;
            if(!takeCellSpace() && player.getCurrentCells().equals(getCurrentCells()) && logic.isOn()) {
                if(!playerICoop.getIsImmune() && !playerICoop.getOrbCollected() && player.getPressurePlate().getActive().isOn()) {
                    playerICoop.getHealth().decrease(1);
                    playerICoop.setIsImmune(true);
                }
            }
        }
    }
}
