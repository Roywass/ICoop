package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;

public class Teleporter extends Door {
    private RPGSprite sprite;

    public Teleporter(Area area, Orientation orientation, DiscreteCoordinates cellPrincipale, String destination, Logic signal, DiscreteCoordinates [] coordinates, List<DiscreteCoordinates> otherCell ) {
        super(area, orientation, cellPrincipale, destination, signal, coordinates, otherCell);

        sprite = new RPGSprite("shadow", 1, 1, this , new RegionOfInterest(0, 0, 32, 32));
    }

    @Override
    public void draw(Canvas canvas) {
        if(signal == Logic.TRUE) {
            sprite.draw(canvas);
        }
        super.draw(canvas);
    }
}

