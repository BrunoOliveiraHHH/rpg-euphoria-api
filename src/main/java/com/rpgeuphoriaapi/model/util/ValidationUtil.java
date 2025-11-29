package com.rpgeuphoriaapi.model.util;

public class ValidationUtil {

    public static boolean StringIsNullOrEmpty(String dado) {
        return dado == null || dado.isEmpty();
    }

    public static boolean IntIsNull(Integer dado) {
        return dado == null;
    }

    public static boolean IntegerIsGreaterOrEqualThan(Integer dado, Integer valorComp) {
        return dado >= valorComp;
    }

    public static boolean IntegerIsGreaterThanZero(Integer dado) {
        return dado > 0;
    }

    public static boolean IntegerIsLessOrEqualThan(Integer dado, Integer valorComp) {
        return dado <= valorComp;
    }
}
