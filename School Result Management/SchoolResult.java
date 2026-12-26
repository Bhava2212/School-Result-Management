
import java.util.Scanner;

public class SchoolResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = "";
        int total = 0;
        double percentage = 0;
        String result = "";
        int choice;

        do {
            System.out.println("\n--- School Result Management ---");
            System.out.println("1. Enter Student Details");
            System.out.println("2. View Result");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    name = sc.next();

                    System.out.print("Enter Maths marks: ");
                    int maths = sc.nextInt();

                    System.out.print("Enter Science marks: ");
                    int science = sc.nextInt();

                    System.out.print("Enter English marks: ");
                    int english = sc.nextInt();

                    total = maths + science + english;
                    percentage = total / 3.0;

                    if (maths >= 35 && science >= 35 && english >= 35) {
                        result = "PASS";
                    } else {
                        result = "FAIL";
                    }
                    System.out.println("Details saved!");
                    break;

                case 2:
                    if (name.isEmpty()) {
                        System.out.println("No student details!");
                    } else {
                        System.out.println("\n--- Student Result ---");
                        System.out.println("Name: " + name);
                        System.out.println("Total: " + total + "/300");
                        System.out.println("Percentage: " + percentage + "%");
                        System.out.println("Result: " + result);
                    }
                    break;

                case 3:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 3);

        sc.close();
    }
}
