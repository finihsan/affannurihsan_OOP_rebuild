package com.affan.frontend.commands;

import com.affan.frontend.objects.GameObject;
import com.affan.frontend.objects.Player;
import com.affan.frontend.systems.BulletManager;

import java.util.List;

public class BombCommand implements Command {
    private List<GameObject> entities;

    public BombCommand(List<GameObject> entities) {
        this.entities = entities;
    }

    public BombCommand() {
        this(null);
    }

    @Override
    public void execute(Player player, BulletManager bulletManager) {
        if (player != null) {
            player.useBomb(bulletManager, entities);
        }
    }

    public List<GameObject> getEntities() { return entities; }
    public void setEntities(List<GameObject> entities) { this.entities = entities; }
}
