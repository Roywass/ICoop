package ch.epfl.cs107.icoop.actor;

public interface ElementalEntity {
    public Element getElement();

    public enum Element {
        WATER, FIRE
    }

}
