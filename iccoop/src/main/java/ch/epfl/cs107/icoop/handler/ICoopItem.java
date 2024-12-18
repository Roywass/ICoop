package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.icoop.actor.Explosives;
import ch.epfl.cs107.play.areagame.handler.InventoryItem;
import ch.epfl.cs107.play.engine.actor.Sprite;

public enum ICoopItem implements InventoryItem {
    SWORD("épee", 0, "icoop/sword.icon"),
    FIREKEY("clé rouge", 0, "icoop/key_red"),
    WATERKEY("clé bleu", 0,"icoop/key_blue"),
    FIRESTAFF("baton de feu", 0,"icoop/staff_fire.icon"),
    WATERSTAFF("baton d'eau", 0, "icoop/staff_water.icon"),
    EXPLOSIVES("explosif", 0, "icoop/explosive"),
    BOW("bow", 0, "icoop/bow.icon"),;



    private final String nom;
    private final int poche;
    private final String spriteName;

    ICoopItem(String nom, int poche, String spriteName) {
        this.nom = nom;
        this.poche = poche;
        this.spriteName = spriteName;
    }
    @Override
    public String getName(){
        return nom;
    }
    @Override
    public int getPocketId(){
        return poche;
    }
    public String getSpriteName(){
        return spriteName;
    }

}