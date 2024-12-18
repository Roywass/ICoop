package ch.epfl.cs107.icoop.handler;
import ch.epfl.cs107.play.areagame.handler.Inventory;
import ch.epfl.cs107.play.areagame.handler.InventoryItem;

/**
 * An inventory specific to the ICoop game.
 */

public class ICoopInventory extends Inventory {

    /**
     * Constructor for ICoopInventory
     *
     * @param pocketName (String) the name of the pocket in the inventory, not null
     */
    public ICoopInventory(String pocketName) {
        super(pocketName);
    }
    @Override
    public boolean addPocketItem(InventoryItem item, int quantity) {
        if(item instanceof ICoopItem) {
            super.addPocketItem(item, quantity);
        }
        return false;
    }
    @Override
    public boolean removePocketItem(InventoryItem item, int quantity) {
        if(item instanceof ICoopItem) {
            super.removePocketItem(item, quantity);
        }
        return false;
    }

}
