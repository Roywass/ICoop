package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/**
 * Represents a key in the ICoop game.
 * The key is associated with a specific element (FIRE or WATER) and has a corresponding sprite.
 */
public class Key extends ElementalItem implements ICoopInteractionVisitor, Logic {
    private Sprite sprite;

    /**
     * Constructor for the Key class.
     * Initializes the key's sprite based on its element (FIRE or WATER).
     *
     * @param area (Area) The area where the key is placed
     * @param orientation (Orientation) The initial orientation of the key
     * @param position (DiscreteCoordinates) The position of the key in the area
     * @param element (Element) The element associated with the key (FIRE or WATER)
     */
    public Key(Area area, Orientation orientation, DiscreteCoordinates position, Element element) {
        super(area, orientation, position, element);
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
}
