package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;


/**
 * Implemenatention of Teleporter which is a special Door tant can be drawn
 */
public class Teleporter extends Door {
    private final RPGSprite sprite;
    /**
     * @param area (Area) area to which the teleporter belong
     * @param orientation (Orientation) the initial orientation of the teleporter
     * @param cellPrincipale (DiscreteCoordinates) the main position in the grid
     * @param destination (String) areaKey where the teleporter sends
     * @param signal (Logic) if the teleporter is activated
     * @param coordinates (DiscreteCoordinates[]) The positions of players upon arrival
     * @param otherCell (List<DiscreteCoordinates>) Additional cells occupied by the teleporter
     */
    public Teleporter(Area area, Orientation orientation, DiscreteCoordinates cellPrincipale, String destination, Logic signal, DiscreteCoordinates [] coordinates, List<DiscreteCoordinates> otherCell ) {
        super(area, orientation, cellPrincipale, destination, signal, coordinates, otherCell);

        sprite = new RPGSprite("shadow", 1, 1, this , new RegionOfInterest(0, 0, 32, 32));
    }

    /**
     * Draws the teleporter's sprite on the canvas if the signal is ON.
     *
     * @param canvas target, not null
     */
    @Override
    public void draw(Canvas canvas) {
        if(signal.isOn()) {
            sprite.draw(canvas);
        }
        super.draw(canvas);
    }
}

