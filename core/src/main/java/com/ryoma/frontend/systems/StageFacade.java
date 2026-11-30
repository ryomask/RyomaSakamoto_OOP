
package com.ryoma.frontend.systems;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.ryoma.frontend.commands.Command;
import com.ryoma.frontend.commands.InputHandler;
import com.ryoma.frontend.objects.GameObject;
import com.ryoma.frontend.objects.Player;
import com.ryoma.frontend.observers.GameObserver;
import com.ryoma.frontend.states.StageClearState;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StageFacade {
    private static final float PLAYFIELD_WIDTH = 416f;
    private static final float PLAYFIELD_HEIGHT = 464f;

    private final List<GameObject> entities = new ArrayList<>();
    private final BulletManager bulletManager = new BulletManager();
    private final CollisionReferee collisionReferee = new CollisionReferee();
    private final InputHandler inputHandler = new InputHandler();

    private final TextureRegion backgroundRegion;

    private final Player player;
    private LevelWaveManager waveManager;

    public StageFacade(GameObserver hud) {

        // Memuat background Stage 3.
        Texture background =
            AssetManager.getInstance().loadTexture("stage3_background.png");

        if (background != null) {
            // Crop bagian tengah agar sesuai rasio area permainan.
            int sourceWidth = Math.min(
                background.getWidth(),
                Math.round(
                    background.getHeight()
                        * PLAYFIELD_WIDTH
                        / PLAYFIELD_HEIGHT
                )
            );

            int sourceX =
                (background.getWidth() - sourceWidth) / 2;

            backgroundRegion = new TextureRegion(
                background,
                sourceX,
                0,
                sourceWidth,
                background.getHeight()
            );
        } else {
            backgroundRegion = null;
        }

        player = EntityFactory.createPlayer(
            200, 50, "Reimu Hakurei", 100, 0, 3
        );

        player.registerObserver(hud);

        entities.add(player);

        bulletManager.setEntities(entities);
        inputHandler.setEntities(entities);

        waveManager = new LevelWaveManager(
            entities,
            bulletManager,
            player
        );
    }

    public void update(float delta) {
        if (!isStageClear() && !isGameOver()) {

            for (Command command : inputHandler.handleInput(delta)) {
                command.execute(player, bulletManager);
            }

            waveManager.update(delta);

            updateAndClean(
                entities,
                delta,
                PLAYFIELD_WIDTH,
                PLAYFIELD_HEIGHT
            );

            bulletManager.update(
                delta,
                PLAYFIELD_WIDTH,
                PLAYFIELD_HEIGHT
            );

            collisionReferee.resolveCollisions(
                player,
                entities,
                bulletManager
            );
        }
    }

    public boolean isStageClear() {
        return waveManager != null
            && waveManager.getCurrentState() instanceof StageClearState;
    }

    public void restart() {
        entities.clear();

        bulletManager.clearEnemyBullets();
        bulletManager.clearPlayerBullets();

        entities.add(player);

        player.resetGame();

        waveManager = new LevelWaveManager(
            entities,
            bulletManager,
            player
        );
    }

    public void render(SpriteBatch batch) {

        if (backgroundRegion != null) {
            batch.draw(
                backgroundRegion,
                0f,
                0f,
                PLAYFIELD_WIDTH,
                PLAYFIELD_HEIGHT
            );
        }

        for (GameObject entity : entities) {
            if (!entity.isDestroyed()) {
                entity.render(batch);
            }
        }

        bulletManager.render(batch);
    }

    public void renderOverlay(ShapeRenderer shapeRenderer) {
        if (shapeRenderer != null) {
            player.renderFocusIndicator(shapeRenderer);
        }
    }

    public boolean isGameOver() {
        return player.isGameOver();
    }

    public long getScore() {
        return player.getScore();
    }

    public <T extends GameObject> void updateAndClean(
        List<T> list,
        float delta,
        float screenWidth,
        float screenHeight
    ) {
        Iterator<T> iterator = list.iterator();

        while (iterator.hasNext()) {
            T entity = iterator.next();

            entity.update(delta);

            if (entity.isOffScreen(screenWidth, screenHeight)
                || entity.isDestroyed()) {
                iterator.remove();
            }
        }
    }
}
