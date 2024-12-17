package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.play.engine.actor.Graphics;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

public class CoinsDisplay implements Graphics {
    private static int totalCoins;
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

    public CoinsDisplay(int totalCoins) {
        this.totalCoins = totalCoins;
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

        // Limiter totalCoins à 999
        int displayCoins = Math.min(totalCoins, 999);
        String numStr = String.format("%03d", displayCoins);

        // Position du background : on le place en haut de l'écran,
        // légèrement en dessous du bord supérieur.
        // anchor est en bas à gauche, donc pour aller en haut à gauche :
        // Y = anchor.y + height - un petit offset (ex: 2.0f)
        // X = anchor.x + un petit offset (ex: 0.0f) pour qu'il soit à gauche
        Vector bgPos = anchor.add(new Vector(1.8f, height - 2.0f));
        background.setRelativeTransform(Transform.I.translated(bgPos.x, bgPos.y));
        background.draw(canvas);

        // Positions des chiffres à l'intérieur du background
        // On les place un peu à droite et plus bas dans le background.
        // Le fond fait 5.0 x 2.5, on peut placer les chiffres vers (bgPos.x + 0.7f, bgPos.y - 0.7f)
        // offset entre chiffres = 1.0f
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

    public void increase(int amount) {
        totalCoins += amount;
        totalCoins = Math.min(totalCoins, 999);
    }

    public void decrease(int amount) {
        totalCoins = Math.max(0, totalCoins - amount);
    }

    public int getTotalCoins() {
        return totalCoins;
    }

    public void setTotalCoins(int totalCoins) {
        this.totalCoins = totalCoins;
    }
}
