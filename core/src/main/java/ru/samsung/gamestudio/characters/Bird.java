package ru.samsung.gamestudio.characters;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import ru.samsung.gamestudio.BasicGameClass;

public class Bird {
    Texture[] img;

    public final int width = 150;
    public final int height = 110;

    public final int hitboxWidth = 100;
    public final int hitboxHeight = 70;
    public final int hitboxOffsetX = (width - hitboxWidth) / 2;
    public final int hitboxOffsetY = (height - hitboxHeight) / 2;

    float y;

    float velocityY = 1;             // вертикальная скорость
    final float gravity = -1.1f;     // гравитация
    final float jumpImpulse = 18f;   // ускорение прыжка
    final float maxFallSpeed = -15f; // максимальная скорость падения

    int index = 0;
    int frameCounter = 0;
    Texture debugTexture;

    public Bird(int y, int speed, float maxJumpHeight) {
        this.y = y;

        img = new Texture[]{
            new Texture("bird/bird0.png"),
            new Texture("bird/bird1.png"),
            new Texture("bird/bird2.png"),
            new Texture("bird/bird1.png")
        };

        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(Color.WHITE);
        pixmap.fill();
        debugTexture = new Texture(pixmap);
        pixmap.dispose();
    }

    public void jump() {
        velocityY = jumpImpulse;
    }

    public void fly() {
        velocityY += gravity;
        if (velocityY < maxFallSpeed) {
            velocityY = maxFallSpeed;
        }
        y += velocityY;
    }

    public float getHitboxX() { return hitboxOffsetX; }
    public float getHitboxY() { return y + hitboxOffsetY; }
    public float getHitboxWidth() { return hitboxWidth; }
    public float getHitboxHeight() { return hitboxHeight; }

    public float getY() { return y; }
    public void setY(float y) { this.y = y; }

    public void draw(Batch batch) {
        batch.draw(getImage(), 0, y, width, height);

        // комментить далее для откл хитбокса птицы
        batch.setColor(0, 1, 0, 0.4f);
        batch.draw(debugTexture, getHitboxX(), getHitboxY(), hitboxWidth, hitboxHeight);
        batch.setColor(Color.WHITE);
    }

    public Texture getImage() {
        int frameMultiplier = 10;
        index = frameCounter / frameMultiplier;
        if (frameCounter++ == img.length * frameMultiplier - 1) frameCounter = 0;
        return img[index];
    }

    public boolean isInField() {
        if (y + height < 0) return false;
        if (y > BasicGameClass.SCR_HEIGHT) return false;
        return true;
    }

    public void dispose() {
        for (Texture texture : img) texture.dispose();
        debugTexture.dispose();
    }
}
