package ch.epfl.cs107.icoop.handler;


import ch.epfl.cs107.play.areagame.handler.InventoryItem;


/**
 * Enumeration representing the items in the ICoop game
 */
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

    /**
     * Constructor for an ICoopItem
     *
     * @param nom (String) The display name of the item, not null
     * @param poche (int) The ID of the pocket where the item is stored
     * @param spriteName (String) The name of the sprite for the item, not null
     */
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
    /**
     * Gets the name of the sprite associated with the item
     *
     * @return (String) The sprite name
     */
    public String getSpriteName(){
        return spriteName;
    }

}