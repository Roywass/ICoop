package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.play.engine.actor.Graphics;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

public class WoodDisplay implements Graphics {
    private static int totalWood;
    private Sprite background;
    private Sprite[] digitsSprites = new Sprite[10];

    // Positions des chiffres dans la sprite sheet
    private int[][] digitPositions = {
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

    public WoodDisplay(int totalWood) {
        this.totalWood = totalWood;
        // Fond
        background = new Sprite("icoop/coinsDisplay", 4.0f, 1.8f, null);

        // Chargement des chiffres
        for (int i = 0; i < 10; i++) {
            int x = digitPositions[i][0];
            int y = digitPositions[i][1];
            RegionOfInterest roi = new RegionOfInterest(x, y, 16, 16);
            digitsSprites[i] = new Sprite("icoop/digits", 0.85f, 0.85f, null, roi);
        }
    }

    public void update(float deltaTime) {
        // Vous pouvez modifier totalCoins ici si nécessaire
        // Par exemple : increase(1);
    }

    @Override
    public void draw(Canvas canvas) {
        if (canvas == null) return;

        // Calcul de la largeur et hauteur visibles
        float width = canvas.getTransform().getX().getX();
        float height = canvas.getTransform().getY().getY();

        float ratio = canvas.getWidth() / (float) canvas.getHeight();
        if (ratio > 1)
            height = width / ratio;
        else
            width = height * ratio;

        // Calcul de l'anchor (coin inférieur gauche de l'écran)
        Vector origin = canvas.getTransform().getOrigin();
        Vector anchor = origin.sub(new Vector(width / 2, height / 2));

        // Limiter totalWood à 999
        int displayWood = Math.min(totalWood, 999);
        String numStr = String.format("%03d", displayWood);

        // Position du background : on le place en haut à droite de l'écran.
        float bgWidth = 4.0f; // largeur du fond
        Vector bgPos = anchor.add(new Vector(width - bgWidth - 2.0f, height - 2.0f));
        background.setRelativeTransform(Transform.I.translated(bgPos.x, bgPos.y));
        background.draw(canvas);

        // Positions des chiffres à l'intérieur du background
        // Positions des chiffres à l'intérieur du background
        float startX = bgPos.x + 1.7f;
        float startY = bgPos.y + 0.53f;
        float offset = 0.65f; // Décalage positif pour aller vers la droite

// Afficher les chiffres dans l'ordre : centaines à gauche, unités à droite
        for (int i = 0; i < numStr.length(); i++) {
            int digit = Character.getNumericValue(numStr.charAt(i));
            Sprite digitSprite = digitsSprites[digit];
            digitSprite.setRelativeTransform(Transform.I.translated(startX + i * offset, startY));
            digitSprite.draw(canvas);
        }
    }

    public void increase(int amount) {
        totalWood += amount;
        totalWood = Math.min(totalWood, 999);
    }

    public void decrease(int amount) {
        totalWood = Math.max(0, totalWood - amount);
    }

    public int getTotalWood() {
        return totalWood;
    }

    public void setTotalWood(int totalWood) {
        this.totalWood = totalWood;
    }
}
