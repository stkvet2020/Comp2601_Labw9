import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Represents a bookstore, which contains a collection of novels.
 * @author stephan knappstein A01208242
 * @version 1.0
 */
public class BookStore {
    private String bookStoreName;
    private ArrayList<Novel> novels;

    /**
     * Constructs a new BookStore with the specified name and populates its novel collection
     * from the "books.csv" file.
     *
     * @param bookStoreName The name of the bookstore. Cannot be null or blank.
     * @throws IllegalArgumentException if the bookStoreName is invalid.
     */
    public BookStore(String bookStoreName) {
        validateBookStoreName(bookStoreName);
        this.bookStoreName = bookStoreName;
        this.novels = new ArrayList<>();

        String filePath = "resources" + File.separator + "books.csv";
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("The file was not found.");
            return; // Exit constructor if file not found
        }
        Scanner fileScanner = null;
        try {
            fileScanner = new Scanner(file);
            while (fileScanner.hasNextLine()) {
                String oneLine = fileScanner.nextLine();
                String[] parts = oneLine.split(",");
                if (parts.length == 3) {
                    try {
                        String title = parts[0].trim();
                        String author = parts[1].trim();
                        int yearPublished = Integer.parseInt(parts[2].trim());
                        Novel novel = new Novel(title, author, yearPublished);
                        novels.add(novel);
                    } catch (NumberFormatException e) {
                        System.out.println("Ignoring malformed line (invalid year): " + oneLine);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Ignoring invalid novel data: " + e.getMessage() + " in line: " + oneLine);
                    }
                } else {
                    System.out.println("Ignoring malformed line (incorrect number of fields): " + oneLine);
                }
            }
        } catch (FileNotFoundException e) {
            // This case is handled by the file.exists() check, but it's good practice to keep it
            e.printStackTrace();
        } finally {
            if (fileScanner != null) {
                fileScanner.close();
            }
        }
    }// end of constructor

    /**
     * Validates the bookstore name.
     *
     * @param bookStoreName The name to validate.
     * @return true if the name is valid.
     * @throws IllegalArgumentException if the name is null or blank.
     */
    private static boolean validateBookStoreName(String bookStoreName) {
        if (bookStoreName == null || bookStoreName.isBlank()) {
            throw new IllegalArgumentException("Book store name cannot be blank.");
        }
        return true;
    }

    /**
     * The main method for the BookStore application.
     * @param args The command line arguments.
     */
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }
    }
    
}
