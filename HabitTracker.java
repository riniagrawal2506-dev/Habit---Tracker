import java.util.ArrayList;
import java.util.Scanner;

public class HabitTracker {
    public static void main(String[] args) {
        ArrayList<Habit> habits = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Habit");
            System.out.println("2. View Habits");
            System.out.println("3. Toggle Habit");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter habit: ");
                    String name = sc.nextLine();
                    habits.add(new Habit(name));
                    break;

                case 2:
                    for (int i = 0; i < habits.size(); i++) {
                        System.out.print(i + ": ");
                        habits.get(i).display();
                    }
                    break;

                case 3:
                    System.out.print("Enter index: ");
                    int idx = sc.nextInt();
                    habits.get(idx).toggleStatus();
                    break;

                case 4:
                    return;
            }
        }
    }
}
