package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.play.engine.actor.Graphics;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

public class WoodDisplay implements Graphics {
    private static int totalWood;
    private final Sprite background;
    private final Sprite[] digitsSprites = new Sprite[10];

    /**
     * Constructs the WoodDisplay and initializes its sprites
     *
     * @param totalWood (int) the initial amount of wood to display
     */
    public WoodDisplay(int totalWood) {
        WoodDisplay.totalWood = totalWood;
        // Fond
        background = new Sprite("icoop/woodDisplay", 4.7f, 4.7f, null);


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

        // Limits totalWood at 999
        int displayWood = Math.min(totalWood, 999);
        String numStr = String.format("%03d", displayWood);

        // Set position of the background sprite
        float bgWidth = 4.0f;
        Vector bgPos = anchor.add(new Vector(width - bgWidth - 2.4f, height -3.48f));
        background.setRelativeTransform(Transform.I.translated(bgPos.x, bgPos.y));
        background.draw(canvas);

        // Set positions of the digit sprites within the background
        float startX = bgPos.x + 2.05f;
        float startY = bgPos.y + 2.1f;
        float offset = 0.65f;

        for (int i = 0; i < numStr.length(); i++) {
            int digit = Character.getNumericValue(numStr.charAt(i));
            Sprite digitSprite = digitsSprites[digit];
            digitSprite.setRelativeTransform(Transform.I.translated(startX + i * offset, startY));
            digitSprite.draw(canvas);
        }
    }

    /**
     * Increases the total wood count by a specified amount
     *
     * @param amount (int) the amount to increase the wood total by
     */
    public void increase(int amount) {
        totalWood += amount;
        totalWood = Math.min(totalWood, 999);
    }
    /**
     * Decreases the total wood count by a specified amount
     *
     * @param amount (int) the amount to decrease the wood total by
     */
    public void decrease(int amount) {
        totalWood = Math.max(0, totalWood - amount);
    }

    /**
     * Gets the current total wood count
     *
     * @return (int) the total amount of wood collected
     */
    public int getTotalWood() {
        return totalWood;
    }

    /**
     * Sets the total wood count to a specified value
     *
     * @param totalWood (int) the new total amount of wood
     */
    public void setTotalWood(int totalWood) {
        WoodDisplay.totalWood = totalWood;
    }
}
