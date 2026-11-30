
package com.ryoma.frontend.states;

import com.ryoma.frontend.objects.GameObject;
import com.ryoma.frontend.objects.enemies.Boss;

import java.util.List;
import java.util.function.Supplier;

public class HongMeilingFinalSpellState extends SpellCardState {

    @Override
    protected String getSpellName() {
        return "彩華「極彩颱風」";
    }

    @Override
    protected int getStartingLife() {
        return 3200;
    }

    @Override
    protected float getTimeoutSeconds() {
        return 65f;
    }

    @Override
    protected List<Supplier<Attack>> createAttackBlocks(GameObject player) {
        return MeilingAttacks.finalSpell(player);
    }

    @Override
    protected WaveState createNextState() {
        return new StageClearState();
    }

    @Override
    protected boolean isFinalPhase() {
        return true;
    }

    @Override
    protected void onSpellStart(Boss boss) {
        boss.setName("Hong Meiling");
    }
}
