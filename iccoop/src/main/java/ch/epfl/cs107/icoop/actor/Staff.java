package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/**
 * The Staff class represents an elemental item in the ICoop game.
 * This item can fire projectiles of the assigned element (FIRE, WATER).
 */
public class Staff extends ElementalItem implements ICoopInteractionVisitor {
    private final static int ANIMATION_DURATION = 8;
    private final Animation animation;

    /**
     * Constructor for the Staff class.
     * Initializes the staff based on the element provided and sets up the sprite animation.
     *
     * @param area (Area) The area to which the staff belongs
     * @param orientation (Orientation) The initial orientation of the staff
     * @param position (DiscreteCoordinates): The initial position of the staff in the area
     * @param element (Element) The elemental type of the staff (FIRE or WATER)
     */
    public Staff(Area area, Orientation orientation, DiscreteCoordinates position, Element element) {
        super(area, orientation, position, element);
        String spriteName;
        RPGSprite [] sprites = new RPGSprite[ANIMATION_DURATION];

        /// Determine sprite name based on the element
        if(element == Element.FIRE){
            spriteName = "icoop/staff_fire";
        }
        else{
            spriteName = "icoop/staff_water";
        }
        /// Initialize sprites for animation
        for (int i = 0; i < ANIMATION_DURATION; i++) {
            sprites[i] = new RPGSprite(spriteName, 2, 2, this , new RegionOfInterest(i *
                    32, 0, 32, 32), new Vector(-0.5f, 0));
        }
        animation = new Animation(ANIMATION_DURATION, sprites);

    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }
    @Override
    public void update(float deltaTime) {
        animation.update(deltaTime);
        super.update(deltaTime);
    }
    /**
     * Fires a fire projectile from the staff.
     * Registers the projectile in the area.
     */
    public void fireProjectile() {
        DiscreteCoordinates firePosition = getCurrentMainCellCoordinates();

        StaffProjectile fireProjectile = new StaffProjectile(getOwnerArea(), getOrientation(), firePosition, 7, 5, Element.FIRE);

        getOwnerArea().registerActor(fireProjectile);
    }
    /**
     * Fires a water projectile from the staff.
     * Registers the projectile in the area.
     */
    public void waterProjectile() {
        DiscreteCoordinates waterPosition = getCurrentMainCellCoordinates();

        StaffProjectile waterProjectile = new StaffProjectile(getOwnerArea(), getOrientation(), waterPosition, 7, 5, Element.WATER);

        getOwnerArea().registerActor(waterProjectile);
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    @Override
    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }
}
