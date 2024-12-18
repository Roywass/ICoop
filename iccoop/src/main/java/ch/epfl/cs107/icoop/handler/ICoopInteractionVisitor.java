package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.area.ICoopBehavior;

import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;

/**
 * InteractionVisitor for the ICoop entities
 */
public interface ICoopInteractionVisitor extends AreaInteractionVisitor {

    /**
     * Default interaction between something and a cell
     *
     * @param cell (ICoopBehavior.ICoopCell) cell to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(ICoopBehavior.ICoopCell cell, boolean isCellInteraction){}

    /**
     * Default interaction between something and a player
     *
     * @param player (ICoopPlayer) player to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(ICoopPlayer player, boolean isCellInteraction){}

    /**
     * Default interaction between something and a door
     *
     * @param door (Door) door to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(Door door, boolean isCellInteraction){}

    /**
     * Default interaction between something and explosives
     *
     * @param explosives (Explosives) explosives to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(Explosives explosives, boolean isCellInteraction){}

    /**
     * Default interaction between something and a rock
     *
     * @param rock (Rock) rock to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(Rock rock, boolean isCellInteraction){}

    /**
     * Default interaction between something and an orb
     *
     * @param orb (Orb) orb to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(Orb orb, boolean isCellInteraction){}

    /**
     * Default interaction between something and an elemental wall
     *
     * @param wall (ElementalWall) wall to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(ElementalWall wall, boolean isCellInteraction){}

    /**
     * Default interaction between something and a heart
     *
     * @param heart (Heart) heart to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(Heart heart, boolean isCellInteraction){}

    /**
     * Default interaction between something and a pressure plate
     *
     * @param pressurePlate (PressurePlate) pressure plate to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(PressurePlate pressurePlate, boolean isCellInteraction){}

    /**
     * Default interaction between something and fire
     *
     * @param fire (Fire) fire to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(Fire fire, boolean isCellInteraction){}

    /**
     * Default interaction between something and a hell skull
     *
     * @param hellSkull (HellSkull) hell skull to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(HellSkull hellSkull, boolean isCellInteraction){}

    /**
     * Default interaction between something and a bomb foe
     *
     * @param bombFoe (BombFoe) bomb foe to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(BombFoe bombFoe, boolean isCellInteraction){}

    /**
     * Default interaction between something and a staff
     *
     * @param staff (Staff) staff to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(Staff staff, boolean isCellInteraction){}

    /**
     * Default interaction between something and a staff projectile
     *
     * @param staffProjectile (StaffProjectile) staff projectile to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(StaffProjectile staffProjectile, boolean isCellInteraction){}

    /**
     * Default interaction between something and a key
     *
     * @param key (Key) key to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(Key key, boolean isCellInteraction){}

    /**
     * Default interaction between something and a door dialog
     *
     * @param doorDialog (DoorDialog) door dialog to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(DoorDialog doorDialog, boolean isCellInteraction){}

    /**
     * Default interaction between something and a coin
     *
     * @param coin (Coin) coin to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(Coin coin, boolean isCellInteraction){}

    /**
     * Default interaction between something and a buisson
     *
     * @param buisson (Buisson) buisson to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(Buisson buisson, boolean isCellInteraction){}

    /**
     * Default interaction between something and a branch
     *
     * @param branch (Branch) branch to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(Branch branch, boolean isCellInteraction){}

    /**
     * Default interaction between something and a PNJ
     *
     * @param pnj (PNJ) PNJ to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(PNJ pnj, boolean isCellInteraction){}

    /**
     * Default interaction between something and an arrow
     *
     * @param arrow (Arrow) arrow to interact with, not null
     * @param isCellInteraction (boolean) indicates if the interaction involves a cell
     */
    default void interactWith(Arrow arrow, boolean isCellInteraction){}

    default void interactWith(Kcolrog kcolrog, boolean isCellInteraction){}
}

