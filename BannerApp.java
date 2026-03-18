public class BannerApp {
    public static void main(String[] args) {
        // If no arguments are provided, use "World" as a default
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Loop through all names provided in command-line arguments
            for (String name : args) {
                System.out.println("Hello, " + name + "!");
            }
        }
    }
}