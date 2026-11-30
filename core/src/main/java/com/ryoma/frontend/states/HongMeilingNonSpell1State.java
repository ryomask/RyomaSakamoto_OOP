
package com.ryoma.frontend.states;

import com.ryoma.frontend.objects.GameObject;
import com.ryoma.frontend.objects.enemies.Boss;
import com.ryoma.frontend.objects.patterns.entityStrategy.EntityMovementPattern;

import java.util.List;
import java.util.function.Supplier;

public class HongMeilingNonSpell1State extends NonSpellState {

    @Override
    protected String getPhaseName() {
        return "Hong Meiling - Non-Spell 1";
    }

    @Override
    protected int getPhaseLife() {
        return 5000;
    }

    @Override
    protected int getLifeThreshold() {
        return 0;
    }

    @Override
    protected List<Supplier<Attack>> createAttacks(GameObject player) {
        return MeilingAttacks.nonSpell(player);
    }

    @Override
    protected float getTimeoutSeconds() {
        return 42f;
    }

    @Override
    protected WaveState createNextState() {
        return new HongMeilingSpell1State();
    }

    @Override
    protected float getIntroSeconds() {
        return 1.8f;
    }

    @Override
    protected EntityMovementPattern createIntroMovement(Boss boss) {
        return BossGlide.home(boss, getIntroSeconds());
    }
}
