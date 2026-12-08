package ru.samsung.gamestudio;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import ru.samsung.gamestudio.screens.MainMenu;
import ru.samsung.gamestudio.screens.ScreenGame;
import ru.samsung.gamestudio.screens.ScreenRestart;


public class BasicGameClass extends Game {
    public MainMenu mainMenu;
	public static final int SCR_WIDTH = 2400;
	public static final int SCR_HEIGHT = 1080;
	public OrthographicCamera camera;
	public SpriteBatch batch;
	public ScreenGame screenGame;
	public ScreenRestart screenRestart;


    @Override
    public void create () {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, BasicGameClass.SCR_WIDTH, BasicGameClass.SCR_HEIGHT);
        batch = new SpriteBatch();

        // Сначала создаём все экраны
        screenRestart = new ScreenRestart(this);
        screenGame    = new ScreenGame(this);
        mainMenu      = new MainMenu(this);   // ← передаём this

        // Первым показываем меню
        setScreen(mainMenu);

	}

	@Override
	public void dispose () {
		batch.dispose();
        super.dispose();
	}
}
