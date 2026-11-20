package com.affan.frontend.states;

import com.affan.frontend.objects.enemies.Boss;
import com.affan.frontend.systems.LevelWaveManager;

public class StageClearState implements WaveState {
    @Override
    public void onEnter(LevelWaveManager manager) {
        System.out.println("[LevelWaveManager] STAGE 1 CLEAR!");
        if (manager != null) {
            Boss boss = manager.getBoss();
            if (boss != null && !boss.isDestroyed()) {
                boss.destroy();
            }
        }
    }

    @Override
    public void update(LevelWaveManager manager, float delta) {
    }
}
