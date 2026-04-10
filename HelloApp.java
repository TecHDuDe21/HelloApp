public class HelloApp {
    public static void main(String[] args) {
        // Check if no arguments are provided
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        // Use String.join() to efficiently concatenate all arguments with a comma and space
        String names = String.join(", ", args);

        // Print the final formatted greeting
        System.out.println("Hello, " + names + "!");
    }
}