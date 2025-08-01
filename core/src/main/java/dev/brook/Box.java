package dev.brook;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Box {
    int x, width, height;
    boolean jumped = false;
    float y;

    float gravity = -9.8f; // Gravity strength
    float jumpVelocity = 600f; // Initial jump velocity
    boolean isJumping = false; // To track if the box is currently jumping
    boolean onGround = true;   // To track if the box is on the ground
    float velocityY = 0f; // Vertical velocity
    float groundHeight = 0f; // Ground height (floor level)

    public Box(int x, float y, int width, int height){
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void jump() {
        float deltaTime = Gdx.graphics.getDeltaTime();

        // Handle jumping input
        if (Gdx.input.isKeyPressed(Input.Keys.SPACE) && onGround) {
            velocityY = jumpVelocity;
            isJumping = true;
            onGround = false;
        }

        // Gravidade input
        if (Gdx.input.isKeyJustPressed(Input.Keys.LEFT)) {
            gravity -= 1.0f;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)) {
            gravity += 1.0f;
        }

        velocityY += gravity * deltaTime * 500;
        y += (velocityY * deltaTime);

        if (y <= groundHeight) {
            y = groundHeight;
            velocityY = 0;
            isJumping = false;
            onGround = true;
        }
    }

    public void draw(ShapeRenderer s) {
        s.rect(x, y, width, height);
    }

    public float convertPixelToMeter() {
        return y / 50;
    }
}
