
package com.ryoma.frontend.states;

import com.ryoma.frontend.objects.enemies.Fairy;
import com.ryoma.frontend.objects.items.ItemType;
import com.ryoma.frontend.objects.patterns.entityStrategy.DiveAndBankMovement;
import com.ryoma.frontend.objects.patterns.entityStrategy.SCurveMovement;
import com.ryoma.frontend.objects.patterns.entityStrategy.StopAndGoMovement;
import com.ryoma.frontend.objects.patterns.shootingStrategy.SpreadShot;
import com.ryoma.frontend.systems.LevelWaveManager;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Stage3WaveState implements WaveState {
    private static final float FIELD_WIDTH = 416f;
    private static final float FIELD_HEIGHT = 464f;

    private final Queue<SpawnEvent> timeline = new LinkedList<>();
    private float timer;

    @Override
    public void onEnter(LevelWaveManager manager) {
        timer = 0f;
        timeline.clear();
        buildTimeline();

        System.out.println("=== STAGE 3: SCARLET BORDER ===");
    }

    private void buildTimeline() {
        float[] left = {52f, 68f, 84f, 100f, 116f};

        for (int i = 0; i < left.length; i++) {
            timeline.add(new SpawnEvent(
                1.0f + i * 0.35f,
                left[i],
                FIELD_HEIGHT + 16f,
                "Scarlet Left Fairy",
                12,
                new SCurveMovement(
                    115f,
                    (float) Math.toRadians(270),
                    false
                ),
                null,
                ItemType.POINT
            ));
        }

        float[] right = {364f, 348f, 332f, 316f, 300f};

        for (int i = 0; i < right.length; i++) {
            timeline.add(new SpawnEvent(
                3.0f + i * 0.35f,
                right[i],
                FIELD_HEIGHT + 16f,
                "Scarlet Right Fairy",
                12,
                new SCurveMovement(
                    115f,
                    (float) Math.toRadians(270),
                    true
                ),
                null,
                ItemType.POINT
            ));
        }

        for (int i = 0; i < 7; i++) {
            float t = 6.0f + i * 0.55f;

            timeline.add(new SpawnEvent(
                t,
                28f + i * 15f,
                FIELD_HEIGHT + 16f,
                "Scarlet Diver",
                16,
                new DiveAndBankMovement(
                    125f,
                    (float) Math.toRadians(270),
                    1.2f,
                    -1.05f,
                    1.6f
                ),
                null,
                ItemType.POWER
            ));

            timeline.add(new SpawnEvent(
                t + 0.22f,
                388f - i * 15f,
                FIELD_HEIGHT + 16f,
                "Scarlet Diver",
                16,
                new DiveAndBankMovement(
                    125f,
                    (float) Math.toRadians(270),
                    1.2f,
                    1.05f,
                    1.6f
                ),
                null,
                ItemType.POWER
            ));
        }

        for (int i = 0; i < 6; i++) {
            float x = 40f + i * 66f;

            timeline.add(new SpawnEvent(
                11.0f + i * 0.65f,
                x,
                FIELD_HEIGHT + 16f,
                "Red Border Sniper",
                24,
                new StopAndGoMovement(
                    105f,
                    (float) Math.toRadians(270),
                    0.9f,
                    1.0f,
                    i % 2 == 0,
                    120f
                ),
                new SpreadShot(145f, 3, 30f, 8),
                ItemType.POWER,
                0.8f,
                1.5f,
                2
            ));
        }
    }

    @Override
    public void update(LevelWaveManager manager, float delta) {
        timer += delta;

        while (!timeline.isEmpty()
            && timeline.peek().getTriggerTime() <= timer) {

            timeline.poll().execute(manager);
        }

        updateFairies(manager);

        if (timeline.isEmpty() && manager.areAllFairiesDefeated()) {
            manager.setState(new HongMeilingNonSpell1State());
        }
    }

    private void updateFairies(LevelWaveManager manager) {
        List<Fairy> fairies = manager.getFairies();

        if (fairies == null) {
            return;
        }

        var iterator = fairies.iterator();

        while (iterator.hasNext()) {
            Fairy fairy = iterator.next();

            if (fairy == null
                || fairy.isDestroyed()
                || fairy.isOffScreen(FIELD_WIDTH, FIELD_HEIGHT)) {

                if (fairy != null && !fairy.isDestroyed()) {
                    fairy.destroy();
                }

                iterator.remove();
                continue;
            }

            boolean inside =
                fairy.getX() >= 0f
                    && fairy.getX() <= FIELD_WIDTH
                    && fairy.getY() >= 0f
                    && fairy.getY() <= FIELD_HEIGHT;

            if (inside
                && fairy.getShootingPattern() != null
                && fairy.canShoot(0f)) {

                fairy.shootBullet(manager.getBulletManager());
            }
        }
    }
}
