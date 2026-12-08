package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import ru.samsung.gamestudio.BasicGameClass;
import ru.samsung.gamestudio.components.Background;
import ru.samsung.gamestudio.components.TextButton;

public class MainMenu extends ScreenAdapter {
    BasicGameClass basicGameClass;
    Background background;
    TextButton button;

    public MainMenu(BasicGameClass basicGameClass) {
        this.basicGameClass = basicGameClass;
        background = new Background("background/restart_bg.png");
        button = new TextButton(965, 500, "Play");
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 1, 1);

        if (Gdx.input.justTouched()) {
            Vector3 touch = basicGameClass.camera.unproject(new Vector3(
                Gdx.input.getX(), Gdx.input.getY(), 0));
            if (button.isPressed((int) touch.x, (int) touch.y)) {
                basicGameClass.setScreen(basicGameClass.screenGame);
            }
        }

        basicGameClass.camera.update();
        basicGameClass.batch.setProjectionMatrix(basicGameClass.camera.combined);
        basicGameClass.batch.begin();
        background.draw(basicGameClass.batch);
        button.draw(basicGameClass.batch);
        basicGameClass.batch.end();
    }
}
