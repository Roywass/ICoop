package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.play.engine.actor.Graphics;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

/**
 * Class responsible for displaying the total number of coins in the game
 */
public class CoinsDisplay implements Graphics {
    private static int totalCoins;
    private final Sprite background;
    private final Sprite[] digitsSprites = new Sprite[10];

    /**
     * Constructs the CoinsDisplay and initializes the sprites
     *
     * @param totalCoins (int) the initial total number of coins to display
     */
    public CoinsDisplay(int totalCoins) {
        CoinsDisplay.totalCoins = totalCoins;
        background = new Sprite("icoop/coinsDisplay", 4.0f, 1.8f, null);

        for (int i = 0; i < 10; i++) {

            int[][] digitPositions = {
                    {16, 32}, // 0
                    {0, 0},   // 1
                    {16, 0},  // 2
                    {32, 0},  // 3
                    {48, 0},  // 4
                    {0, 16},  // 5
                    {16, 16}, // 6
                    {32, 16}, // 7
                    {48, 16}, // 8
                    {0, 32}   // 9
            };
            int x = digitPositions[i][0];
            int y = digitPositions[i][1];
            RegionOfInterest roi = new RegionOfInterest(x, y, 16, 16);
            digitsSprites[i] = new Sprite("icoop/digits", 0.85f, 0.85f, null, roi);
        }
    }



    @Override
    public void draw(Canvas canvas) {
        if (canvas == null) return;
        float width = canvas.getTransform().getX().getX();
        float height = canvas.getTransform().getY().getY();

        float ratio = canvas.getWidth() / (float) canvas.getHeight();
        if (ratio > 1)
            height = width / ratio;
        else
            width = height * ratio;

        // Calculate the anchor
        Vector origin = canvas.getTransform().getOrigin();
        Vector anchor = origin.sub(new Vector(width / 2, height / 2));

        // Limite totalCoins à 999
        int displayCoins = Math.min(totalCoins, 999);
        String numStr = String.format("%03d", displayCoins);

        // Set position of the background sprite
        Vector bgPos = anchor.add(new Vector(1.8f, height - 2.0f));
        background.setRelativeTransform(Transform.I.translated(bgPos.x, bgPos.y));
        background.draw(canvas);

        // Set positions of the digit sprites within the background
        float startX = bgPos.x + 1.5f;
        float startY = bgPos.y + 0.53f;
        float offset = 0.65f;

        for (int i = 0; i < numStr.length(); i++) {
            int digit = Character.getNumericValue(numStr.charAt(i));
            Sprite digitSprite = digitsSprites[digit];
            digitSprite.setRelativeTransform(Transform.I.translated(startX + i * offset, startY));
            digitSprite.draw(canvas);
        }
    }

    /**
     * Increases the total coin count by a specified amount
     *
     * @param amount (int) the amount to increase the coin total by
     */
    public void increase(int amount) {
        totalCoins += amount;
        totalCoins = Math.min(totalCoins, 999);
    }

    /**
     * Decreases the total coin count by a specified amount
     *
     * @param amount (int) the amount to decrease the coin total by
     */
    public void decrease(int amount) {
        totalCoins = Math.max(0, totalCoins - amount);
    }
    /**
     * Gets the current total coin count
     *
     * @return the total number of coins
     */
    public int getTotalCoins() {
        return totalCoins;
    }

    public void setTotalCoins(int totalCoins) {
        CoinsDisplay.totalCoins = totalCoins;
    }
}
