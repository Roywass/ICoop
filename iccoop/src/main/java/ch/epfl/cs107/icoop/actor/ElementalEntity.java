package ch.epfl.cs107.icoop.actor;

/**
 * Interface for entities that have an elemental type
 */
public interface ElementalEntity {
    /**
     *
     * @return (Element) The element of the entity
     */
    Element getElement();

    /**
     * Enum representing possible elemental types
     */
    enum Element {
        WATER, FIRE
    }

}
