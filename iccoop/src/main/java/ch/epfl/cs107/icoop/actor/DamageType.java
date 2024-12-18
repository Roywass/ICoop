package ch.epfl.cs107.icoop.actor;

/**
 * Interface defining the behavior for entities that can take damage
 */
public interface DamageType {

    /**
     * Enum representing different damage types
     */
    enum DAMAGE_TYPE {
        WATER, FIRE, PHYSICAL
    }
    /**
     * Determines if the entity can take damage of the specified type
     *
     * @param damageType (DAMAGE_TYPE) The type of damage
     * @return (boolean) True if the entity can take the specified damage, false otherwise
     */
    boolean canTakeDamages(DAMAGE_TYPE damageType);

    /**
     * Converts the damage type to its corresponding elemental entity type
     *
     * @param damageType (DAMAGE_TYPE) The type of damage
     * @return (ElementalEntity.Element) The corresponding elemental entity type, or null if no match
     */
    default ElementalEntity.Element damageToElement(DAMAGE_TYPE damageType){
        if(damageType == DAMAGE_TYPE.FIRE){
            return ElementalEntity.Element.FIRE;
        }
        if(damageType == DAMAGE_TYPE.WATER){
            return ElementalEntity.Element.WATER;
        }
        else{return null;}
    }
}

