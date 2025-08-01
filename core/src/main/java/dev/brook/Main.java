package dev.brook;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    ShapeRenderer shapeRenderer;
    Box box;
    BitmapFont font;
    SpriteBatch batch;

    @Override
    public void create() {
        shapeRenderer = new ShapeRenderer();
        box = new Box(50, 0, 50, 100);
        font = new BitmapFont(); // use libGDX's default Arial font
        batch = new SpriteBatch();

    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        //box.update();
        box.jump();

        batch.begin();
        font.draw(batch, "Simulador de pulo em diferentes acelerações de gravidade", 200,420);
        font.draw(batch, "Altura: " + String.format("%.2f", box.convertPixelToMeter()) + "m", 200, 280);
        font.draw(batch, "Gravidade: " + String.format("%.2f", box.gravity) + "m/s", 200, 260);
        font.draw(batch, "Controles", 200, 220);
        font.draw(batch, "Espaço: realiza o salto", 200, 200);
        font.draw(batch, "Setinha para direita -> : incrementa a gravidade", 200, 180);
        font.draw(batch, "Setinha para esquerda <- : decrementa a gravidade", 200, 160);
        font.draw(batch, "Controles", 200, 220);

        font.draw(batch, "", 200,200);
        batch.end();

        // Render the body
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        box.draw(shapeRenderer);

        shapeRenderer.end();
    }

    @Override
    public void dispose() {
        shapeRenderer.dispose();
    }
}
