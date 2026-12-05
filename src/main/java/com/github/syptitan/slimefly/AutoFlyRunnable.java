package com.github.syptitan.slimefly;

import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class AutoFlyRunnable extends BukkitRunnable {

    private final Player player;
    private final FlyEnableManager manager;
    private final StringManager strings;

	public AutoFlyRunnable(Player player, FlyEnableManager manager, StringManager strings) {
	    this.player = player;
		this.manager = manager;
		this.strings = strings;
	}

	@Override
	public void run() {
        if (!player.isConnected()) {
            // Left
            this.cancel();
        }

        if (player.getAllowFlight() && !manager.getFlyEnabled(player)) {
            // Enabled manually somehow
            manager.setAutoFly(player, false);
            player.sendMessage(strings.getMessage_auto_exit_disable());
            this.cancel();
            return;
        }

        if (!manager.getAutoFlyEnabled(player)) {
            this.cancel();
            return;
        }

        if (manager.inValidClaim(player) && !manager.getFlyEnabled(player)) {
            // Entered claim
            manager.setFly(player, true);
            player.sendMessage(strings.getMessage_enable());
        }
	}
}
