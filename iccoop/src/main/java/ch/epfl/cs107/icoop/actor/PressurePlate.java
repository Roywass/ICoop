package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public class PressurePlate extends AreaEntity implements ICoopInteractionVisitor {
    private RPGSprite sprite;
    private Logic active;
    private List<ElementalWall> linkedWalls;

    public PressurePlate(Area area, Orientation orientation, DiscreteCoordinates position, List<ElementalWall> linkedWalls) {
        super(area, orientation, position);
        sprite = new RPGSprite("GroundPlateOff",1.f, 1.f, this);
        active = Logic.TRUE;
        this.linkedWalls = linkedWalls;
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }
    @Override
    public boolean takeCellSpace() {
        return false;
    }

    @Override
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
    public void draw(Canvas canvas) {
        sprite.draw(canvas);
    }

    public void setActive(Logic active) {
        this.active = active;
    }
    public Logic getActive() {
        return active;
    }

    public void desactivateWalls() {
        for(ElementalWall wall : linkedWalls) {
            wall.setLogic(Logic.FALSE);
        }
    }
    public void activateWalls() {
        for(ElementalWall wall : linkedWalls) {
            wall.setLogic(Logic.TRUE);
        }
    }
}
