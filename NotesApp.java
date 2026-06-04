import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class NotesApp { 

    static final String FILE_NAME = "notes.txt";

    // Add note
    public static void addNote() {
        Scanner sc = new Scanner(System.in);

        try {
            FileWriter writer = new FileWriter(FILE_NAME, true);

            System.out.println("Enter your note:");
            String note = sc.nextLine();

            writer.write(note + "\n");
            writer.close();

            System.out.println("Note saved successfully!");

        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }

    // View notes
    public static void viewNotes() {

        try {
            FileReader reader = new FileReader(FILE_NAME);

            int character;

            System.out.println("\nSaved Notes:");
            System.out.println("----------------");

            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("No notes found or file error.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Notes Manager ===");
            System.out.println("1. Add Note");
            System.out.println("2. View Notes");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addNote();
                    break;

                case 2:
                    viewNotes();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}