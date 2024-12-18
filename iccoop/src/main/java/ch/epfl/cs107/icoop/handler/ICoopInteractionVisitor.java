package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.area.ICoopBehavior;

import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;

/**
 * InteractionVisitor for the ICoop entities
 */

public interface ICoopInteractionVisitor extends AreaInteractionVisitor {
    /// Add Interaction method with all non Abstract Interactable
    default void interactWith(ICoopBehavior.ICoopCell cell, boolean isCellInteraction){}
    default void interactWith(ICoopPlayer player, boolean isCellInteraction){}
    default void interactWith(Door door, boolean isCellInteraction){}
    default void interactWith(Explosives explosives, boolean isCellInteraction){}
    default void interactWith(Rock rock, boolean isCellInteraction){}
    default void interactWith(Orb orb, boolean isCellInteraction){}
    default void interactWith(ElementalWall wall, boolean isCellInteraction){}
    default void interactWith(Heart heart, boolean isCellInteraction){}
    default void interactWith(PressurePlate pressurePlate, boolean isCellInteraction){}
    default void interactWith(Fire fire, boolean isCellInteraction){}
    default void interactWith(HellSkull hellSkull, boolean isCellInteraction){}
    default void interactWith(BombFoe bombFoe, boolean isCellInteraction){}
    default void interactWith(Staff staff, boolean isCellInteraction){}
    default void interactWith(StaffProjectile staffProjectile, boolean isCellInteraction){}
    default void interactWith(Key key, boolean isCellInteraction){}
    default void interactWith(DoorDialog doorDialog, boolean isCellInteraction){}
    default void interactWith(Coin coin , boolean isCellInteraction){}
    default void interactWith(Buisson buisson, boolean isCellInteraction){}
    default void interactWith(Branch branch, boolean isCellInteraction){}
    default void interactWith(PNJ pnj, boolean isCellInteraction){}
    default void interactWith(Arrow arrow, boolean isCellInteraction){}
}
