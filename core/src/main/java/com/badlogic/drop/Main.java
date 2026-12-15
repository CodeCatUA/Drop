package com.badlogic.drop;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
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
    Vector2 touchPos;
    Array<Sprite> dropSprites;      //Оголосили масиву спрайтів каплі;
    float dropTimer;                 //Оголошуємо змінну яка буде відповідати за затримку між падінням крапельок;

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
        viewport = new FitViewport(8,5);    //створюємо вьюпорт та задаємо його в умовних одиницях;
        bucketSprite = new Sprite(bucketTexture);
        bucketSprite.setSize(1,1); //задаємо розмір відра в умовних одиницях відносно вьюпорти;
        touchPos = new Vector2();
        dropSprites = new Array<>();        //Створили масив для спрайтів крапельок;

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

    /*
    Метод для відмалювання кадрів
    */
    private void draw() {
        ScreenUtils.clear(Color.BLACK);     //На почту кожного кадру очищаємо екран, щоб кадр малювався на чистому полотні і не було артефакті
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);
        spriteBatch.begin();
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();
        spriteBatch.draw(backgroundTexture, 0, 0, worldWidth, worldHeight); // draw the background
        bucketSprite.draw(spriteBatch);
        for (Sprite dropSprite : dropSprites){
            dropSprite.draw(spriteBatch);
        }
        spriteBatch.end();
    }

    private void createDroplet(){
        float dropWidth = 1;    //створюємо змінні для того щоб потім ними передати розмір капельки;
        float dropHeight = 1f;
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();
        Sprite dropSprite = new Sprite(dropTexture);
        dropSprite.setSize(dropWidth,dropHeight);
        dropSprite.setX(MathUtils.random(0, worldWidth-dropWidth));
        dropSprite.setY(worldHeight);
        dropSprites.add(dropSprite);
    }

    private void logic() {
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();
        float bucketWidth = bucketSprite.getWidth();
        float bucketHeight = bucketSprite.getHeight();
        bucketSprite.setX(MathUtils.clamp(bucketSprite.getX(),0,worldWidth-bucketWidth));
        float delta = Gdx.graphics.getDeltaTime();
        for (Sprite dropSprite : dropSprites){
            dropSprite.translateY(-2f * delta);
        }

        dropTimer += delta;     //До таймера затримки між каплями додаємо час який пройшов за один кадр;

        if (dropTimer > 1f) {   //коли таймер нарахував 1 секунд обнуляємо(перезапускаємо) таймер і створюємо ще одну капельку;
            dropTimer = 0;
            createDroplet();
        }
    }

    /*
    Метод для обробки вхідних сигналів (клавіатура, мишка, дотик)
     */
    private void input() {
        float speed = 4f;                                //швидкість відра
        float delta = Gdx.graphics.getDeltaTime();          //час між кадрами
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)){      //рухаємо вправо
            bucketSprite.translateX(speed * delta);
        } else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)){   //рухаємо вліво
            bucketSprite.translateX(-speed*delta);
        }

        if (Gdx.input.isTouched()){
            touchPos.set(Gdx.input.getX(), Gdx.input.getY());       //зчитуємо в яких координатах був дотик
            viewport.unproject(touchPos);                   //конвертуємо координати в координати вюпорта;
            bucketSprite.setCenterX(touchPos.x);            //встановлюємо спрайт в координати дотику
        }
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
