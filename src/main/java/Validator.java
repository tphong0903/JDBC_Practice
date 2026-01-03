import java.util.Scanner;

public class Validator {
    private static final Scanner sc = new Scanner(System.in);

    public static int checkInt(String msg){
        while (true){
            try {
                System.out.print(msg);
                int input = sc.nextInt();
                sc.nextLine();
                return input;
            } catch (Exception e){
                System.err.println("\n"+e.getMessage());
            }
        }
    }

    public static double checkDouble(String msg){
        while (true){
            try {
                System.out.print(msg);
                double input = sc.nextDouble();
                sc.nextLine();
                return input;
            } catch (Exception e){
                System.err.println("\n"+e.getMessage());
            }
        }
    }

    public static String checkString(String msg){
        while (true){
            try {
                System.out.print(msg);
                String input = sc.nextLine().trim();
                if(input.isEmpty() || input.isBlank())
                    throw new IllegalAccessException("Invalid Input");
                return input;
            } catch (Exception e){
                System.err.println("\n"+e.getMessage());
            }
        }
    }
}
