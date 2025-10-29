package common;

import java.lang.reflect.Field;

public class TableDisplay {
    public static void displayBorder (Field[] fields){
        StringBuilder border = new StringBuilder();

        for (Field _ : fields)
            border.append(String.format("+%-20s", "").replace(' ', '-'));

        System.out.println(border.append("+"));
    }

    public static void displayHeader (Field[] fields){
        StringBuilder border = new StringBuilder();
        
        displayBorder(fields);
        
        for (Field column : fields)
            System.out.printf("|%-20s", column.getName());

        System.out.println(border.append("|"));

        displayBorder(fields);
    }

    public static void displayCell (Object content) throws IllegalAccessException {
        Field[] fields = content.getClass().getDeclaredFields();

        for (Field field : fields){
            field.setAccessible(true);
            Object value = field.get(content);

            System.out.printf("|%-20s", value);
        }

        System.out.println("|");

        displayBorder(fields);
    }
}
