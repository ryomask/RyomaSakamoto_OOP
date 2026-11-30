
package com.ryoma.frontend.states;

import com.ryoma.frontend.objects.GameObject;
import com.ryoma.frontend.objects.patterns.shootingStrategy.RingShot;
import com.ryoma.frontend.objects.patterns.shootingStrategy.SpreadShot;

import java.util.List;
import java.util.function.Supplier;

/**
 * Danmaku patterns for Hong Meiling.
 */
public final class MeilingAttacks {

    private MeilingAttacks() {
    }

    public static List<Supplier<Attack>> nonSpell(GameObject player) {
        return List.of(
            () -> new Attack("Crimson Fist - aimed fans")
                .at(
                    0.35f,
                    new SpreadShot(
                        175f, 5, 48f, 8,
                        player, "bullet_danmaku_red"
                    )
                )
                .at(
                    0.95f,
                    new SpreadShot(
                        185f, 5, 48f, 8,
                        player, "bullet_danmaku_orange"
                    )
                )
                .at(
                    1.55f,
                    new SpreadShot(
                        195f, 7, 64f, 8,
                        player, "bullet_danmaku_red"
                    )
                )
                .thenRest(1.1f),

            () -> new Attack("Rainbow Guard - rotating rings")
                .at(
                    0.25f,
                    new RingShot(125f, 20, 8)
                        .withSpriteKey("bullet_danmaku_red")
                )
                .at(
                    0.75f,
                    new RingShot(145f, 20, 8)
                        .withAngleOffset(9f)
                        .withSpriteKey("bullet_danmaku_orange")
                )
                .at(
                    1.25f,
                    new RingShot(165f, 20, 8)
                        .withAngleOffset(18f)
                        .withSpriteKey("bullet_danmaku_green")
                )
                .thenRest(1.0f),

            () -> new Attack("Scarlet Cross - aimed spread")
                .at(
                    0.2f,
                    new SpreadShot(
                        160f, 9, 80f, 8,
                        player, "bullet_danmaku_purple"
                    )
                )
                .at(
                    0.65f,
                    new SpreadShot(
                        190f, 3, 24f, 8,
                        player, "bullet_danmaku_red"
                    )
                )
                .at(
                    1.1f,
                    new SpreadShot(
                        160f, 9, 80f, 8,
                        player, "bullet_danmaku_purple"
                    )
                )
                .thenRest(1.2f)
        );
    }

    public static List<Supplier<Attack>> spellOne(GameObject player) {
        return List.of(
            () -> new Attack("Rainbow Taijiquan")
                .at(
                    0.2f,
                    new RingShot(115f, 24, 8)
                        .withSpriteKey("bullet_danmaku_red")
                )
                .at(
                    0.55f,
                    new RingShot(135f, 24, 8)
                        .withAngleOffset(7.5f)
                        .withSpriteKey("bullet_danmaku_orange")
                )
                .at(
                    0.9f,
                    new RingShot(155f, 24, 8)
                        .withAngleOffset(15f)
                        .withSpriteKey("bullet_danmaku_green")
                )
                .at(
                    1.25f,
                    new SpreadShot(
                        175f, 7, 70f, 8,
                        player, "bullet_danmaku_purple"
                    )
                )
                .thenRest(1.2f),

            () -> new Attack("Rainbow Rain")
                .at(
                    0.15f,
                    new SpreadShot(
                        130f, 13, 105f, 8,
                        player, "bullet_danmaku_orange"
                    )
                )
                .at(
                    0.55f,
                    new SpreadShot(
                        155f, 11, 90f, 8,
                        player, "bullet_danmaku_green"
                    )
                )
                .at(
                    0.95f,
                    new SpreadShot(
                        180f, 9, 75f, 8,
                        player, "bullet_danmaku_red"
                    )
                )
                .thenRest(1.25f)
        );
    }

    public static List<Supplier<Attack>> finalSpell(GameObject player) {
        return List.of(
            () -> new Attack("Prismatic Typhoon")
                .at(
                    0.15f,
                    new RingShot(135f, 32, 9)
                        .withSpriteKey("bullet_danmaku_red")
                )
                .at(
                    0.45f,
                    new RingShot(150f, 32, 9)
                        .withAngleOffset(5.6f)
                        .withSpriteKey("bullet_danmaku_orange")
                )
                .at(
                    0.75f,
                    new RingShot(165f, 32, 9)
                        .withAngleOffset(11.2f)
                        .withSpriteKey("bullet_danmaku_green")
                )
                .at(
                    1.05f,
                    new RingShot(180f, 32, 9)
                        .withAngleOffset(16.8f)
                        .withSpriteKey("bullet_danmaku_purple")
                )
                .at(
                    1.35f,
                    new SpreadShot(
                        190f, 9, 82f, 9,
                        player, "bullet_danmaku_red"
                    )
                )
                .thenRest(1.25f),

            () -> new Attack("Scarlet Dragon")
                .at(
                    0.2f,
                    new SpreadShot(
                        145f, 15, 110f, 9,
                        player, "bullet_danmaku_red"
                    )
                )
                .at(
                    0.6f,
                    new SpreadShot(
                        170f, 11, 88f, 9,
                        player, "bullet_danmaku_orange"
                    )
                )
                .at(
                    1.0f,
                    new SpreadShot(
                        195f, 7, 66f, 9,
                        player, "bullet_danmaku_green"
                    )
                )
                .at(
                    1.4f,
                    new RingShot(175f, 28, 9)
                        .withAngleOffset(6f)
                        .withSpriteKey("bullet_danmaku_purple")
                )
                .thenRest(1.2f)
        );
    }
}
