
package com.ryoma.frontend.states;

import com.ryoma.frontend.objects.GameObject;
import com.ryoma.frontend.objects.enemies.Boss;
import com.ryoma.frontend.systems.BulletManager;
import com.ryoma.frontend.systems.LevelWaveManager;

import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

public abstract class SpellCardState implements WaveState {
    private static final float INTRO_SECONDS = 2f;
    private static final float TEST_TIMEOUT_SECONDS = 4f;

    private final Random random = new Random();

    private List<Supplier<Attack>> blocks;
    private Attack currentBlock;
    private int blockIndex = -1;
    private float phaseTimer = 0f;
    private boolean transitioned = false;

    protected abstract String getSpellName();
    protected abstract int getStartingLife();
    protected abstract float getTimeoutSeconds();
    protected abstract List<Supplier<Attack>> createAttackBlocks(GameObject player);
    protected abstract WaveState createNextState();

    protected float getGlideDistance() {
        return 90f;
    }

    protected float getGlideSeconds() {
        return 1.5f;
    }

    protected boolean isFinalPhase() {
        return false;
    }

    protected void onSpellStart(Boss boss) {
    }

    protected void onSpellEnd(LevelWaveManager manager, Boss boss) {
    }

    // ====================================================
    // Core Methods
    // ====================================================

    // TODO: Implementasi method yang harusnya diwariskan dari WaveState, yaitu:
    // - onEnter(): mengatur Boss, intro, HP, dan attack blocks.
    // - update(): menjalankan spell dan memindahkan state setelah selesai.

    @Override
    public void onEnter(LevelWaveManager manager) {
        phaseTimer = 0f;
        blockIndex = -1;
        currentBlock = null;
        transitioned = false;

        Boss boss = manager.getBoss();

        if (boss == null || boss.isDestroyed()) {
            boss = manager.spawnBoss(
                200f,
                420f,
                "Hong Meiling",
                getStartingLife()
            );
        }

        boss.setHp(getStartingLife());
        boss.setSurvivesAtZeroHp(!isFinalPhase());
        boss.setDamageable(false);
        boss.setCollidable(true);
        boss.setMovementPattern(
            BossGlide.home(boss, INTRO_SECONDS)
        );

        onSpellStart(boss);

        blocks = createAttackBlocks(manager.getPlayer());

        System.out.println(
            "[Stage 3] Spell Card: " + getSpellName()
        );
    }

    @Override
    public void update(LevelWaveManager manager, float delta) {
        if (transitioned) {
            return;
        }

        phaseTimer += delta;

        Boss boss = manager.getBoss();

        if (boss != null
            && !boss.isDestroyed()
            && phaseTimer >= INTRO_SECONDS) {

            if (currentBlock == null) {
                boss.setDamageable(true);
                boss.setCollidable(true);
            }

            if (currentBlock == null || currentBlock.isFinished()) {
                if (blocks != null && !blocks.isEmpty()) {
                    startNextBlock(boss);
                }
            }

            BulletManager bulletManager = manager.getBulletManager();

            if (currentBlock != null) {
                currentBlock.update(
                    boss,
                    bulletManager,
                    delta
                );
            }
        }

        float timeout = manager.getPlayer() == null
            ? TEST_TIMEOUT_SECONDS
            : getTimeoutSeconds();

        boolean bossDefeated =
            boss != null && boss.getHp() <= 0;

        if (bossDefeated || phaseTimer >= timeout) {
            transitioned = true;

            BulletManager bulletManager = manager.getBulletManager();

            if (bulletManager != null) {
                bulletManager.clearEnemyBullets();
            }

            onSpellEnd(manager, boss);

            manager.setState(createNextState());
        }
    }

    private void startNextBlock(Boss boss) {
        if (blocks == null || blocks.isEmpty()) {
            return;
        }

        boolean firstBlock = blockIndex < 0;

        blockIndex = (blockIndex + 1) % blocks.size();
        currentBlock = blocks.get(blockIndex).get();

        if (!firstBlock) {
            boss.setMovementPattern(
                BossGlide.random(
                    boss,
                    getGlideDistance(),
                    getGlideSeconds(),
                    random
                )
            );
        }

        System.out.println(
            "[" + getClass().getSimpleName()
                + "] Hong Meiling block: "
                + currentBlock.getName()
        );
    }
}
