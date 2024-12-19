package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.KeyBindings;
import ch.epfl.cs107.icoop.area.maps.SanctumEntrance;
import ch.epfl.cs107.icoop.handler.*;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Button;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static ch.epfl.cs107.play.math.Orientation.*;

/**
 * A ICoopPlayer is a player for the ICoop game.
 */
public class ICoopPlayer extends MovableAreaEntity implements ICoopInteractionVisitor, Interactor, Interactable, ElementalEntity, DamageType{

    private final static int MOVE_DURATION = 5;
    private final static int SWORD_ANIMATION_DURATION = 2;
    private final static int STAFF_ANIMATION_DURATION = 2;

    private final OrientedAnimation currentAnimation;
    private OrientedAnimation swordAnimation;
    private OrientedAnimation staffAnimation;

    private KeyBindings.PlayerKeyBindings playerKeyBindings;
    private boolean useitem;
    private boolean switchitem;
    private final Element element;
    final Vector anchor = new Vector(0, 0);
    final Orientation[] orders = {DOWN, RIGHT , UP, Orientation.LEFT};
    private Door passedDoor;
    private boolean inDoor;
    private final ICoopPlayerIntercationHandler handler;
    private Explosives bombActivated;

    private final Health health;
    private final static int MAX_LIFE = 20;
    private int timerImmune = -1;
    private DAMAGE_TYPE damageType;
    private boolean isImmune = false;
    private final DialogHandler dialog;
    private boolean orbCollected = false;
    private boolean onPressurePlate;
    private PressurePlate thePressurePlate;
    private final ICoopInventory inventory = new ICoopInventory("inventory");
    private ICoopItem currentItem;
    private final List<ICoopItem> inventoryList = new ArrayList<>();
    private int pocketNumber;
    private final ICoopPlayerStatusGUI playerGui;
    private boolean needFlip;
    private Staff waterstaff;
    private Staff firestaff;
    private StatePlayer state = StatePlayer.IDLE;
    private int timerSword =-1;
    private int timerStaff =-1;
    private int timerBow =-1;
    final Vector anchorStaff = new Vector(-.5f, -.20f);
    final Orientation[] ordersStaff = {DOWN , UP, RIGHT , LEFT};
    final Vector anchorSword = new Vector(-.5f, 0);
    final Orientation[] ordersSword = {DOWN , UP, RIGHT , LEFT};
    private int timerDialog = -1;
    private boolean verifDialogueFinale = false;
    private final CoinsDisplay coinsDisplay = new CoinsDisplay(150);
    private final WoodDisplay woodDisplay = new WoodDisplay(50);
    private boolean pnjInteraction = false;
    private boolean archer = false;

    private enum StatePlayer {
        IDLE,
        SWORD,
        STAFF,
        BOW
    }

    private void setStatePlayer(StatePlayer state) {
        this.state = state;
    }

    private StatePlayer getStatePlayer() {
        return state;
    }

    /**
     * Constructs an ICoopPlayer instance
     *
     * @param owner (Area) area to which the player belong
     * @param orientation (Orientation) the initial orientation of the player
     * @param coordinates (DiscreteCoordinates) the initial position in the grid
     * @param spriteName (String) name of the sprite used as graphical representation
     * @param element (String) name of the natural element of the player
     */
    public ICoopPlayer(Area owner, Orientation orientation, DiscreteCoordinates coordinates, String spriteName, Element element, DialogHandler dialog) {
        super(owner, orientation, coordinates);
        this.dialog = dialog;
        this.element = element;

        currentAnimation = new OrientedAnimation(spriteName, 4, this , anchor , orders , 4, 1, 2, 16, 32, true);

        if(element == Element.FIRE) {
            swordAnimation =  new OrientedAnimation("icoop/player.sword", SWORD_ANIMATION_DURATION , this , anchorSword , ordersSword , 4, 2, 2, 32, 32);
            staffAnimation = new OrientedAnimation("icoop/player2.staff_fire" , STAFF_ANIMATION_DURATION , this , anchorStaff , ordersStaff , 4, 2, 2, 32, 32);
            this.playerKeyBindings = KeyBindings.RED_PLAYER_KEY_BINDINGS;
            this.needFlip = true;

        }
        else if(element == Element.WATER) {
            swordAnimation =  new OrientedAnimation("icoop/player2.sword", SWORD_ANIMATION_DURATION , this , anchorSword , ordersSword , 4, 2, 2, 32, 32);
            staffAnimation = new OrientedAnimation("icoop/player.staff_water" , STAFF_ANIMATION_DURATION , this , anchorStaff , ordersStaff , 4, 2, 2, 32, 32);
            this.playerKeyBindings = KeyBindings.BLUE_PLAYER_KEY_BINDINGS;
            this.needFlip = false;
        }

        this.handler = new ICoopPlayerIntercationHandler();
        health = new Health(this , Transform.I.translated(0, 1.75f), MAX_LIFE ,
                true);
        this.inventory.addPocketItem(ICoopItem.EXPLOSIVES, 3);
        this.inventory.addPocketItem(ICoopItem.SWORD, 1);
        inventoryList.add(ICoopItem.SWORD);
        inventoryList.add(ICoopItem.FIRESTAFF);
        inventoryList.add(ICoopItem.WATERSTAFF);
        inventoryList.add(ICoopItem.EXPLOSIVES);
        inventoryList.add(ICoopItem.FIREKEY);
        inventoryList.add(ICoopItem.WATERKEY);
        inventoryList.add(ICoopItem.BOW);
        this.currentItem = inventoryList.get(pocketNumber);
        this.playerGui = new ICoopPlayerStatusGUI(this, needFlip);
    }

    /**
     * Updates the state of the player, including item usage, state transitions,
     * and interaction with the environment. Handles cooldowns for
     * actions and manages the player's movement and animations
     *
     * @param deltaTime (float) elapsed time since the last update, in seconds, non-negative
     */
    @Override
    public void update(float deltaTime) {

        timerImmune -= deltaTime;
        timerSword -= deltaTime;
        timerStaff -= deltaTime;
        timerDialog -= deltaTime;
        timerBow -= deltaTime;

        Keyboard keyboard = getOwnerArea().getKeyboard();
        useitem = keyboard.get(playerKeyBindings.useItem()).isPressed();
        switchitem = keyboard.get(playerKeyBindings.switchItem()).isPressed();
        pnjInteraction = keyboard.get(playerKeyBindings.pnjInteraction()).isPressed();

        switchItem();
        if(!inventory.contains(getCurrentItem())){
            switchItem();
        }

        if(useitem && getStatePlayer() == StatePlayer.IDLE){
            switch (currentItem){
                case EXPLOSIVES :
                    if(inventory.contains(ICoopItem.EXPLOSIVES)){
                        if(getOwnerArea().canEnterAreaCells(new Explosives(getOwnerArea(), DOWN, this.getFieldOfViewCells().getFirst()), getFieldOfViewCells())){
                            inventory.removePocketItem(ICoopItem.EXPLOSIVES, 1);
                            Explosives explosives = new Explosives(getOwnerArea(), DOWN, this.getFieldOfViewCells().getFirst());
                            getOwnerArea().registerActor(explosives);

                            bombActivated = explosives;
                            bombActivated.isActivated();
                        }
                    }
                    break;
                case FIRESTAFF:
                    if(inventory.contains(ICoopItem.FIRESTAFF)){
                        setStatePlayer(StatePlayer.STAFF);
                        damageType = DAMAGE_TYPE.FIRE;
                        firestaff = new Staff(getOwnerArea(), getOrientation(), getCurrentMainCellCoordinates(), Element.FIRE);
                        if (currentItem == ICoopItem.FIRESTAFF){
                            firestaff.fireProjectile();
                        }
                        setTimerStaff();
                        resetStaffMotion();
                    }
                    break;
                case WATERSTAFF:
                    if(inventory.contains(ICoopItem.WATERSTAFF)){
                        setStatePlayer(StatePlayer.STAFF);
                        damageType = DAMAGE_TYPE.WATER;
                        waterstaff = new Staff(getOwnerArea(), getOrientation(), getCurrentMainCellCoordinates(), Element.WATER);
                        if (currentItem == ICoopItem.WATERSTAFF){
                            waterstaff.waterProjectile();
                        }
                        setTimerStaff();
                        resetStaffMotion();
                    }
                    break;
                case SWORD:
                    if(inventory.contains(ICoopItem.SWORD)){
                        setStatePlayer(StatePlayer.SWORD);
                        damageType = DAMAGE_TYPE.PHYSICAL;
                        setTimerSword();
                        resetSwordMotion();
                    }
                    break;
                case BOW:
                    if(inventory.contains(ICoopItem.BOW) && timerBow <= 0){
                        setStatePlayer(StatePlayer.BOW);
                        damageType = DAMAGE_TYPE.PHYSICAL;
                        Arrow arrow = new Arrow(getOwnerArea(), getOrientation(), getCurrentMainCellCoordinates().jump(getOrientation().toVector()), 10, 6);
                        getOwnerArea().registerActor(arrow);
                        archer = true;
                        setTimerBow();
                    }
            }
        }


        if(state == StatePlayer.IDLE){
            moveIfPressed(Orientation.LEFT, keyboard.get(playerKeyBindings.left()));
            moveIfPressed(UP, keyboard.get(playerKeyBindings.up()));
            moveIfPressed(RIGHT, keyboard.get(playerKeyBindings.right()));
            moveIfPressed(DOWN, keyboard.get(playerKeyBindings.down()));
            if(isDisplacementOccurs()){
                if (state != StatePlayer.BOW || !useitem) {
                    currentAnimation.update(deltaTime);
                }

            }
            else{
                resetMotion();
            }
        }

        if(timerImmune <= 0){
            setIsImmune(false);
        }
        if(timerSword <= 0 && damageType == DAMAGE_TYPE.PHYSICAL) {
            setStatePlayer(StatePlayer.IDLE);
            damageType = null;
        }
        else if (timerStaff <= 0 && (damageType == DAMAGE_TYPE.WATER || damageType == DAMAGE_TYPE.FIRE)) {
            setStatePlayer(StatePlayer.IDLE);
            damageType = null;
        }
        else if (timerBow <= 0 && damageType == DAMAGE_TYPE.PHYSICAL && archer) {
            setStatePlayer(StatePlayer.IDLE);
            damageType = null;
            archer = false;
        } else{
            swordAnimation.update(deltaTime);
            staffAnimation.update(deltaTime);
        }


        if(!onPressurePlate && thePressurePlate != null){
            thePressurePlate.activateWalls();
        }
        clearOnPressurePlate();
        super.update(deltaTime);
    }
    /**
     *
     * @return (boolean) true if the player is sending an arrow, false otherwise
     */
    public boolean getArcher() {
        return archer;
    }
    /**
     *
     * @return (ICoopItem) the item currently held by the player
     */
    public ICoopItem getCurrentItem(){
        return currentItem;
    }

    private void setTimerStaff(){
        timerStaff = STAFF_ANIMATION_DURATION * 5;
    }

    private void setTimerBow(){
        timerBow = STAFF_ANIMATION_DURATION * 5;
    }

    private void setTimerSword(){
        timerSword = SWORD_ANIMATION_DURATION * 5;
    }

    /**
     * Sets the immunity timer for the player
     *
     * @param timer (int) the value to set as the immunity timer
     */
    public void setTimerImmune(int timer){
        timerImmune = timer;
    }

    /**
     * Checks if the player is not immune
     *
     * @return (boolean) true if the player is not immune, false otherwise
     */
    public boolean getIsNotImmune(){
        return !isImmune;
    }
    /**
     * Sets the immunity state for the player
     *
     * @param immune (boolean) the immunity state to set
     */
    public void setIsImmune(boolean immune){
        isImmune = immune;
        if(immune){
            timerImmune = 24;
        }
    }

    private void resetSwordMotion(){
        if(element.equals(Element.WATER)){
            swordAnimation =  new OrientedAnimation("icoop/player2.sword", SWORD_ANIMATION_DURATION , this , anchorSword , ordersSword , 4, 2, 2, 32, 32);
        }
        else if(element.equals(Element.FIRE)){
            swordAnimation =  new OrientedAnimation("icoop/player.sword", SWORD_ANIMATION_DURATION , this , anchorSword , ordersSword , 4, 2, 2, 32, 32);
        }

    }

    private void resetStaffMotion(){
        if(element.equals(Element.WATER)){
            staffAnimation = new OrientedAnimation("icoop/player2.staff_water" , STAFF_ANIMATION_DURATION , this , anchorStaff , ordersStaff , 4, 2, 2, 32, 32);
        }
        else if(element.equals(Element.FIRE)){
            staffAnimation = new OrientedAnimation("icoop/player.staff_fire" , STAFF_ANIMATION_DURATION , this , anchorStaff , ordersStaff , 4, 2, 2, 32, 32);

        }
    }

    @Override
    public boolean canTakeDamages(DAMAGE_TYPE damageType) {
        return damageToElement(damageType) != element;
    }

    private void switchItem(){
        if(switchitem){
            pocketNumber +=1;
            if(pocketNumber >= inventoryList.size()){
                pocketNumber = 0;
            }
            currentItem = inventoryList.get(pocketNumber);
            if(!inventory.contains(inventoryList.get(pocketNumber))){
                switchItem();
            }
        }
    }

    /**
     * Draws the player, animations, health bar, GUI, and resource displays
     *
     * @param canvas target, not null
     */
    @Override
    public void draw(Canvas canvas) {
        if(damageType == DAMAGE_TYPE.PHYSICAL) {
            swordAnimation.draw(canvas);
        }
        else if(damageType == DAMAGE_TYPE.FIRE || damageType == DAMAGE_TYPE.WATER){
            staffAnimation.draw(canvas);
        }
        else if (timerImmune >= 0 && timerImmune % 6 == 0 ){
            currentAnimation.draw(canvas);
        }
        else if (timerImmune <= 0) {
            currentAnimation.draw(canvas);
        }
        health.draw(canvas);
        playerGui.draw(canvas);
        coinsDisplay.draw(canvas);
        woodDisplay.draw(canvas);
    }

    @Override
    public boolean takeCellSpace() {
        return true;
    }

    @Override
    public boolean isCellInteractable() {
        return true;
    }

    @Override
    public boolean isViewInteractable() {
        return true;
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells(){
        return Collections.singletonList(getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
    }

    @Override
    public boolean wantsCellInteraction() {
        return true;
    }

    @Override
    public boolean wantsViewInteraction(){
        return timerSword > 0 || pnjInteraction;
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v ).interactWith(this, isCellInteraction);
    }

    /**
     * Determines if the specified orb can be collected
     *
     * @param orb (Orb) the orb to check
     * @return (boolean) true if the orb's element matches the player's element, false otherwise
     */
    public boolean canCollectItem(Orb orb){
        return orb.getElement().equals(element);
    }

    /**
     * Returns the health status of the player.
     *
     * @return (Health) the player's health
     */
    public Health getHealth() {
        return health;
    }

    /**
     * Orientate and Move this player in the given orientation if the given button is down
     *
     * @param orientation (Orientation): given orientation, not null
     * @param b           (Button): button corresponding to the given orientation, not null
     */
    private void moveIfPressed(Orientation orientation, Button b) {
        if (b.isDown()) {
            if (!isDisplacementOccurs()) {
                orientate(orientation);
                move(MOVE_DURATION);
            }
        }
    }

    /**
     * Leave an area by unregister this player
     */
    public void leaveArea() {
        getOwnerArea().unregisterActor(this);
    }

    /**
     * makes the player entering a given area
     * @param area     (Area):  the area to be entered, not null
     * @param position (DiscreteCoordinates): initial position in the entered area, not null
     */
    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        area.setViewCandidate(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
        resetMotion();
    }

    /**
     * @return the natural element of the player
     */
    @Override
    public Element getElement(){ return this.element;}

    /**
     * Returns whether the player is currently in a door.
     *
     * @return (boolean) true if the player is in a door, false otherwise
     */
    public boolean getInDoor(){return inDoor;}

    /**
     * Returns the door the player has passed through.
     *
     * @return (Door) the door the player passed, or null if no door was passed
     */
    public Door getPassedDoor(){return passedDoor;}

    /**
     * Clears the in-door status, setting it to false
     */
    public void clearInDoor(){inDoor = false;}

    /**
     * Clears the reference to the passed door
     */
    public void clearPassedDoor(){passedDoor = null;}

    /**
     * Checks if the orb has not been collected by the player.
     *
     * @return (boolean) true if the orb has not been collected, false otherwise
     */
    public boolean getOrbNotCollected(){return !orbCollected;}

    /**
     * Clears the on-pressure-plate status of the player, setting it to false
     */
    public void clearOnPressurePlate(){
        onPressurePlate = false;
    }

    /**
     * Returns whether the final dialogue verification is completed
     *
     * @return (boolean) true if the final dialogue verification is completed, false otherwise
     */
    public boolean getDialogueFin(){
        return verifDialogueFinale;
    }

    /**
     * Clears the final dialogue verification status, setting it to false
     */
    public void clearDialogueFin(){
        verifDialogueFinale = false;
    }

    private class ICoopPlayerIntercationHandler implements ICoopInteractionVisitor {

        @Override
        public void interactWith(Door door, boolean isCellInteraction) {
            if(door.signal.isOn()){
                passedDoor = door;
                inDoor = true;
            }

        }

        @Override
        public void interactWith(Explosives explosives, boolean isCellInteraction) {
            bombActivated = explosives;
            if (isCellInteraction&& !bombActivated.getIsActivated()) {
                bombActivated.leaveArea();
                inventory.addPocketItem(ICoopItem.EXPLOSIVES, 1);
            }
            if (useitem && getStatePlayer() == StatePlayer.SWORD) {
                bombActivated.isActivated();
            }
        }

        @Override
        public void interactWith(Orb orb, boolean isCellInteraction) {
            if (canCollectItem(orb)) {
                orb.leaveArea();
                dialog.publish(orb.getDialogue());
                orbCollected = true;
                orb.setLogicTrue();
            }
        }

        @Override
        public void interactWith(Heart heart, boolean isCellInteraction) {
            heart.leaveArea();
            getHealth().increase(1);
        }

        @Override
        public void interactWith(PressurePlate pressurePlate, boolean isCellInteraction) {
            thePressurePlate = pressurePlate;
            onPressurePlate = true;
            thePressurePlate.desactivateWalls();
        }

        @Override
        public void interactWith(Staff staff, boolean isCellInteraction) {
            if (staff.getElement().equals(element)) {
                staff.leaveArea();
                if (staff.getElement().equals(Element.FIRE)) {
                    firestaff = staff;
                    inventory.addPocketItem(ICoopItem.FIRESTAFF, 1);
                    staff.setLogicTrue();
                } else if (staff.getElement().equals(Element.WATER)) {
                    waterstaff = staff;
                    staff.setLogicTrue();
                    inventory.addPocketItem(ICoopItem.WATERSTAFF, 1);
                }
            }
        }

        @Override
        public void interactWith(BombFoe bombFoe, boolean isCellInteraction) {
            if (bombFoe.getIsNotImmune() && bombFoe.getStateFoe() != BombFoe.StateFoe.PROTECT && bombFoe.canTakeDamages(damageType)) {
                bombFoe.getHealth().decrease(2);
                bombFoe.setIsImmune(true);
            }
        }

        @Override
        public void interactWith(HellSkull hellSkull, boolean isCellInteraction) {
            if (hellSkull.getIsNotImmune() && hellSkull.canTakeDamages(damageType)) {
                hellSkull.getHealth().decrease(2);
                hellSkull.setIsImmune(true);
            }
        }

        @Override
        public void interactWith(Key key, boolean isCellInteraction) {
            if(key.getElement() == element){
                key.leaveArea();
                key.setLogicTrue();
            }
        }

        @Override
        public void interactWith(DoorDialog doorDialog, boolean isCellInteraction) {

            if(timerDialog <= 0){
                if(doorDialog.getOwnerArea() instanceof SanctumEntrance){
                    dialog.publish(doorDialog.getDialogueSanctum());
                    timerDialog = 60;
                    passedDoor = doorDialog;
                    inDoor = true;
                    verifDialogueFinale = true;
                }
                else{
                    dialog.publish(doorDialog.getDialogue());
                    timerDialog = 60;
                    if(doorDialog.getLogicDialog() != null &&doorDialog.getLogicDialog().isOn()){
                        passedDoor = doorDialog;
                        inDoor = true;
                        verifDialogueFinale = true;
                    }
                }
            }
        }

        @Override
        public void interactWith(Coin coin, boolean isCellInteraction) {
            coin.leaveArea();
            coinsDisplay.increase(coin.getAmount());
        }

        @Override
        public void interactWith(PNJ pnj, boolean isCellInteraction) {
            if(state != StatePlayer.SWORD) {
                pnjInteraction = false;
                dialog.publish(pnj.getDialogue());
                if (pnj.getTwoSteps() && coinsDisplay.getTotalCoins() >= 300 && woodDisplay.getTotalWood() >= 250) {
                    dialog.publish(pnj.getDialogueEnd());
                }
                if(pnj.getEchange() && coinsDisplay.getTotalCoins() >= 300 && woodDisplay.getTotalWood() >= 250 ){
                    woodDisplay.decrease(125);
                    coinsDisplay.decrease(150);
                    inventory.addPocketItem(ICoopItem.BOW, 1);
                    currentItem = ICoopItem.BOW;
                }
            }
        }

        @Override
        public void interactWith(Buisson buisson, boolean isCellInteraction) {
            buisson.setDeadTimer(2);
            buisson.setIsDead(true);
        }

        @Override
        public void interactWith(Branch branch, boolean isCellInteraction) {
            if(branch.getTimerBranchImune() <= 0) {
                branch.leaveArea();
                woodDisplay.increase(branch.getAmount());
            }
        }

        @Override
        public void interactWith(Kcolrog kcolrog, boolean isCellInteraction) {
            kcolrog.getHealth().decrease(1);
        }
    }

}