package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.BasicGameClass;
import ru.samsung.gamestudio.components.Background;
import ru.samsung.gamestudio.components.TextButton;

public class ScreenRestart implements Screen {
    BasicGameClass basicGameClass;
    Background background;
    TextButton button;

    public ScreenRestart(BasicGameClass basicGameClass){
        this.basicGameClass = basicGameClass;
        background = new Background("background/restart_bg.png");
        button = new TextButton(965, 500, "Restart");
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {

        if (Gdx.input.justTouched()) {
            Vector3 touch = basicGameClass.camera.unproject(new Vector3(
                    Gdx.input.getX(), Gdx.input.getY(), 0));
            if (button.isPressed((int) touch.x, (int) touch.y)) {
                basicGameClass.setScreen(basicGameClass.screenGame);
            }
        }
        ScreenUtils.clear(0, 0, 1, 1);
        basicGameClass.camera.update();
        basicGameClass.batch.begin();
        basicGameClass.batch.setProjectionMatrix(basicGameClass.camera.combined);
        background.draw(basicGameClass.batch);
        button.draw(basicGameClass.batch);
        basicGameClass.batch.end();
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
