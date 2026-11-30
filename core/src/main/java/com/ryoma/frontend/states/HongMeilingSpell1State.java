
package com.ryoma.frontend.states;

import com.ryoma.frontend.objects.GameObject;
import com.ryoma.frontend.objects.enemies.Boss;

import java.util.List;
import java.util.function.Supplier;

public class HongMeilingSpell1State extends SpellCardState {

    @Override
    protected String getSpellName() {
        return "彩華「虹色太極拳」";
    }

    @Override
    protected int getStartingLife() {
        return 2400;
    }

    @Override
    protected float getTimeoutSeconds() {
        return 55f;
    }

    @Override
    protected List<Supplier<Attack>> createAttackBlocks(GameObject player) {
        return MeilingAttacks.spellOne(player);
    }

    @Override
    protected WaveState createNextState() {
        return new HongMeilingNonSpell2State();
    }

    @Override
    protected void onSpellStart(Boss boss) {
        boss.setName("Hong Meiling");
    }
}
