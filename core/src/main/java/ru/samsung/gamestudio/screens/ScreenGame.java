package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;
import ru.samsung.gamestudio.BasicGameClass;
import ru.samsung.gamestudio.characters.Bird;
import ru.samsung.gamestudio.characters.Tube;
import ru.samsung.gamestudio.components.Background;
import ru.samsung.gamestudio.components.PointCounter;


public class ScreenGame implements Screen {
    BasicGameClass basicGameClass;
    Bird bird;
    Tube[] tubes;
    int tubeCount = 3;
    boolean isGameOver;
    int gamePoints;
    PointCounter pointCounter;
    Background background;

    public ScreenGame(BasicGameClass basicGameClass) {
        this.basicGameClass = basicGameClass;
        initTubes();
        bird = new Bird(0, 5, 200);
        pointCounter = new PointCounter(BasicGameClass.SCR_WIDTH - 400,
                BasicGameClass.SCR_HEIGHT - 60);
        background = new Background("background/game_bg.png");
    }

    @Override
    public void show() {
        isGameOver = false;
        gamePoints = 0;
        bird.setY(basicGameClass.SCR_HEIGHT / 2);
        initTubes();
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 1, 1);
        for (Tube tube : tubes) {
            tube.move();
            if (tube.isHit(bird)){
                System.out.println("Game Over!");
                isGameOver = true;
                basicGameClass.setScreen(basicGameClass.screenRestart);
            }
            if (tube.needAddPoint(bird)) {
                gamePoints++;
                System.out.println(gamePoints);
                tube.setPointReceived();
            }
        }
        if (Gdx.input.justTouched()) {
            bird.jump();
        }
        bird.fly();
        if (!bird.isInField()) {
            System.out.println("Game Over!");
            isGameOver = true;
            basicGameClass.setScreen(basicGameClass.screenRestart);
        }
        background.move();
        basicGameClass.camera.update();
        basicGameClass.batch.begin();
        background.draw(basicGameClass.batch);
        basicGameClass.batch.setProjectionMatrix(basicGameClass.camera.combined);

        // СТАЛО:
        bird.draw(basicGameClass.batch);

        for (Tube tube : tubes) tube.draw(basicGameClass.batch);
        pointCounter.draw(basicGameClass.batch, gamePoints);
        basicGameClass.batch.end();
    }

    void initTubes() {
        tubes = new Tube[tubeCount];
        for (int i = 0; i < tubeCount; i++) {
            tubes[i] = new Tube(tubeCount, i);
        }
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
    }
}
