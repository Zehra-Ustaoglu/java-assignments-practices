package com.example.lab;

import java.lang.reflect.Field;

public class Validator {

    public static void validate(Object obj) throws Exception {
        Class<?> clazz = obj.getClass();

        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(NotEmpty.class)) {
                field.setAccessible(true);
                Object value = field.get(obj);

                if (value == null) {
                    throw new IllegalArgumentException(
                            "Field " + field.getName() + " must not be empty"
                    );
                }

                if (value instanceof String) {
                    String str = ((String) value).trim();
                    if (str.isEmpty()) {
                        throw new IllegalArgumentException(
                                "Field " + field.getName() + " must not be empty"
                        );
                    }
                }
            }
        }
    }
}
