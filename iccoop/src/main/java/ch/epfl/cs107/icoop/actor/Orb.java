package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/**
 * Represents an orb in the ICoop game.
 * The orb has a specific type (FIRE or WATER) and animates based on the type.
 */
public class Orb extends ElementalItem implements ICoopInteractionVisitor {
    private final static int ANIMATION_FRAMES = 6;
    private final static int ANIMATION_DURATION = 24;
    private final Animation animation;
    private final OrbType type;


    /**
     * Constructor for the Orb class.
     * Initializes the orb's sprite animation based on its type (FIRE or WATER).
     *
     * @param area (Area) The area where the orb is placed
     * @param orientation (Orientation) The initial orientation of the orb
     * @param position (DiscreteCoordinates) The position of the orb in the area
     * @param type (OrbType) The type of the orb (WATER or FIRE)
     */
    public Orb(Area area, Orientation orientation, DiscreteCoordinates position, OrbType type) {
        super(area, orientation, position, type.element);
        this.type = type;
        final Sprite[] sprites = new Sprite[ANIMATION_FRAMES];


        /// Initialize the orb's sprites based on its type
        for (int i = 0; i < ANIMATION_FRAMES; i++) {
            sprites[i] = new RPGSprite("icoop/orb", 1, 1, this ,
                    new RegionOfInterest(i * 32, type.spriteYDelta , 32, 32));
        }
        animation = new Animation(ANIMATION_DURATION / ANIMATION_FRAMES , sprites);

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
    public void draw(Canvas canvas){
        animation.draw(canvas);
    }

    @Override
    public void update(float deltaTime) {
        animation.update(deltaTime);
        super.update(deltaTime);
    }

    /**
     * Returns the dialog message associated with the orb's type
     *
     * @return (Dialog) The dialog message to be displayed for this orb
     */
    public Dialog getDialogue(){
        return new Dialog(type.msg);
    }

    /**
     * Enum representing the different types of orbs in the game.
     * Each type has a specific element (FIRE or WATER) and a corresponding sprite Y-coordinate.
     */
    public enum OrbType{
        WATER("orb_water_msg", 0, Element.WATER),
        FIRE("orb_fire_msg", 64, Element.FIRE)
        ;

        private final String msg;
        private final int spriteYDelta;
        private final Element element;

        /**
         * Constructor for the OrbType enum.
         *
         * @param msg (String) The message associated with this orb type
         * @param spriteYDelta (int) The Y-coordinate offset for the orb's sprite
         * @param element (Element) The element type (WATER or FIRE) for this orb
         */
        OrbType(String msg, int spriteYDelta, Element element) {
            this.msg = msg;
            this.spriteYDelta = spriteYDelta;
            this.element = element;
        }
    }
}
