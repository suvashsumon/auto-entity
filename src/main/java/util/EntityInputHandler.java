package util;

import annotation.UserInput;

import java.lang.reflect.Field;
import java.util.Scanner;
import java.util.regex.Pattern;

public class EntityInputHandler {

    private static final Scanner scanner = new Scanner(System.in);

    public static <T> T createEntity(Class<T> clazz) {
        try {
            T instance = clazz.getDeclaredConstructor().newInstance();

            for (Field field : clazz.getDeclaredFields()) {
                if (field.isAnnotationPresent(UserInput.class)) {
                    UserInput annotation = field.getAnnotation(UserInput.class);
                    String value;

                    while (true) {
                        System.out.print(annotation.prompt());
                        value = scanner.nextLine().trim();

                        if (annotation.required() && value.isEmpty()) {
                            System.out.println("This field is required!");
                            continue;
                        }

                        if (!annotation.regex().isEmpty() && !value.isEmpty()) {
                            if (!Pattern.matches(annotation.regex(), value)) {
                                System.out.println("Invalid format! Try again.");
                                continue;
                            }
                        }

                        break;
                    }

                    field.setAccessible(true);

                    if (field.getType().equals(int.class) || field.getType().equals(Integer.class)) {
                        field.set(instance, Integer.parseInt(value));
                    } else if (field.getType().equals(double.class) || field.getType().equals(Double.class)) {
                        field.set(instance, Double.parseDouble(value));
                    } else {
                        field.set(instance, value);
                    }
                }
            }
            return instance;

        } catch (Exception e) {
            throw new RuntimeException("Error creating entity: " + e.getMessage(), e);
        }
    }
}
