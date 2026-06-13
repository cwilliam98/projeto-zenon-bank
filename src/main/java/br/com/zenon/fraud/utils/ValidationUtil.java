package br.com.zenon.fraud.utils;

public class ValidationUtil {
    public static void validateNotNull(Object value, String field) {
        if (value == null) {
            throw new IllegalArgumentException(field + " não pode ser nulo");
        }
    }
}
