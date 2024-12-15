package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.KeyBindings;
import ch.epfl.cs107.icoop.handler.*;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.areagame.handler.InventoryItem;
import ch.epfl.cs107.play.engine.actor.Entity;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Button;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.icoop.actor.Explosives;

import javax.swing.text.JTextComponent;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A ICoopPlayer is a player for the ICoop game.
 */
public class ICoopPlayer extends MovableAreaEntity implements ICoopInteractionVisitor, Interactor, Interactable, ElementalEntity, DamageType{

    private final static int MOVE_DURATION = 5;
    private final Sprite sprite;
    private OrientedAnimation currentAnimation;
    private float hp;
    private KeyBindings.PlayerKeyBindings playerKeyBindings;
    private boolean useitem;
    private boolean switchitem;
    private final Element element;
    final Vector anchor = new Vector(0, 0);
    final Orientation[] orders = {Orientation.DOWN, Orientation.RIGHT , Orientation.UP, Orientation.LEFT};
    private Door passedDoor;
    private boolean inDoor;
    private ICoopPlayerIntercationHandler handler;
    private Explosives bombActivated;
    private boolean bombIsActivated;
    private Health health;
    private final static int MAX_LIFE = 20;
    private int timerImmune = -1;
    private DAMAGE_TYPE damageType;
    private boolean drawIsImmune = false;
    private boolean isImmune = false;
    private Orb orbInteraction;
    private DialogHandler dialog;
    private boolean orbCollected = false;
    private boolean onPressurePlate;
    private PressurePlate thePressurePlate;
    private ICoopInventory inventory = new ICoopInventory("inventory");
    private ICoopItem currentItem;
    private List<ICoopItem> inventoryList = new ArrayList<ICoopItem>();
    private int pocketNumber;
    private ICoopPlayerStatusGUI playerGui;
    private boolean needFlip;
    private Staff firestaff;
    private Staff waterstaff;

    /**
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
        this.hp = 10;
        sprite = new Sprite(spriteName, 1.f, 1.f, this);
        currentAnimation = new OrientedAnimation(spriteName, 4, this ,
                anchor , orders , 4, 1, 2, 16, 32,
                true);
        if(element == Element.FIRE){
            this.playerKeyBindings = KeyBindings.RED_PLAYER_KEY_BINDINGS;
            this.needFlip = true;
        }
        else if (element == Element.WATER) {
            this.playerKeyBindings = KeyBindings.BLUE_PLAYER_KEY_BINDINGS;
            this.needFlip = false;
        }
        this.handler = new ICoopPlayerIntercationHandler();
        health = new Health(this , Transform.I.translated(0, 1.75f), MAX_LIFE ,
                true);
        this.inventory.addPocketItem(ICoopItem.EXPLOSIVES, 3);
        this.inventory.addPocketItem(ICoopItem.SWORD, 1);
        inventoryList.add(ICoopItem.EXPLOSIVES);
        inventoryList.add(ICoopItem.SWORD);
        inventoryList.add(ICoopItem.FIREKEY);
        inventoryList.add(ICoopItem.WATERKEY);
        inventoryList.add(ICoopItem.FIRESTAFF);
        inventoryList.add(ICoopItem.WATERSTAFF);
        this.currentItem = inventoryList.get(pocketNumber);
        this.playerGui = new ICoopPlayerStatusGUI(this, needFlip);
    }

    /**
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     */
    @Override
    public void update(float deltaTime) {


        Keyboard keyboard = getOwnerArea().getKeyboard();
        useitem = keyboard.get(playerKeyBindings.useItem()).isPressed();
        switchitem = keyboard.get(playerKeyBindings.switchItem()).isPressed();

        switchItem();
        if(!inventory.contains(getCurrentItem())){
            switchItem();
        }


        if(useitem){
            switch (currentItem){
                case EXPLOSIVES :
                    if(inventory.contains(ICoopItem.EXPLOSIVES)){
                        if(getOwnerArea().canEnterAreaCells(new Explosives(getOwnerArea(), Orientation.DOWN, this.getFieldOfViewCells().get(0)), getFieldOfViewCells())){
                            inventory.removePocketItem(ICoopItem.EXPLOSIVES, 1);
                            Explosives explosives = new Explosives(getOwnerArea(), Orientation.DOWN, this.getFieldOfViewCells().get(0));
                            getOwnerArea().registerActor(explosives);
                            bombIsActivated = true;
                            bombActivated = explosives;
                            bombActivated.isActivated();
                        }
                    }
                case FIRESTAFF:
                    if(inventory.contains(ICoopItem.FIRESTAFF)){
                        firestaff = new Staff(getOwnerArea(), getOrientation(), getCurrentMainCellCoordinates(), Element.FIRE);
                        firestaff.fireProjectile();
                    }
                case WATERSTAFF:
                    if(inventory.contains(ICoopItem.WATERSTAFF)){
                        waterstaff = new Staff(getOwnerArea(), getOrientation(), getCurrentMainCellCoordinates(), Element.WATER);
                        waterstaff.waterProjectile();
                    }
            }

        }

        if(!onPressurePlate && thePressurePlate != null){
            thePressurePlate.activateWalls();
        }
        clearOnPressurePlate();

        moveIfPressed(Orientation.LEFT, keyboard.get(playerKeyBindings.left()));
        moveIfPressed(Orientation.UP, keyboard.get(playerKeyBindings.up()));
        moveIfPressed(Orientation.RIGHT, keyboard.get(playerKeyBindings.right()));
        moveIfPressed(Orientation.DOWN, keyboard.get(playerKeyBindings.down()));
        if(isDisplacementOccurs()){
            currentAnimation.update(deltaTime);
        }
        else{
            resetMotion();
        }

        timerImmune -= deltaTime;
        if(timerImmune <= 0){
            setIsImmune(false);
        }
        super.update(deltaTime);
        drawIsImmune = false;
    }
    public ICoopItem getCurrentItem(){
        return currentItem;
    }

    public Element damageToElement(DAMAGE_TYPE damageType){
        if(damageType == DAMAGE_TYPE.FIRE){
            return Element.FIRE;
        }
        if(damageType == DAMAGE_TYPE.WATER){
            return Element.WATER;
        }
        else{return null;}
    }

    public void setTimerImmune(int timer){
        timerImmune = timer;
    }

    public boolean isInvulnerable(DAMAGE_TYPE damageType){

        if(this.element.equals(damageToElement(damageType))){
            return true;
        }
        return false;
    }
    public boolean getIsImmune(){
        return isImmune;
    }
    public void setIsImmune(boolean immune){
        isImmune = immune;
        if(immune){
            timerImmune = 24;
        }
    }

    @Override
    public boolean canTakeDamages(DAMAGE_TYPE damageType) {
        if(damageToElement(damageType) == element){
            return false;
        }
        return true;
    }

    @Override
    public DAMAGE_TYPE getDamageType() {
        return damageType;
    }

    public void switchItem(){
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
     * @param canvas target, not null
     */
    @Override
    public void draw(Canvas canvas) {
        if(timerImmune >= 0 && timerImmune % 6 == 0 ){
            currentAnimation.draw(canvas);
        } else if (timerImmune <= 0) {
            currentAnimation.draw(canvas);
        }
        health.draw(canvas);
        playerGui.draw(canvas);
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
        return useitem;
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v ).interactWith(this, isCellInteraction);
    }

    public boolean canCollectItem(Orb orb){
        return orb.getElement().equals(element);
    }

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
     * @return true if the hp level is <= 0
     */
    public boolean isWeak() {
        return (hp <= 0.f);
    }

    /**
     * Center the camera on the player
     */
    public void centerCamera() {
        getOwnerArea().setViewCandidate(this);
    }
    public boolean getInDoor(){return inDoor;}
    public Door getPassedDoor(){return passedDoor;}

    public void clearInDoor(){inDoor = false;}
    public void clearPassedDoor(){passedDoor = null;}

    public boolean getbombIsActivated(){return bombIsActivated;}
    public Explosives getBombActivated(){return bombActivated;}

    public void clearBombIsActivated(){bombIsActivated = false;}
    public void clearBombActivated(){bombActivated = null;}

    public boolean getOrbCollected(){return orbCollected;}

    public PressurePlate getPressurePlate(){
        return thePressurePlate;
    }
    public boolean getOnPressurePlate(){
        return onPressurePlate;
    }
    public void clearOnPressurePlate(){
        onPressurePlate = false;
    }
    public void clearPressurePlate(){
        thePressurePlate = null;
    }
    private class ICoopPlayerIntercationHandler implements ICoopInteractionVisitor{

        @Override
        public void interactWith(Door door, boolean isCellInteraction){
            passedDoor = door;
            inDoor = true;
        }
        @Override
        public void interactWith(Explosives explosives, boolean isCellInteraction){
            bombActivated = explosives;
            if(isCellInteraction){
                bombActivated.leaveArea();
                inventory.addPocketItem(ICoopItem.EXPLOSIVES, 1);
            }
            if(useitem){
                bombIsActivated = true;
                bombActivated.isActivated();
            }
        }
        @Override
        public void interactWith(Orb orb, boolean isCellInteraction) {
            if(canCollectItem(orb)){
                orb.leaveArea();
                dialog.publish(orb.getDialogue());
                orbCollected = true;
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
            if(staff.getElement().equals(element)){
                staff.leaveArea();
                if(staff.getElement().equals(Element.FIRE)){
                    inventory.addPocketItem(ICoopItem.FIRESTAFF, 1);
                }
                else if(staff.getElement().equals(Element.WATER)){
                    waterstaff = staff;
                    inventory.addPocketItem(ICoopItem.WATERSTAFF, 1);
                }
            }

        }
    }
}

