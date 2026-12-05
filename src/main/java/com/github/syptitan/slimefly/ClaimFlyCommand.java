package com.github.syptitan.slimefly;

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
        Sets your (auto) claimfly status

        Mainly does a lot of parsing, the real flight logic happens in FlyEnableManager
    */

    private final FlyEnableManager manager;
    private final StringManager strings;

    ClaimFlyCommand(FlyEnableManager manager, SlimeFly plugin) {
        this.manager = manager;
        this.strings = plugin.getStringManager();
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
            case "t":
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
            case "s":
            case "status":
                currentState = manager.getFlyEnabled(player);
                if (currentState) {
                    player.sendMessage(strings.getMessage_status_enabled());
                }
                else {
                    player.sendMessage(strings.getMessage_status_disabled());
                }
                return;
            default:
                // We do not care about more than one command if it's not auto
                sender.sendMessage(String.format("/claimfly [toggle|on|off|status%s]",(player.hasPermission("slimefly.auto")?"|auto":"")));
                return;
            case "a":
            case "auto":
                if (!player.hasPermission("slimefly.auto")) {
                    player.sendMessage("No permission!");
                    return;
                }
                switch (args.length>1 ? args[1]:"toggle") {
                    case "t":
                    case "toggle":
                        boolean currentAutoState = manager.getAutoFlyEnabled(player);
                        manager.setAutoFly(player, !currentAutoState);
                        if (!currentAutoState) {
                            player.sendMessage(strings.getMessage_auto_enable());
                        }
                        else {
                            player.sendMessage(strings.getMessage_auto_disable());
                        }
                        return;
                    case "on":
                        manager.setAutoFly(player, true);
                        player.sendMessage(strings.getMessage_auto_enable());
                        return;
                    case "off":
                        manager.setAutoFly(player, false);
                        player.sendMessage(strings.getMessage_auto_disable());
                        return;
                    case "s":
                    case "status":
                        currentAutoState = manager.getAutoFlyEnabled(player);
                        if (currentAutoState) {
                            player.sendMessage(strings.getMessage_auto_status_enabled());
                        }
                        else {
                            player.sendMessage(strings.getMessage_auto_status_disabled());
                        }
                        return;
                    default:
                        sender.sendMessage("/claimfly auto [toggle|on|off|status]");
                        return;
                }
        }

        if (newState == true) {
            if (!manager.inValidClaim(player)) {
                player.sendMessage(strings.getMessage_no_perm());
                return;
            }
            if (manager.getFlyEnabled(player)) {
                player.sendMessage(strings.getMessage_already_flying());
                return;
            }
            manager.setFly(player, true);
            player.sendMessage(strings.getMessage_enable());
        }
        else {
            if (!manager.getFlyEnabled(player)) {
                player.sendMessage(strings.getMessage_already_off());
                return;
            }
            manager.setAutoFly(player, false);
            manager.setFly(player, false);
            manager.applySlowfalling(player, true);
            player.sendMessage(strings.getMessage_disable());
        }
    }

    @Override
    public String permission() {
        return "slimefly.use";
    }

    @Override
    public Collection<String> suggest(CommandSourceStack stack, String[] args) {
        boolean mayAuto = stack.getExecutor() instanceof Player && stack.getExecutor().hasPermission("slimefly.auto");
        if (args.length <= 1) {
            List<String> suggestions = Arrays.asList("toggle", "on", "off", "status", "");
            if (mayAuto) {
                suggestions.set(suggestions.size()-1, "auto");
            }
            if (args.length < 1) return suggestions;
            suggestions = suggestions.stream().filter(sug -> sug.startsWith(args[0])).toList();
            return suggestions;
        }
        if (mayAuto && args.length == 2 && (args[0].equals("auto")||args[0].equals("a"))) {
            // Add permission check here later
            List<String> suggestions = Arrays.asList("toggle", "on", "off", "status");
            suggestions = suggestions.stream().filter(sug -> sug.startsWith(args[1])).toList();
            return suggestions;
        }

        return Collections.emptyList();
    }
}
