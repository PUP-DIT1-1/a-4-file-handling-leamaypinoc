import java.io.*;
import java.util.*;

public class PersistentRecordSystem {

    static final String FILE_NAME = "data.txt";

    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<Integer> scores = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadData();

        int choice = 0;

        while (choice != 6) {

            displayMenu();
            choice = getIntInput();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewAll();
                    break;

                case 3:
                    updateStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    searchStudent();
                    break;

                case 6:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    static void displayMenu() {
        System.out.println("\n===== STUDENT RECORD SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. View Records");
        System.out.println("3. Update Record");
        System.out.println("4. Delete Record");
        System.out.println("5. Search Student");
        System.out.println("6. Exit");
        System.out.print("Enter choice: ");
    }

    static void addStudent() {
        System.out.print("Student name: ");
        String name = sc.nextLine();

        System.out.print("Score: ");
        int score = getIntInput();

        names.add(name);
        scores.add(score);

        saveData();

        System.out.println("✔ Student added.");
    }

    static void viewAll() {
        if (names.isEmpty()) {
            System.out.println("No data found.");
            return;
        }

        System.out.println("\n--- LIST OF STUDENTS ---");
        for (int i = 0; i < names.size(); i++) {
            System.out.println("[" + i + "] " + names.get(i) + " -> " + scores.get(i));
        }
    }

    static void updateStudent() {
        viewAll();
        if (names.isEmpty()) return;

        System.out.print("Enter index to update: ");
        int i = getIntInput();

        if (i < 0 || i >= names.size()) {
            System.out.println("Invalid index.");
            return;
        }

        System.out.print("New name: ");
        String newName = sc.nextLine();

        System.out.print("New score: ");
        int newScore = getIntInput();

        names.set(i, newName);
        scores.set(i, newScore);

        saveData();

        System.out.println("✔ Record updated.");
    }

    static void deleteStudent() {
        viewAll();
        if (names.isEmpty()) return;

        System.out.print("Enter index to delete: ");
        int i = getIntInput();

        if (i < 0 || i >= names.size()) {
            System.out.println("Invalid index.");
            return;
        }

        names.remove(i);
        scores.remove(i);

        saveData();

        System.out.println("✔ Record deleted.");
    }

    static void searchStudent() {
        System.out.print("Enter name to search: ");
        String keyword = sc.nextLine().toLowerCase();

        boolean found = false;

        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).toLowerCase().contains(keyword)) {
                System.out.println(names.get(i) + " -> " + scores.get(i));
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching student found.");
        }
    }

    static void saveData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (int i = 0; i < names.size(); i++) {
                writer.write(names.get(i) + ":" + scores.get(i));
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    static void loadData() {
        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) return;

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(":");

                if (data.length == 2) {
                    names.add(data[0]);
                    scores.add(Integer.parseInt(data[1]));
                }
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error loading data.");
        }
    }

    static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}