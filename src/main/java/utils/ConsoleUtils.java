package utils;

public class ConsoleUtils {

    public static void info(String message) {
        System.out.println("[INFO] " + message);
    }

    public static void success(String message) {
        System.out.println("[SUCCESS] " + message);
    }

    public static void error(String message) {
        System.err.println("[ERROR] " + message);
    }

    public static void step(String message) {
        System.out.println("\n[STEP] " + message + "\n");
    }

    public static void warning(String message) {
        System.out.println("[WARNING] " + message);
    }

    public static void clientResponse(int statusCode) {
        System.out.println("Статус код ответа : " + statusCode);
    }

    public static void separator() {
        System.out.println("\n==================================================");
    }
}
