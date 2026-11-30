package com.ryoma.frontend.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.ryoma.frontend.network.ScoreEntry;
import com.ryoma.frontend.observers.GameObserver;

import java.util.ArrayList;
import java.util.List;

public class GameHUD implements GameObserver {

    private static final float PLAYFIELD_CENTER_X = 224f;
    private static final float SIDEBAR_X = 432f;
    private static final float SIDEBAR_WIDTH = 192f;

    private static final Color PANEL_COLOR =
        new Color(0.19f, 0.055f, 0.12f, 1f);

    private static final Color GOLD =
        new Color(0.95f, 0.78f, 0.35f, 1f);

    private static final Color PINK =
        new Color(0.95f, 0.35f, 0.48f, 1f);

    private static final Color GREEN =
        new Color(0.35f, 0.85f, 0.48f, 1f);

    private long score;
    private int hp;
    private int spellCards;
    private int power;
    private int grazeCount;
    private int lives = 3;
    private int points;

    private boolean stageClear = false;
    private String scoreboardStatus = null;

    private final List<String> leaderboardLines = new ArrayList<>();

    private BitmapFont font;
    private ShapeRenderer shapeRenderer;
    private GlyphLayout glyphLayout;

    public GameHUD() {
    }

    @Override
    public void onScoreChanged(long newScore) {
        score = newScore;
    }

    @Override
    public void onHpChanged(int currentHp) {
        hp = currentHp;
    }

    @Override
    public void onLivesChanged(int currentLives) {
        lives = currentLives;
    }

    @Override
    public void onSpellCardsChanged(int currentSpellCards) {
        spellCards = currentSpellCards;
    }

    @Override
    public void onPowerChanged(int currentPower) {
        power = currentPower;
    }

    @Override
    public void onGrazeChanged(int currentGraze) {
        grazeCount = currentGraze;
    }

    @Override
    public void onPointsChanged(int currentPoints) {
        points = currentPoints;
    }

    // Background panel dan dekorasi HUD.
    // Method ini dipanggil sebelum SpriteBatch dimulai.
    public void renderBackground() {
        if (Gdx.graphics == null || Gdx.gl == null) {
            return;
        }

        if (shapeRenderer == null) {
            shapeRenderer = new ShapeRenderer();
        }

        // Panel utama.
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(PANEL_COLOR);
        shapeRenderer.rect(
            SIDEBAR_X,
            16,
            SIDEBAR_WIDTH,
            448
        );

        // Aksen merah di sisi panel.
        shapeRenderer.setColor(
            new Color(0.42f, 0.09f, 0.17f, 1f)
        );
        shapeRenderer.rect(432, 16, 4, 448);

        // Power bar background.
        shapeRenderer.setColor(Color.BLACK);
        shapeRenderer.rect(475, 273, 125, 12);

        // Power bar foreground.
        float powerRatio = Math.min(
            1f,
            Math.max(0f, power / 128f)
        );

        shapeRenderer.setColor(GOLD);
        shapeRenderer.rect(
            477,
            275,
            121 * powerRatio,
            8
        );

        // Ikon nyawa berbentuk hati.
        int visibleLives = Math.min(lives, 8);

        for (int i = 0; i < visibleLives; i++) {
            drawHeart(485 + i * 15, 350);
        }

        // Ikon spell card berbentuk bintang.
        int visibleBombs = Math.min(spellCards, 8);

        for (int i = 0; i < visibleBombs; i++) {
            drawStar(485 + i * 15, 322);
        }

        // Emblem dekoratif di bagian bawah.
        shapeRenderer.setColor(
            new Color(0.65f, 0.25f, 0.29f, 0.8f)
        );
        shapeRenderer.circle(528, 105, 57);

        shapeRenderer.setColor(
            new Color(0.85f, 0.56f, 0.42f, 0.9f)
        );
        shapeRenderer.circle(528, 105, 48);

        shapeRenderer.setColor(PANEL_COLOR);
        shapeRenderer.circle(528, 105, 43);

        shapeRenderer.end();

        // Garis pembatas dan dekorasi.
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);

        shapeRenderer.setColor(GOLD);
        shapeRenderer.rect(432, 16, SIDEBAR_WIDTH, 448);
        shapeRenderer.rect(32, 16, 384, 448);

        shapeRenderer.setColor(
            new Color(0.65f, 0.3f, 0.35f, 1f)
        );

        float[] separators = {
            405, 375, 345, 315, 285, 255
        };

        for (float y : separators) {
            shapeRenderer.line(448, y, 608, y);
        }

        shapeRenderer.circle(528, 105, 57);
        shapeRenderer.circle(528, 105, 48);

        shapeRenderer.end();
    }

    private void drawHeart(float x, float y) {
        shapeRenderer.setColor(PINK);

        shapeRenderer.circle(x - 3, y + 2, 4);
        shapeRenderer.circle(x + 3, y + 2, 4);

        shapeRenderer.triangle(
            x - 7, y + 2,
            x + 7, y + 2,
            x, y - 8
        );
    }

    private void drawStar(float x, float y) {
        shapeRenderer.setColor(GREEN);

        for (int i = 0; i < 5; i++) {
            double angle = Math.PI * 2 * i / 5;

            float endX = x + (float) Math.cos(angle) * 6;
            float endY = y + (float) Math.sin(angle) * 6;

            shapeRenderer.line(x, y, endX, endY);
        }

        shapeRenderer.circle(x, y, 2);
    }

    public void render(SpriteBatch batch) {
        if (batch == null) {
            return;
        }

        if (font == null) {
            font = new BitmapFont();
            font.setColor(Color.WHITE);
            font.getData().setScale(0.85f);
        }

        if (glyphLayout == null) {
            glyphLayout = new GlyphLayout();
        }

        // Difficulty.
        font.setColor(GOLD);
        font.draw(batch, "NORMAL", 492, 443);

        // Score.
        font.setColor(Color.LIGHT_GRAY);
        font.draw(batch, "Hi Score", 448, 410);
        font.draw(
            batch,
            String.format("%09d", Math.max(score, 999990L)),
            505,
            410
        );

        font.draw(batch, "Score", 448, 382);
        font.draw(
            batch,
            String.format("%09d", score),
            505,
            382
        );

        // Player lives.
        font.setColor(PINK);
        font.draw(batch, "Player", 448, 353);

        if (lives <= 0) {
            font.setColor(Color.RED);
            font.draw(batch, "LOST", 505, 353);
        }

        // Bombs.
        font.setColor(GREEN);
        font.draw(batch, "Bomb", 448, 325);

        // Power.
        font.setColor(GOLD);
        font.draw(batch, "Power", 448, 295);
        font.setColor(Color.WHITE);
        font.draw(
            batch,
            power + " / 128",
            505,
            295
        );

        // Graze.
        font.setColor(GREEN);
        font.draw(batch, "Graze", 448, 263);
        font.setColor(Color.WHITE);
        font.draw(
            batch,
            String.valueOf(grazeCount),
            505,
            263
        );

        // Points.
        font.setColor(
            new Color(0.7f, 0.55f, 1f, 1f)
        );
        font.draw(batch, "Points", 448, 235);
        font.setColor(Color.WHITE);
        font.draw(
            batch,
            String.valueOf(points),
            505,
            235
        );

        // Logo dekoratif.
        font.setColor(Color.WHITE);
        font.getData().setScale(1.2f);

        glyphLayout.setText(font, "TOUHOU");
        font.draw(
            batch,
            glyphLayout,
            528 - glyphLayout.width / 2,
            125
        );

        font.setColor(PINK);
        glyphLayout.setText(font, "SCARLET");
        font.draw(
            batch,
            glyphLayout,
            528 - glyphLayout.width / 2,
            92
        );

        font.setColor(Color.WHITE);
        font.getData().setScale(0.85f);

        glyphLayout.setText(font, "DEVIL");
        font.draw(
            batch,
            glyphLayout,
            528 - glyphLayout.width / 2,
            65
        );

        if (stageClear || lives <= 0) {
            renderRunEndLeaderboard(batch);
        }
    }

    private void renderRunEndLeaderboard(SpriteBatch batch) {
        font.setColor(stageClear ? GOLD : Color.SALMON);

        drawCenteredOnPlayfield(
            batch,
            stageClear ? "=== STAGE CLEAR! ===" : "=== GAME OVER ===",
            360f
        );

        font.setColor(Color.WHITE);

        drawCenteredOnPlayfield(
            batch,
            "--- LEADERBOARD ---",
            320f
        );

        if (scoreboardStatus != null) {
            drawCenteredOnPlayfield(
                batch,
                scoreboardStatus,
                295f
            );
        }

        for (int i = 0; i < leaderboardLines.size(); i++) {
            drawCenteredOnPlayfield(
                batch,
                leaderboardLines.get(i),
                265f - i * 24f
            );
        }

        drawCenteredOnPlayfield(
            batch,
            "Press R to Restart",
            120f
        );
    }

    private void drawCenteredOnPlayfield(
        SpriteBatch batch,
        String text,
        float y
    ) {
        if (text == null) {
            return;
        }

        glyphLayout.setText(font, text);

        font.draw(
            batch,
            glyphLayout,
            PLAYFIELD_CENTER_X - glyphLayout.width / 2f,
            y
        );
    }

    public void setStageClear(boolean stageClear) {
        this.stageClear = stageClear;
    }

    public void setScoreboardStatus(String status) {
        this.scoreboardStatus = status;
    }

    public void showLeaderboard(List<ScoreEntry> entries) {
        leaderboardLines.clear();

        for (int i = 0; i < entries.size(); i++) {
            ScoreEntry entry = entries.get(i);

            leaderboardLines.add(
                (i + 1) + ". " + entry.getPlayerName()
                    + "  "
                    + String.format("%09d", entry.getPoint())
            );
        }
    }

    public void clearScoreboard() {
        stageClear = false;
        scoreboardStatus = null;
        leaderboardLines.clear();
    }

    public void dispose() {
        if (font != null) {
            font.dispose();
        }

        if (shapeRenderer != null) {
            shapeRenderer.dispose();
        }
    }

    public ShapeRenderer getShapeRenderer() {
        return shapeRenderer;
    }

    public long getScore() {
        return score;
    }

    public int getHp() {
        return hp;
    }

    public int getLives() {
        return lives;
    }

    public int getSpellCards() {
        return spellCards;
    }

    public int getPower() {
        return power;
    }

    public int getGrazeCount() {
        return grazeCount;
    }

    public int getPoints() {
        return points;
    }
}
