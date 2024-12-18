package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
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

/**
 * Represents an elemental wall that can be interacted with.
 */
public class ElementalWall extends AreaEntity implements ElementalEntity, Interactable, Interactor {
    private Logic logic;
    private final WallIntercationHandler handler;
    private final Sprite[] wallSprites;
    private final String spriteName;
    private ICoopPlayer playerICoop;

    /**
     * @param area (Area) the area to which the wall belongs
     * @param orientation (Orientation) the orientation of the wall
     * @param position (DiscreteCoordinates) the position in the grid
     * @param logic (Logic) if the wall is activated
     * @param spriteName (String) the name of the sprite used for the wall
     */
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

    /**
     * Sets the logic for the wall
     *
     * @param logic (Logic) the new logic that will control the wall's activation
     */
    public void setLogic(Logic logic) {
        this.logic = logic;
    }

    /**
     * Removes the wall from the area
     */
    public void leaveArea(){
        getOwnerArea().unregisterActor(this);

    }

    /**
     * Gets the current logic of the wall
     *
     * @return (Logic) the current logic that controls the wall's activation
     */
    public Logic getLogic() {
        return logic;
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
        else if(logic.isOff()){
            return false;
        }
        else return !playerICoop.getElement().equals(this.getElement());

    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }
    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return new ArrayList<>();
    }
    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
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
    public boolean wantsCellInteraction() {
        return true;
    }
    @Override
    public boolean wantsViewInteraction() {
        return false;
    }

    private class WallIntercationHandler implements ICoopInteractionVisitor {

        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            playerICoop = player;
            if(logic.isOn()) {
                if(playerICoop.getIsNotImmune() && playerICoop.getOrbNotCollected()) {
                    playerICoop.getHealth().decrease(1);
                    playerICoop.setIsImmune(true);
                }
            }
        }
    }
}
