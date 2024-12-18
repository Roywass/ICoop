package ch.epfl.cs107.icoop.area;

import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.AreaBehavior;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;

import ch.epfl.cs107.play.window.Window;

/**
 * This class defines the behavior of the ICoop game area
 */
public final class ICoopBehavior extends AreaBehavior {
    private final ICoopRockAndObstacle rockAndObstacle;
    /**
     * Default ICoopBehavior Constructor
     *
     * @param window (Window), not null
     * @param name   (String): Name of the Behavior, not null
     */
    public ICoopBehavior(Window window, String name, ICoopRockAndObstacle rockAndObstacle) {
        super(window, name);
        this.rockAndObstacle = rockAndObstacle;
        int height = getHeight();
        int width = getWidth();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                ICoopCellType color = ICoopCellType.toType(getRGB(height - 1 - y, x));
                setCell(x, y, new ICoopCell(x, y, color));

            }
        }
    }

    /**
     * Enum representing different types of cells in the ICoop game
     */
    public enum ICoopCellType{
        //https://stackoverflow.com/questions/25761438/understanding-bufferedimage-getrgb-output-values
        NULL(0, false , false),
        WALL(-16777216, false , false),
        IMPASSABLE (-8750470, false , true),
        INTERACT(-256, true , true),
        DOOR(-195580, true , true),
        WALKABLE(-1, true , true),
        ROCK(-16777204, true , true),
        OBSTACLE (-16723187, true , true)
        ;

        final int type;
        final boolean isWalkable;
        final boolean canFly;


        ICoopCellType(int type, boolean isWalkable, boolean canFly) {
            this.type = type;
            this.isWalkable = isWalkable;
            this.canFly = canFly;
        }

        /**
         * Converts an integer RGB value to the corresponding ICoopCellType.
         *
         * @param type (int): the RGB value representing the cell's color
         * @return ICoopCellType: the corresponding cell type
         */
        public static ICoopCellType toType(int type) {
            for (ICoopCellType ict : ICoopCellType.values()) {
                if (ict.type == type)
                    return ict;
            }
            // When you add a new color, you can print the int value here before assign it to a type
            //System.out.println(type);
            return NULL;
        }
    }

    /**
     * Cell adapted to the ICoop game
     */
    public class ICoopCell extends Cell implements ICoopInteractionVisitor, Interactable {
        /// Type of the cell following the enum
        private final ICoopCellType type;

        /**
         * Default ICoopCell Constructor
         *
         * @param x    (int): x coordinate of the cell
         * @param y    (int): y coordinate of the cell
         * @param type (EnigmeCellType), not null
         */
        public ICoopCell(int x, int y, ICoopCellType type) {
            super(x, y);
            this.type = type;
            if(type.equals(ICoopCellType.ROCK)){
                rockAndObstacle.addRock(x, y);
            }
            if(type.equals(ICoopCellType.OBSTACLE)){
                rockAndObstacle.addObstacle(x, y);
            }
        }

        @Override
        protected boolean canLeave(Interactable entity) {
            return true;
        }
        /**
         * Determines if an entity can enter this cell
         * The entry conditions depend on the type of the entity and the cell
         *
         * @param entity (Interactable): the entity attempting to enter the cell
         * @return (boolean): true if the entity can enter the cell
         */
        @Override
        protected boolean canEnter(Interactable entity) {
            if(entity instanceof Unstoppable) {
                return true;
            }

            for( Interactable interactable : entities) {
                if(interactable instanceof ElementalWall && entity instanceof ICoopPlayer ) {
                    if(((ElementalWall) interactable).getLogic().isOff()){return true;}
                    else return ((ElementalWall) interactable).getElement().equals(((ICoopPlayer) entity).getElement());
                    }
                else if(interactable.takeCellSpace()) {
                    return false;
                }
            }
            return type.isWalkable;
        }

        @Override
        public boolean isCellInteractable() {
            return true;
        }

        @Override
        public boolean isViewInteractable() {
            return false;
        }

        @Override
        public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
            ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
        }
    }
}


