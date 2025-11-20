import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Objects;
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
                String[] parts = oneLine.split(";");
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
     * Prints all novel titles in uppercase.
     */
    private void printAllTitles() {
        novels.stream()
                .map(x -> x.getTitle().toUpperCase())
                .forEach(System.out::println);
    }

    /**
     * Finds and prints the details of a novel by its title.
     * @param bookTitle The title of the book to find.
     */
    private void printBookTitle(String bookTitle) {
        novels.stream()
                .filter(n -> Objects.equals(n.getTitle(), bookTitle))
                .forEach(System.out::println);
    }

    /**
     * Prints all novel titles in alphabetical order, case-insensitively.
     */
    private void printTitlesInAlphaOrder() {
        novels.stream()
                .map(Novel::getTitle)
                .map(String::toUpperCase)
                .sorted()
                .forEach(System.out::println);
    }

    /**
     * The main method for the BookStore application.
     * @param args The command line arguments.
     */
    public static void main(String[] args) {
        BookStore canadaBooks = new BookStore("Canada Books");
        System.out.println("Welcome to " + canadaBooks.bookStoreName + "!");
        System.out.println("======================================================");
        System.out.println("Output from  printAll() ");
        canadaBooks.printAllTitles();
        System.out.println("======================================================");
        System.out.println("Output from  printBookTitle('I, Claudius') ");
        canadaBooks.printBookTitle("I, Claudius");
        System.out.println("======================================================");
        System.out.println("Output from  printTitlesInAlphaOrder() ");
        canadaBooks.printTitlesInAlphaOrder();
        System.out.println("======================================================");

    } // end of main method
} // end of class