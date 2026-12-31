
import java.util.Scanner;

public class FitnessTrackerCoach {

    static Scanner sc = new Scanner(System.in);

    // CO3: Array Fundamentals
    static int[] steps = new int[7];
    static int[] calories = new int[7];
    static int[] water = new int[7];

    // CO2: Recursion - Base Case and Recursive Case
    static int total(int a[], int n) {
        if (n == 0)
            return 0;
        return a[n - 1] + total(a, n - 1);
    }
    public static void main(String[] args) {

        // CO3: String Problem-Solving Patterns
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter height in meters: ");
        double height = sc.nextDouble();

        System.out.print("Enter weight in kg: ");
        double weight = sc.nextDouble();

        // CO1: Common Time Complexity Classes - O(1)
        double bmi = weight / (height * height);

        System.out.println("\nWelcome " + name);
        System.out.printf("BMI: %.2f%n", bmi);

        int choice = 0;

        while (choice != 8) {

            System.out.println("\n===== FITNESS TRACKER =====");
            System.out.println("1. Add Steps");
            System.out.println("2. Add Calories");
            System.out.println("3. Add Water");
            System.out.println("4. Weekly Report");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 3) {

                // CO3: Array Operations
                System.out.print("Enter day (1-7): ");
                int day = sc.nextInt();

                if (day < 1 || day > 7) {
                    System.out.println("Invalid day!");
                    continue;
                }

                System.out.print("Enter value: ");
                int value = sc.nextInt();

                if (value < 0) {
                    System.out.println("Invalid value!");
                    continue;
                }

                if (choice == 1)
                    steps[day - 1] = value;
                else if (choice == 2)
                    calories[day - 1] = value;
                else
                    water[day - 1] = value;

                System.out.println("Data saved successfully!");
            }

            else if (choice == 4) {

                // CO3: Array Traversal and Display
                System.out.println("\n========== WEEKLY FITNESS REPORT ==========");
                System.out.printf("%-8s %-12s %-12s %-10s%n",
                        "Day", "Steps", "Calories", "Water");

                for (int i = 0; i < 7; i++) {
                    System.out.printf("%-8d %-12d %-12d %-10d%n",
                            i + 1, steps[i], calories[i], water[i]);
                }

                // CO2: Recursion - Recursive Problem Solving
                System.out.println("\nTotal Steps: " + total(steps, 7));
                System.out.println("Total Calories: " + total(calories, 7));
                System.out.println("Total Water: " + total(water, 7));
            }

            else if (choice == 5 ||  choice == 8) {
                System.out.println("Thank you for using Fitness Tracker!");
                choice = 8;
            }

            else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}