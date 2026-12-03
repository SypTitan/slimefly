package com.github.syptitan.slimefly;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;

@NullMarked
public class ClaimFlyCommand implements BasicCommand {
    /*
        Sets your claimfly status

        Mainly does a lot of parsing, the real flight logic happens in FlyEnableManager
    */

    FlyEnableManager manager;
    SlimeFly plugin;

    ClaimFlyCommand(FlyEnableManager manager, SlimeFly plugin) {
        this.manager = manager;
        this.plugin = plugin;
    }

    @Override
    public void execute(CommandSourceStack source, String[] args) {
        Entity executor = source.getExecutor();
        if (!(source.getExecutor() instanceof Player)) return;
        Player player = (Player) executor;

        CommandSender sender = source.getSender();

        boolean newState = false;

        switch (args.length>0 ? args[0]:"toggle") {
            // No argument is also toggle
            case "toggle":
                boolean currentState = manager.getFlyEnabled(player);
                newState = !currentState;
                break;
            case "on":
                newState = true;
                break;
            case "off":
                newState = false;
                break;
            default:
                // We do not care about more than one command currently
                sender.sendMessage("/claimfly [toggle|on|off]");
                return;
        }

        if (newState == true) {
            if (!manager.inValidClaim(player)) {
                player.sendMessage(plugin.getMessage_no_perm());
                return;
            }
            if (manager.getFlyEnabled(player)) {
                player.sendMessage(plugin.getMessage_already_flying());
                return;
            }
            manager.setFly(player, true);
            player.sendMessage(plugin.getMessage_enable());
        }
        else {
            if (!manager.getFlyEnabled(player)) {
                player.sendMessage(plugin.getMessage_already_off());
                return;
            }
            manager.setFly(player, false);
            manager.applySlowfalling(player, true);
            player.sendMessage(plugin.getMessage_disable());
        }
    }

    @Override
    public String permission() {
        return "slimefly.use";
    }

    @Override
    public Collection<String> suggest(CommandSourceStack stack, String[] args) {
        // plugin.getLogger().warning(String.valueOf(args.length));
        if (args.length > 1) return Collections.emptyList();

        List<String> suggestions = Arrays.asList("toggle", "on", "off");

        if (args.length < 1) return suggestions;

        suggestions = suggestions.stream().filter(sug -> sug.startsWith(args[0])).toList();
        return suggestions;
    }
}
