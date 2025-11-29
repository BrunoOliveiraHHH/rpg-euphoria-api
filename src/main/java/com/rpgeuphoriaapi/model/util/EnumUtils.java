package com.rpgeuphoriaapi.model.util;

public class EnumUtils {

    public static <T extends Enum<T>> T valueOf(Class<T> enumClass, String value) {
        try {
            return value != null ? Enum.valueOf(enumClass, value) : null;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public static String getName(Enum<?> enumValue) {
        return enumValue == null ? null : enumValue.name();
    }

}
