import java.util.Scanner;

public class SafeInput {

    public static int getRangedInt(Scanner console, String prompt, int low, int high) {
        int result = 0;
        boolean done = false;

        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (console.hasNextInt()) {
                result = console.nextInt();
                console.nextLine(); // clear buffer
                if (result >= low && result <= high) {
                    done = true;
                } else {
                    System.out.println("Number is out of range [" + low + " - " + high + "]. Try again.");
                }
            } else {
                String trash = console.nextLine();
                System.out.println("Invalid input (" + trash + "). Enter an integer.");
            }
        } while (!done);

        return result;
    }

    public static boolean getYNConfirm(Scanner console, String prompt) {
        String response = "";
        boolean retVal = false;
        boolean done = false;

        do {
            System.out.print(prompt + " [Y/N]: ");
            response = console.nextLine().trim();
            if (response.equalsIgnoreCase("Y")) {
                retVal = true;
                done = true;
            } else if (response.equalsIgnoreCase("N")) {
                retVal = false;
                done = true;
            } else {
                System.out.println("Invalid input. Please enter Y or N.");
            }
        } while (!done);

        return retVal;
    }
}