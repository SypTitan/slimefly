package com.github.syptitan.slimefly;

import com.github.syptitan.slimefly.Checkers.Checker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class FlyEnableManager {

    /*
        This class handles storage of players, setting their actual flight,
        running the checking Runnable and checking whether they are in the claim
        Also stores all the communication strings

        It's basically the main backend class everything else revolves around
    */

    private final Map<UUID, Boolean> claimFlyMap = new HashMap<>();
    private final Map<UUID, Boolean> autoFlyMap = new HashMap<>();
    private final SlimeFly plugin;
    private int slowfalling_time;
    private boolean slowfalling_manual;
    private StringManager strings;

    private List<Checker> checkers;

    public FlyEnableManager(SlimeFly plugin) {
        this.plugin = plugin;
        this.slowfalling_time = plugin.getSlowfallingTime();
        this.slowfalling_manual = plugin.getSlowfallingManual();

        this.strings = plugin.getStringManager();

        checkers = new ArrayList<>();
        if (plugin.getGPEnabled()) {
            checkers.add(new com.github.syptitan.slimefly.Checkers.CheckerGP());
        }
        if (plugin.getP2Enabled()) {
            checkers.add(new com.github.syptitan.slimefly.Checkers.CheckerP2());
        }
    }

    public void reloadConfig() {
        this.slowfalling_time = plugin.getSlowfallingTime();
        this.slowfalling_manual = plugin.getSlowfallingManual();

        if (checkers == null) {
            checkers = new ArrayList<>();
        } else {
            checkers.clear();
        }

        if (plugin.getGPEnabled()) {
            checkers.add(new com.github.syptitan.slimefly.Checkers.CheckerGP());
        }
        if (plugin.getP2Enabled()) {
            checkers.add(new com.github.syptitan.slimefly.Checkers.CheckerP2());
        }
    }

    public boolean getFlyEnabled(Player player) {
        Boolean isFlying = claimFlyMap.get(player.getUniqueId());
        if (isFlying == null) {
            setFly(player, false);
            return false;
        }
        return isFlying;
    }

    public void setFly(Player player, boolean willFly) {
        if (willFly && !getFlyEnabled(player)) {
            new CheckFlyRunnable(player, this, strings.getMessage_exit_disable()).runTaskTimer(plugin, 1, plugin.getCheckDelay());
            if (player.hasPotionEffect(PotionEffectType.SLOW_FALLING) && !player.getPotionEffect(PotionEffectType.SLOW_FALLING).isInfinite()) {
                player.removePotionEffect(PotionEffectType.SLOW_FALLING);
                player.setAllowFlight(true);
                player.setFlying(true);
            }
        }
        claimFlyMap.put(player.getUniqueId(), willFly);
        player.setAllowFlight(willFly);
    }

    public boolean getAutoFlyEnabled(Player player) {
        Boolean autoFlying = autoFlyMap.get(player.getUniqueId());
        if (autoFlying == null) {
            return false;
        }
        return autoFlying;
    }

    public void setAutoFly(Player player, boolean willAutoFly) {
        if (willAutoFly && !getAutoFlyEnabled(player)) {
            new AutoFlyRunnable(player, this, strings).runTaskTimer(plugin, 1, plugin.getCheckDelay());
        }
        autoFlyMap.put(player.getUniqueId(), willAutoFly);
    }

    public boolean inValidClaim(Player player) {
        for (Checker checker : checkers) {
            if (checker.validFlight(player)) {
                return true;
            }
        }
        return false;
    }

    public void applySlowfalling(Player player, boolean manual) {
        if (slowfalling_time <= 0) return;

        if (!manual || (slowfalling_manual && manual)) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_FALLING, slowfalling_time * 20, 0, false, true));
        }
    }
}
