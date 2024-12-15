package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.Entity;

import javax.swing.text.Element;

public interface DamageType {

    public DAMAGE_TYPE getDamageType();

    public enum DAMAGE_TYPE {
        WATER, FIRE, PHYSICAL;
    }
    public boolean canTakeDamages(DAMAGE_TYPE damageType);
}

