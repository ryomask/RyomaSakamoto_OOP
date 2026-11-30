
package com.ryoma.frontend.states;

import com.ryoma.frontend.objects.enemies.Boss;
import com.ryoma.frontend.systems.LevelWaveManager;

public class StageClearState implements WaveState {

    @Override
    public void onEnter(LevelWaveManager manager) {
        System.out.println("=== STAGE 3 CLEAR! SCARLET BORDER ===");

        Boss boss = manager.getBoss();

        if (boss != null && !boss.isDestroyed()) {
            boss.destroy();
        }

        if (manager.getBulletManager() != null) {
            manager.getBulletManager().clearEnemyBullets();
        }
    }

    @Override
    public void update(LevelWaveManager manager, float delta) {
        // Stage selesai. Tekan R untuk memulai ulang.
    }
}
