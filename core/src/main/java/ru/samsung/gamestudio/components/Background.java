package ru.samsung.gamestudio.components;

import  com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import ru.samsung.gamestudio.BasicGameClass;


public class Background {
    Texture texture;

    int x1;
    int x2;
    final int speed = 2;

    public Background(String pathToTexture) {
        x1 = 0;
        x2 = BasicGameClass.SCR_WIDTH;
        texture = new Texture(pathToTexture);
    }

    public void move() {
        x1 -= speed;
        x2 -= speed;
        if (x1 <= -BasicGameClass.SCR_WIDTH) {
            x1 = BasicGameClass.SCR_WIDTH;
        }
        if (x2 <= -BasicGameClass.SCR_WIDTH) {
            x2 = BasicGameClass.SCR_WIDTH;
        }
    }

    public void draw(Batch batch) {
        batch.draw(texture, x1, 0, BasicGameClass.SCR_WIDTH, BasicGameClass.SCR_HEIGHT);
        batch.draw(texture, x2, 0, BasicGameClass.SCR_WIDTH, BasicGameClass.SCR_HEIGHT);
    }
}
