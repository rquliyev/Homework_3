package Strings;

public class Main {
    static void main() {
        String text = " Java Programming is AWESOME! ";
        System.out.println(text);
        System.out.println(text.trim());
        System.out.println(text.length());
        System.out.println(text.toUpperCase());
        System.out.println(text.toLowerCase());
        System.out.println(text.replace("Java","Python"));
        System.out.println(text.contains("Programming"));
        System.out.println(text.startsWith("Java"));
        System.out.println(text.endsWith("!"));
        System.out.println(text.substring(6,17));
        System.out.println(text.indexOf("is"));
    }
}
