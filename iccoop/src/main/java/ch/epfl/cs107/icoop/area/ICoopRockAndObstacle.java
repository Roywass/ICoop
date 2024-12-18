package ch.epfl.cs107.icoop.area;

/**
 * Interface to add rocks and obstacles in an area
 */
public interface ICoopRockAndObstacle {
    /**
     * Adds a rock at the specified position
     *
     * @param x (int): x-coordinate of the rock's position
     * @param y (int): y-coordinate of the rock's position
     */
    void addRock(int x, int y);
    /**
     * Adds an obstacle at the specified position
     *
     * @param x (int): x-coordinate of the obstacle's position
     * @param y (int): y-coordinate of the obstacle's position
     */
    void addObstacle(int x, int y);
}
