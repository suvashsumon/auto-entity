package util;

import annotation.Column;
import annotation.Table;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class SqlGenerator {

    public static <T> String generateInsert(T entity) {
        Class<?> clazz = entity.getClass();

        if (!clazz.isAnnotationPresent(Table.class)) {
            throw new IllegalArgumentException("Missing @Table annotation");
        }

        Table table = clazz.getAnnotation(Table.class);
        List<String> columns = new ArrayList<>();
        List<String> values = new ArrayList<>();

        try {
            for (Field field : clazz.getDeclaredFields()) {
                if (field.isAnnotationPresent(Column.class)) {
                    Column column = field.getAnnotation(Column.class);
                    field.setAccessible(true);
                    Object value = field.get(entity);

                    columns.add(column.name());

                    if (value instanceof String) {
                        values.add("'" + value + "'");

                    } else {
                        values.add(value.toString());
                    }
                }
            }

        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        return "INSERT INTO " + table.name() +
                " (" + String.join(", ", columns) + ") " +
                "VALUES (" + String.join(", ", values) + ");";
    }
}
