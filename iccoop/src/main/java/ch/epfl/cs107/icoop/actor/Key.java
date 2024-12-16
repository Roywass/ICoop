package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public class Key extends ElementalItem implements ICoopInteractionVisitor, Logic {
    private Sprite sprite;
    private Logic logic;

    public Key(Area area, Orientation orientation, DiscreteCoordinates position, Element element) {
        super(area, orientation, position, element);
        this.logic = Logic.FALSE;
        if(element == Element.FIRE) {
            sprite  = new Sprite("icoop/key_red", 0.6f, 0.6f, this);
        }
        else if (element == Element.WATER) {
            sprite = new Sprite("icoop/key_blue", 0.6f, 0.6f, this);
        }
    }

    @Override
    public void draw(Canvas canvas) {
        sprite.draw(canvas);
        super.draw(canvas);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    @Override
    public boolean isOn() {
        return logic.isOn();
    }
    @Override
    public boolean isOff() {
        return logic.isOff();
    }

    public void setLogic(Logic logic) {
        this.logic = logic;
    }
}
