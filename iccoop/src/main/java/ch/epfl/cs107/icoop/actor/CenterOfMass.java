package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;

/**
 * Represents the center of mass of a group of actors.
 */
public class CenterOfMass implements Actor {

    private final Actor[] actors;

    /**
     * Creates a CenterOfMass for a group of actors.
     *
     * @param actor (Actor) The first actor
     * @param restOfActors (Actor...) Additional actors
     */
    public CenterOfMass(Actor actor, Actor... restOfActors) {
        this.actors = new Actor[restOfActors.length + 1];
        actors[0] = actor;
        System.arraycopy(restOfActors, 0, this.actors, 1, restOfActors.length);
    }

    @Override
    public Vector getPosition() {
        Vector position = Vector.ZERO;
        for (Actor actor : actors) {
            position = position.add(actor.getPosition());
        }
        return position.mul(1f / actors.length);
    }

    @Override
    public Transform getTransform() {
        return Transform.I.translated(getPosition());
    }

    @Override
    public Vector getVelocity() {
        Vector velocity = Vector.ZERO;
        for (Actor actor : actors) {
            velocity = velocity.add(actor.getVelocity());
        }
        return velocity.mul(1f / actors.length);
    }

    /**
     * Centers the camera on the center of mass.
     *
     * @param area (Area) The area to center the camera on
     */
    public void centerCamera(Area area) {
        area.setViewCandidate(this);
    }
}
