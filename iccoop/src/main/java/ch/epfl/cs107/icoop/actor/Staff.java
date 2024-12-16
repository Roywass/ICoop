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

public class Staff extends ElementalItem implements ICoopInteractionVisitor {
    private String spriteName;
    private RPGSprite [] sprites = new RPGSprite[ANIMATION_DURATION];
    private final static int ANIMATION_DURATION = 8;
    private final static int ANIMATION_FRAMES = 8;
    private Animation animation;

    public Staff(Area area, Orientation orientation, DiscreteCoordinates position, Element element) {
        super(area, orientation, position, element);
        if(element == Element.FIRE){
            this.spriteName = "icoop/staff_fire";
        }
        else{
            this.spriteName = "icoop/staff_water";
        }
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

    public void fireProjectile() {
        DiscreteCoordinates firePosition = getCurrentMainCellCoordinates().jump(getOrientation().toVector());

        StaffProjectile fireProjectile = new StaffProjectile(getOwnerArea(), getOrientation(), firePosition, 0.3, 5, Element.FIRE);

        getOwnerArea().registerActor(fireProjectile);
    }

    public void waterProjectile() {
        DiscreteCoordinates waterPosition = getCurrentMainCellCoordinates().jump(getOrientation().toVector());

        StaffProjectile waterProjectile = new StaffProjectile(getOwnerArea(), getOrientation(), waterPosition, 0.3, 5, Element.WATER);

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
