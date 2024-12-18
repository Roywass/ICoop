package ch.epfl.cs107.icoop.area;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Window;

/**
 * Base class for all the areas of ICoop
 */
public abstract class ICoopArea extends Area implements ICoopRockAndObstacle, Logic {
    public static float DEFAULT_SCALE_FACTOR = 20.f;
    private float cameraScaleFactor = DEFAULT_SCALE_FACTOR;
    /**
     * Area specific callback to initialise the instance
     */
    protected abstract void createArea();

    /**
     * @return the player's spawn position in the area
     */
    public abstract DiscreteCoordinates [] getPlayerSpawnPosition();

    /**
     * Callback to initialise the instance of the area
     * @param window (Window): display context. Not null
     * @param fileSystem (FileSystem): given file system. Not null
     * @return true if the area is instantiated correctly, false otherwise
     */
    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            setBehavior(new ICoopBehavior(window, getTitle(), this));
            createArea();
            return true;
        }
        return false;
    }

    /**
     * Sets the camera scale factor for the area
     *
     * @param cameraScaleFactor (float) the new scale factor for the camera
     */
    public void setCameraScaleFactor(float cameraScaleFactor) {
        this.cameraScaleFactor = cameraScaleFactor;
    }

    /**
     * Getter for ICoop's scale factor
     * @return Scale factor in both the x-direction and the y-direction
     */
    @Override
    public float getCameraScaleFactor() {
        return cameraScaleFactor;
    }

    @Override
    public boolean isViewCentered() { return true; }

}

