package com.github.syptitan.slimefly;

import org.bukkit.configuration.file.FileConfiguration;

import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public class StringManager {
    /*
        Class to handle the various configurable strings in the plugin
    */
	private TextComponent message_enable, message_disable, message_exit_disable,
	message_no_perm, message_already_off, message_already_flying, message_reload,
	message_status_enabled, message_status_disabled, message_auto_enable,
	message_auto_disable, message_auto_exit_disable, message_auto_status_enabled,
	message_auto_status_disabled;

    private static LegacyComponentSerializer serializer = LegacyComponentSerializer.legacyAmpersand();

    public StringManager() {}

	public StringManager(FileConfiguration config) {
	    newConfig(config);
	}

	public void newConfig(FileConfiguration config) {
		message_enable = deserialiseString(config.getString("string-enabled"));
        message_disable = deserialiseString(config.getString("string-disabled"));
        message_exit_disable = deserialiseString(config.getString("string-exit-disabled"));
        message_already_off = deserialiseString(config.getString("string-already-off"));
        message_already_flying = deserialiseString(config.getString("string-already-flying"));
        message_status_enabled = deserialiseString(config.getString("string-status-enabled"));
        message_status_disabled = deserialiseString(config.getString("string-status-disabled"));

        message_auto_enable = deserialiseString(config.getString("string-auto-enabled"));
        message_auto_disable = deserialiseString(config.getString("string-auto-disabled"));
        message_auto_exit_disable = deserialiseString(config.getString("string-auto-exit-disabled"));
        message_auto_status_enabled = deserialiseString(config.getString("string-auto-status-enabled"));
        message_auto_status_disabled = deserialiseString(config.getString("string-auto-status-disabled"));

        message_reload = deserialiseString(config.getString("string-reload"));
        message_no_perm = deserialiseString(config.getString("string-no-permission"));
	}

	private TextComponent deserialiseString(String text) {
        return serializer.deserialize(text);
    }


	public TextComponent getMessage_enable() {
        return message_enable;
    }

    public TextComponent getMessage_disable() {
        return message_disable;
    }

    public TextComponent getMessage_exit_disable() {
        return message_exit_disable;
    }

    public TextComponent getMessage_status_enabled() {
        return message_status_enabled;
    }

    public TextComponent getMessage_status_disabled() {
        return message_status_disabled;
    }

    public TextComponent getMessage_no_perm() {
        return message_no_perm;
    }

    public TextComponent getMessage_already_off() {
        return message_already_off;
    }

    public TextComponent getMessage_already_flying() {
        return message_already_flying;
    }

    public TextComponent getMessage_reload() {
        return message_reload;
    }

    public TextComponent getMessage_auto_enable() {
        return message_auto_enable;
    }

    public TextComponent getMessage_auto_disable() {
        return message_auto_disable;
    }

    public TextComponent getMessage_auto_exit_disable() {
        return message_auto_exit_disable;
    }

    public TextComponent getMessage_auto_status_enabled() {
        return message_auto_status_enabled;
    }

    public TextComponent getMessage_auto_status_disabled() {
        return message_auto_status_disabled;
    }
}
