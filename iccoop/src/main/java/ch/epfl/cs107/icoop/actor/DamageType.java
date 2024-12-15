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

    default ElementalEntity.Element damageToElement(DAMAGE_TYPE damageType){
        if(damageType == DAMAGE_TYPE.FIRE){
            return ElementalEntity.Element.FIRE;
        }
        if(damageType == DAMAGE_TYPE.WATER){
            return ElementalEntity.Element.WATER;
        }
        else{return null;}
    }
    default DAMAGE_TYPE damageTypeFromElement(ElementalEntity.Element element){
        if(element == ElementalEntity.Element.FIRE){
            return DAMAGE_TYPE.FIRE;
        }
        if(element == ElementalEntity.Element.WATER){
            return DAMAGE_TYPE.WATER;
        }
        else{return null;}
    }
}

