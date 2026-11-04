package com.github.syptitan.slimefly;

import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public class StringUtil {
    /*
        Turns ampersand-formatted text into adventure components
    */
    
    private static LegacyComponentSerializer serializer = LegacyComponentSerializer.legacyAmpersand();

    public static TextComponent deserialiseString(String text) {
        return serializer.deserialize(text);
    }

}
