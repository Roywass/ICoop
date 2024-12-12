package ch.epfl.cs107.icoop.handler;
import ch.epfl.cs107.play.areagame.handler.Inventory;
import ch.epfl.cs107.play.areagame.handler.InventoryItem;

public class ICoopInventory extends Inventory {

    public ICoopInventory(String pocketNames) {
        super(pocketNames);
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
