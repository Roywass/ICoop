package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.engine.actor.Actor;

public interface DamageType {

    public DAMAGE_TYPE getDamageType();

    public enum DAMAGE_TYPE {
        WATER, FIRE, PHYSICAL;
    }
}
