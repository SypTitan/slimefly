package com.github.syptitan.slimefly;

import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import net.kyori.adventure.text.TextComponent;

public class CheckFlyRunnable extends BukkitRunnable {
    /*
        Checks whether the player is online, flying, and in a claim
    */

    private final Player player;
    private final FlyEnableManager manager;
    private final TextComponent disable_message;

    public CheckFlyRunnable(Player player, FlyEnableManager manager, TextComponent disable_message) {
        this.player = player;
        this.manager = manager;
        this.disable_message = disable_message;
    }

    @Override
    public void run() {
        if (!player.isConnected()) {
            // Left
            this.cancel();
        }

        if (!manager.getFlyEnabled(player)) {
            // Disabled through command
            this.cancel();
        }

        if (!player.getAllowFlight()) {
            // Disabled through different source
            manager.setFly(player, false);
            this.cancel();
        }

        if (!manager.inValidClaim(player)) {
            // Out of claimfly range
            manager.setFly(player, false);
            manager.applySlowfalling(player, false);
            player.sendMessage(disable_message);
            this.cancel();
        }
    }
}
