import java.util.Scanner;

public class InputHelper {
    private Scanner scanner = new Scanner(System.in);
    public int getValidNumber(int min, int max) {
        while(true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if(value >= min && value <= max) {
                    return value;
                }
                System.out.println("Choose between "
                + min + " and " + max);
            }
            catch(Exception e) {

                System.out.println("Invalid input. Enter number only.");
            }
        }
    }


    public String getText() {

        return scanner.nextLine();
    }
}