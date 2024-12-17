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
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Orb extends ElementalItem implements ICoopInteractionVisitor {
    public final static int ANIMATION_FRAMES = 6;
    public final static int ANIMATION_DURATION = 24;
    public final Sprite[] sprites = new Sprite[ANIMATION_FRAMES];
    private Animation animation;
    private OrbType type;

    public Orb(Area area, Orientation orientation, DiscreteCoordinates position, OrbType type) {
        super(area, orientation, position, type.element);
        this.type = type;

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
    public OrbType getType() {
        return type;
    }
    public Dialog getDialogue(){
        return new Dialog(type.msg);
    }

    public enum OrbType{
        WATER("orb_water_msg", 0, Element.WATER),
        FIRE("orb_fire_msg", 64, Element.FIRE)
        ;

        final String msg;
        final int spriteYDelta;
        final Element element;

        OrbType(String msg, int spriteYDelta, Element element) {
            this.msg = msg;
            this.spriteYDelta = spriteYDelta;
            this.element = element;
        }
    }
}
