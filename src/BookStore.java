import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a bookstore, which contains a collection of novels.
 * @author stephan knappstein A01208242
 * @version 1.0
 */
public class BookStore {
    private static final int YEARS_IN_DECADE = 9;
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
     * Finds and prints all novels published in a specific decade, sorted by publication year.
     * A decade is defined as a 10-year period starting from the given year (e.g., 1950 represents 1950-1959).
     *
     * @param decade The starting year of the decade (e.g., 1950).
     */
    private void printGroupByDecade(int decade) {
        int endYear = decade + YEARS_IN_DECADE;
        List<Novel> novelsInDecade = novels.stream()
                .filter(novel -> {
                    int year = novel.getYearPublished();
                    return (year >= decade) && (year <= endYear);
                })
                .sorted(Comparator.comparingInt(Novel::getYearPublished))
                .collect(Collectors.toList());

        if (novelsInDecade.isEmpty()) {
            System.out.println("  No novels found in the " + decade + "s.");
        } else {
            novelsInDecade.forEach(System.out::println);
        }
    }

    /**
     * Finds and prints the novel with the longest title.
     * If multiple novels have the same longest title length, one is chosen arbitrarily.
     */
    private void getLongest() {
        Comparator<Novel> novelTitleLengthComparator = Comparator.comparingInt(x -> x.getTitle().length());
        Optional<Novel> longestTitleLength = novels.stream()
                .max(novelTitleLengthComparator);
        if (longestTitleLength.isPresent()) {
            System.out.println(
                    "Longest book title: " + longestTitleLength.get().getTitle()
            );
        }
    }

    /**
     * Checks if there is at least one novel published within a given range of years (inclusive).
     *
     * @param firstYear The starting year of the range.
     * @param lastYear  The ending year of the range.
     * @return true if a book exists within the range, false otherwise.
     */
    boolean isThereABookWrittenBetween(int firstYear, int lastYear) {
        return novels.stream().anyMatch(novel -> {
            int year = novel.getYearPublished();
            return (year >= firstYear) && (year <= lastYear);
        });
    }

    /**
     * Counts how many book titles contain a given word (case-insensitive).
     * @param word The word to search for in the titles.
     * @return The number of books containing the word.
     */
    int howManyBooksContain(String word){
        return (int) novels.stream().filter(novel -> novel.getTitle().toUpperCase().contains(word.toUpperCase())).count();
    }

    /**
     * Calculates the percentage of novels in the collection that were published within a given range of years.
     *
     * @param firstYear The starting year of the range (inclusive).
     * @param lastYear  The ending year of the range (inclusive).
     * @return The percentage of books written in that range, or 0.0 if there are no books.
     */
    double whichPercentWrittenBetween(int firstYear, int lastYear){
        if (novels == null || novels.isEmpty()) {
            return 0.0;
        }
        long countInRange = novels.stream()
                .filter(novel ->{
                    int year = novel.getYearPublished();
                    return (year >= firstYear) && (year <= lastYear);
                })
                .count();

        return ((double) countInRange / novels.size()) * 100.0;
    }

    /**
     * Finds the oldest novel in the collection based on publication year.
     *
     * @return A string representation of the oldest novel, or a message if the collection is empty.
     */
    String getOldestBook() {
        Comparator<Novel> yearPublishedComparator = Comparator.comparingInt(Novel::getYearPublished);
        Optional<Novel> oldestBook = novels.stream()
                .min(yearPublishedComparator);
        if (oldestBook.isPresent()) {
            return oldestBook.get().toString();
        }
        return "No books found.";
    }

    /**
     * Finds all novels with a title of a specific length.
     *
     * @param length The exact length of the title to search for.
     * @return A list of novels that match the specified title length. The list will be empty if no matches are found.
     */
    List<Novel> getBooksThisLength(int length) {
        return novels.stream()
                .filter(novel -> novel.getTitle().length() == length)
                .collect(Collectors.toList());
    }

    /**
     * The main method for the BookStore application.
     * @param args The command line arguments.
     */
    public static void main(String[] args) {
        BookStore canadaBooks = new BookStore("Canada Books");
        System.out.println("Welcome to " + canadaBooks.bookStoreName + "!");
        System.out.println("======================================================");
        System.out.println("Output from  printAllTitles() ");
        canadaBooks.printAllTitles();
        System.out.println("======================================================");
        System.out.println("Output from  printBookTitle('I, Claudius') ");
        canadaBooks.printBookTitle("I, Claudius");
        System.out.println("======================================================");
        System.out.println("Output from  printTitlesInAlphaOrder() ");
        canadaBooks.printTitlesInAlphaOrder();
        System.out.println("======================================================");
        System.out.println("Output from  printGroupByDecade(1950) ");
        canadaBooks.printGroupByDecade(1950);
        System.out.println("======================================================");
        System.out.println("Output from  getLongest() ");
        canadaBooks.getLongest();
        System.out.println("======================================================");
        System.out.println("True or False : isThereABookWrittenBetween(1900,1910) ?");
        System.out.println(canadaBooks.isThereABookWrittenBetween(1900, 1910));
        System.out.println("======================================================");
        System.out.println("howManyBooksContain('sun')");
        System.out.println("There are "+ canadaBooks.howManyBooksContain("sun")+ " books with the word 'sun' in the title" );
        System.out.println("======================================================");
        System.out.println("whichPercentWrittenBetween(1920,1940)");
        double percentage = canadaBooks.whichPercentWrittenBetween(1920, 1940);
        System.out.println(String.format("%.2f%% of books were written between 1920 and 1940.", percentage));
        System.out.println("======================================================");
        System.out.println("Output from getOldestBook()");
        System.out.println("The oldest book in the collection is " + canadaBooks.getOldestBook());
        System.out.println("======================================================");
        System.out.println("Output from getBooksThisLength(19)");
        System.out.println("This is the list of books whose title contains 19 characters" +
                canadaBooks.getBooksThisLength(19) + "\n");
        System.out.println("======================================================");
        System.out.println("Thank you for using " + canadaBooks.bookStoreName + "!");

    } // end of main method
} // end of class