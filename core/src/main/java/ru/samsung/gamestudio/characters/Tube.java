package ru.samsung.gamestudio.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import java.util.Random;

import ru.samsung.gamestudio.BasicGameClass;

public class Tube {
    Texture upperTube;
    Texture downTube;
    boolean isPointReceived;


    final int width = 200;
    final int height = 700;
    int speed = 10;
    int x, gapY, distanceBetweenTubes;
    int gapHeight = 400;
    int padding = 100;
    int tubeCount, tubeIndex;

    Random random;

    public Tube(int tubeCount, int tubeIndex) {
        random = new Random();
        this.tubeCount = tubeCount;
        this.tubeIndex = tubeIndex;

        gapY = gapHeight / 2 + padding + random.nextInt(BasicGameClass.SCR_HEIGHT -
                2 * (padding + gapHeight / 2));
        distanceBetweenTubes = (BasicGameClass.SCR_WIDTH + width) / (tubeCount - 1);
        x = distanceBetweenTubes * tubeIndex + BasicGameClass.SCR_WIDTH;

        upperTube = new Texture("tube/tube_flipped.png");
        downTube = new Texture("tube/tube.png");
    }

    public boolean isHit(Bird bird) {
        // Получаем координаты и размеры хитбокса птицы
        float bx = bird.getHitboxX();
        float by = bird.getHitboxY();
        float bw = bird.getHitboxWidth();
        float bh = bird.getHitboxHeight();

        // Проверяем пересечение по оси X (находится ли птица в границах трубы)
        if (bx + bw > x && bx < x + width) {
            // Если по X пересекается, проверяем зазор по Y (верхний и нижний края трубы)
            if (by + bh > gapY + gapHeight / 2 || by < gapY - gapHeight / 2) {
                return true; // Столкновение!
            }
        }
        return false;
    }

    public void move() {
        x -= speed;
        if (x < -width) {
            isPointReceived = false;
            x = BasicGameClass.SCR_WIDTH + distanceBetweenTubes;
            gapY = gapHeight / 2 + padding + random.nextInt(BasicGameClass.SCR_HEIGHT -
                    2 * (padding + gapHeight / 2));
        }
    }

    public void draw(Batch batch) {
        batch.draw(upperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(downTube, x, gapY - gapHeight / 2 - height, width, height);
    }

    public boolean needAddPoint(Bird bird) {
        return 1 > x + width && !isPointReceived;
    }

    public void setPointReceived() {
        isPointReceived = true;
    }

    void dispose() {
        upperTube.dispose();
        downTube.dispose();
    }

}
