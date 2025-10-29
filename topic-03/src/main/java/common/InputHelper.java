package common;

import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;

public class InputHelper {
    public static final Scanner scanner = new Scanner(System.in);

    public static <T> T input(String prompt, Function<String, T> parser){
        while (true){
            try{
                System.out.print(prompt);
                String line = scanner.nextLine().trim();
                return parser.apply(line);
            } catch (Exception _) {
                System.out.println(ErrorMessage.INVALID_INPUT_TYPE.getMessage());
            }
        }
    }

    public static String inputString (String prompt){
        return input(prompt, s -> s);
    }

    public static int inputInt (String prompt){
        return input(prompt, Integer::parseInt);
    }

    public static byte inputByte (String prompt){
        return input(prompt, Byte::parseByte);
    }

    public static float inputFloat (String prompt){
        return input(prompt, Float::parseFloat);
    }

    public static double inputDouble (String prompt){
        return input(prompt, Double::parseDouble);
    }

    public static boolean inputBoolean (String prompt){
        return input(prompt, Boolean::parseBoolean);
    }

}
