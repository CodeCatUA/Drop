package com.badlogic.drop;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main implements ApplicationListener {
    /*
    Оголошуємо ресурси та змінні
     */
    Texture backgroundTexture;      //Текстура фону
    Texture bucketTexture;          //Текстура відра
    Texture dropTexture;            //Текстура краплі
    Sound dropSound;                //Звук краплі
    Music music;                    //Фонова музика
    SpriteBatch spriteBatch;        //Об'єкт для обробки спрайтів
    FitViewport viewport;           //Область огляду. Та частина екрану яку ви зараз бачите.

    Sprite bucketSprite;            //Оголосили спрайт для відра;

    /*
    Перший метод програми, в ньому ініціалізуємо ресурси;
     */
    @Override
    public void create() {
        backgroundTexture = new Texture("background.png"); //ініцалізуємо текстуру фону
        bucketTexture = new Texture("bucket.png");
        dropTexture = new Texture("drop.png");
        dropSound = Gdx.audio.newSound(Gdx.files.internal("drop.mp3")); //ініціалізуємо звук з внутрішнього сховища
        music = Gdx.audio.newMusic(Gdx.files.internal("music.mp3")); //ініціалізація музика з внутрішнього сховища.
        spriteBatch = new SpriteBatch();
        viewport = new FitViewport(8,5);
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void render() {
        input();
        logic();
        draw();
    }

    private void draw() {
        ScreenUtils.clear(Color.BLACK);     //На почту кожного кадру очищаємо екран, щоб кадр малювався на чистому полотні і не було артефакті
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);
        spriteBatch.begin();
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();
        spriteBatch.draw(backgroundTexture, 0, 0, worldWidth, worldHeight); // draw the background
        spriteBatch.draw(bucketTexture,0,0,1,1);
        spriteBatch.end();
    }

    private void logic() {
    }

    private void input() {
    }

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void dispose() {
        // Destroy application's resources here.
    }
}
