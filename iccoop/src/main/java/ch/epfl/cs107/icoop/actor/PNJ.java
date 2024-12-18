package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.ICoop;
import ch.epfl.cs107.icoop.area.ICoopBehavior;
import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static ch.epfl.cs107.play.math.Orientation.*;

public class PNJ extends AreaEntity implements Interactable, ICoopInteractionVisitor {
    private Logic logicDialog;
    private Animation animation;
    private boolean isActivated = false;
    private Sprite spriteIdle;
    private Sprite spriteTalking;
    private Sprite spriteHappy;
    private Animation[] animations = new Animation[12];
    private Sprite testSprite;

    public  PNJ(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);

        final Vector anchor = new Vector(0, 0);
        final Orientation[] orders = {DOWN, RIGHT , UP, Orientation.LEFT};

        for (int i = 1; i <= 12; i++) {
            // Assurez-vous de passer les bonnes dimensions de sprite (128x128) ici
            animations[i - 1] = new Animation("/icoop/High_Jump/high_jump" + i, 12, 128.f, 128.f, this, 128, 128, anchor, 4, false);
        }

        RegionOfInterest roiIdle = new RegionOfInterest(0, 0, 16, 16);
        // Test avec un seul sprite statique pour vérifier le chargement de l'image
        testSprite = new Sprite("/icoop/High_Jump/high_jump1", 128.f, 128.f, this, roiIdle, anchor);

// Affichage du sprite statique




        //spriteIdle = new Sprite("icoop/knight", 3.0f, 3.0f, this);

        //RegionOfInterest roiTalking = new RegionOfInterest(16, 0, 16, 16);
        //spriteTalking = new Sprite("icoop/sultan_shop", 1.0f, 1.0f, null, roiTalking);

        //RegionOfInterest roiHappy = new RegionOfInterest(32, 0, 16, 16);
        //spriteHappy = new Sprite("icoop/sultan", 1.0f, 1.0f, null, roiHappy);

        this.logicDialog = Logic.FALSE;

    }
    public Dialog getDialogueNon() {
        return new Dialog("pas_echange");
    }
    public Dialog getDialogueOui() {
        return new Dialog("echange");
    }
    public Logic getLogicDialog() {
        return logicDialog;
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public boolean takeCellSpace() {
        return true;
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
    public void update(float deltaTime){
        animations[0].update(deltaTime);
    }

    @Override
    public void draw(Canvas canvas) {
        animations[0].draw(canvas);
        testSprite.draw(canvas);
    }

    public boolean getIsActivated() {
        return isActivated;
    }

    public void setIsActivated(boolean isActivated) {
        this.isActivated = isActivated;
    }
}

