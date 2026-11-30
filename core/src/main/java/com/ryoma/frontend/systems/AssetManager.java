
package com.ryoma.frontend.systems;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import java.util.HashMap;
import java.util.Map;

public class AssetManager {
    private static AssetManager instance;

    private final Map<String, TextureRegion> textureRegionMap;
    private final Map<String, Animation<TextureRegion>> animationMap;
    private final Map<String, Texture> textureMap;

    private AssetManager() {
        textureRegionMap = new HashMap<>();
        animationMap = new HashMap<>();
        textureMap = new HashMap<>();
    }

    public static AssetManager getInstance() {
        if (instance == null) {
            instance = new AssetManager();
        }
        return instance;
    }

    public Texture loadTexture(String filename) {
        if (textureMap.containsKey(filename)) {
            return textureMap.get(filename);
        }

        if (Gdx.files != null && Gdx.files.internal(filename).exists()) {
            Texture tex = new Texture(Gdx.files.internal(filename));
            tex.setFilter(
                Texture.TextureFilter.Linear,
                Texture.TextureFilter.Linear
            );
            textureMap.put(filename, tex);
            return tex;
        }

        return null;
    }

    public void registerRegion(String key, TextureRegion region) {
        textureRegionMap.put(key, region);
    }

    public void registerRegionFromSheet(
        String key,
        String filename,
        int tileWidth,
        int tileHeight,
        int row,
        int col
    ) {
        Texture tex = loadTexture(filename);

        if (tex != null) {
            TextureRegion[][] grid =
                TextureRegion.split(tex, tileWidth, tileHeight);

            if (row >= 0 && row < grid.length
                && col >= 0 && col < grid[row].length) {
                textureRegionMap.put(key, grid[row][col]);
            }
        }
    }

    public void registerRegionFromRect(
        String key,
        String filename,
        int x,
        int y,
        int width,
        int height
    ) {
        Texture tex = loadTexture(filename);

        if (tex == null) {
            Gdx.app.error(
                "AssetManager",
                "Texture not found: " + filename
            );
            return;
        }

        if (x < 0 || y < 0 || width <= 0 || height <= 0
            || x + width > tex.getWidth()
            || y + height > tex.getHeight()) {
            Gdx.app.error(
                "AssetManager",
                "Invalid sprite rectangle: " + filename
            );
            return;
        }

        int textureY = tex.getHeight() - y - height;

        textureRegionMap.put(
            key,
            new TextureRegion(tex, x, textureY, width, height)
        );
    }

    public void registerAnimationFromSheet(
        String key,
        String filename,
        int tileWidth,
        int tileHeight,
        int row,
        int numFrames,
        float frameDuration
    ) {
        registerAnimationFromSheet(
            key,
            filename,
            tileWidth,
            tileHeight,
            row,
            0,
            numFrames,
            frameDuration,
            Animation.PlayMode.LOOP
        );
    }

    public void registerAnimationFromSheet(
        String key,
        String filename,
        int tileWidth,
        int tileHeight,
        int row,
        int startCol,
        int numFrames,
        float frameDuration,
        Animation.PlayMode playMode
    ) {
        Texture tex = loadTexture(filename);

        if (tex != null) {
            TextureRegion[][] grid =
                TextureRegion.split(tex, tileWidth, tileHeight);

            TextureRegion[] frames = new TextureRegion[numFrames];

            for (int i = 0; i < numFrames; i++) {
                frames[i] = grid[row][startCol + i];
            }

            Animation<TextureRegion> anim =
                new Animation<>(frameDuration, frames);

            anim.setPlayMode(playMode);

            animationMap.put(key, anim);
            textureRegionMap.put(key, frames[0]);
        }
    }

    public TextureRegion getTextureRegion(String key) {
        return textureRegionMap.get(key);
    }

    public Animation<TextureRegion> getAnimation(String key) {
        return animationMap.get(key);
    }

    public void init() {

        registerAnimationFromSheet(
            "player_idle", "player.png",
            32, 48, 0, 0, 8, 0.125f,
            Animation.PlayMode.LOOP
        );

        registerAnimationFromSheet(
            "player_left", "player.png",
            32, 48, 1, 0, 4, 0.12f,
            Animation.PlayMode.LOOP
        );

        registerAnimationFromSheet(
            "player_right", "player.png",
            32, 48, 2, 0, 4, 0.12f,
            Animation.PlayMode.LOOP
        );

        registerAnimationFromSheet(
            "boss_idle", "rumia.png",
            64, 64, 0, 0, 4, 0.2f,
            Animation.PlayMode.LOOP
        );

        registerAnimationFromSheet(
            "boss_left", "rumia.png",
            64, 64, 1, 0, 4, 0.15f,
            Animation.PlayMode.REVERSED
        );

        registerAnimationFromSheet(
            "boss_right", "rumia.png",
            64, 64, 2, 0, 4, 0.15f,
            Animation.PlayMode.NORMAL
        );

        registerAnimationFromSheet(
            "fairy_idle_red", "fairy.png",
            32, 32, 1, 0, 8, 0.125f,
            Animation.PlayMode.LOOP
        );

        registerAnimationFromSheet(
            "fairy_idle_blue", "fairy.png",
            32, 32, 0, 0, 8, 0.125f,
            Animation.PlayMode.LOOP
        );

        registerRegionFromRect(
            "boss_meiling",
            "meiling.png",
            39, 19, 256, 431
        );

        loadTexture("stage3_background.png");


        registerRegionFromSheet(
            "bullet_amulet",
            "amulet_reimu.png",
            16, 16, 0, 0
        );

        registerRegionFromSheet(
            "bullet_amulet_homing",
            "amulet_reimu.png",
            16, 16, 1, 0
        );


        registerRegionFromSheet(
            "bullet_danmaku",
            "bullets_small.png",
            16, 16, 2, 3
        );

        registerRegionFromSheet(
            "bullet_danmaku_blue",
            "bullets_small.png",
            16, 16, 2, 3
        );

        registerRegionFromSheet(
            "bullet_danmaku_red",
            "bullets_small.png",
            16, 16, 2, 6
        );

        registerRegionFromSheet(
            "bullet_danmaku_purple",
            "bullets_small.png",
            16, 16, 2, 4
        );

        registerRegionFromSheet(
            "bullet_danmaku_orange",
            "bullets_small.png",
            16, 16, 2, 15
        );

        registerRegionFromSheet(
            "bullet_danmaku_green",
            "bullets_small.png",
            16, 16, 2, 10
        );

        registerRegionFromSheet(
            "item_power", "items.png",
            16, 16, 0, 0
        );

        registerRegionFromSheet(
            "item_point", "items.png",
            16, 16, 0, 1
        );

        registerRegionFromSheet(
            "item_bomb", "items.png",
            16, 16, 0, 3
        );

        registerRegionFromSheet(
            "item_life", "items.png",
            16, 16, 0, 5
        );
    }

    public void dispose() {
        for (Texture tex : textureMap.values()) {
            tex.dispose();
        }

        textureMap.clear();
        textureRegionMap.clear();
        animationMap.clear();
    }
}
