import java.util.Objects;

/**
 * Represents a novel with a title, author, and year of publication.
 * @author stephan knappstein A01208242
 * @version 1.0
 */
public class Novel {
    private String title;
    private String author;
    private int yearPublished;

    /**
     * Constructs a new Novel with the specified title, author, and year of publication.
     *
     * @param title         The title of the novel. Cannot be null or blank.
     * @param author        The author of the novel. Cannot be null or blank.
     * @param yearPublished The year the novel was published. Cannot be negative.
     * @throws IllegalArgumentException if any of the parameters are invalid.
     */
    public Novel(String title, String author, int yearPublished) {
        validateTitle(title);
        validateAuthor(author);
        validateYearPublished(yearPublished);
        this.title = title;
        this.author = author;
        this.yearPublished = yearPublished;
    }// end of constructor

    /**
     * Returns the title of the novel.
     *
     * @return The title of the novel.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the novel.
     *
     * @param title The new title of the novel. Cannot be null or blank.
     * @throws IllegalArgumentException if the title is invalid.
     */
    public void setTitle(String title) {
        validateTitle(title);
        this.title = title;
    }

    /**
     * Returns the author of the novel.
     *
     * @return The author of the novel.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the novel.
     *
     * @param author The new author of the novel. Cannot be null or blank.
     * @throws IllegalArgumentException if the author is invalid.
     */
    public void setAuthor(String author) {
        validateAuthor(author);
        this.author = author;
    }

    /**
     * Returns the year the novel was published.
     *
     * @return The year the novel was published.
     */
    public int getYearPublished() {
        return yearPublished;
    }

    /**
     * Sets the year the novel was published.
     *
     * @param yearPublished The new year of publication. Cannot be negative.
     * @throws IllegalArgumentException if the year is invalid.
     */
    public void setYearPublished(int yearPublished) {
        validateYearPublished(yearPublished);
        this.yearPublished = yearPublished;
    }

    /**
     * Validates the title of the novel.
     *
     * @param title The title to validate.
     * @return true if the title is valid.
     * @throws IllegalArgumentException if the title is null or blank.
     */
    private static boolean validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank.");
        }
        return true;
    }

    /**
     * Validates the author of the novel.
     *
     * @param author The author to validate.
     * @return true if the author is valid.
     * @throws IllegalArgumentException if the author is null or blank.
     */
    private static boolean validateAuthor(String author) {
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be blank.");
        }
        return true;
    }

    /**
     * Validates the year the novel was published.
     *
     * @param yearPublished The year to validate.
     * @return true if the year is valid.
     * @throws IllegalArgumentException if the year is negative.
     */
    private static boolean validateYearPublished(int yearPublished) {
        if (yearPublished < 0) {
            throw new IllegalArgumentException("Year published cannot be negative.");
        }
        return true;
    }

    /**
     * Indicates whether some other object is "equal to" this one.
     *
     * @param o The reference object with which to compare.
     * @return true if this object is the same as the o argument; false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Novel novel = (Novel) o;
        return yearPublished == novel.yearPublished &&
                Objects.equals(title, novel.title) &&
                Objects.equals(author, novel.author);
    }

    /**
     * Returns a hash code value for the object.
     *
     * @return A hash code value for this object.
     */
    @Override
    public int hashCode() {
        return Objects.hash(title, author, yearPublished);
    }

    /**
     * Returns a string representation of the object.
     *
     * @return A string representation of the object.
     */
    @Override
    public String toString() {
        return "Novel{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", yearPublished=" + yearPublished +
                '}';
    }
}
