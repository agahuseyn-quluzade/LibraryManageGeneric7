import java.util.ArrayList;
import java.util.List;

public class Library<T extends Library.Section> {
    private List<T> sections;

    public Library() {
        this.sections = new ArrayList<>();
    }

    // Bölmə əlavə etmək
    public void addSection(T section) {
        sections.add(section);
    }

    // Bütün bölmələri göstərmək
    public void displayAllSections() {
        for (T section : sections) {
            System.out.println("Section: " + section.getName());
            section.displayBooks();
        }
    }

    // Kitabları filterləmək
    public void filterBooks(BookFilter filter) {
        System.out.println("\nFiltered books (based on filter condition):");
        for (T section : sections) {
            for (Library.Book book : section.getBooks()) {
                if (filter.filter(book)) {
                    System.out.println(" - " + book);
                }
            }
        }
    }

    // ========== Book (non-static inner class) ==========
    public class Book {
        private String title;
        private String author;
        private int year;

        // Constructor
        public Book(String title, String author, int year) {
            this.title = title;
            this.author = author;
            this.year = year;
        }

        // Getter metodları
        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        public int getYear() {
            return year;
        }

        // toString metodu
        @Override
        public String toString() {
            return "Book{title='" + title + "', author='" + author + "', year=" + year + "}";
        }
    }

    // ========== Section (static nested class) ==========
    public static class Section {
        private String name;
        private List<Library.Book> books;

        // Constructor
        public Section(String name) {
            this.name = name;
            this.books = new ArrayList<>();
        }

        // Getter metodları
        public String getName() {
            return name;
        }

        public List<Library.Book> getBooks() {
            return books;
        }

        // Bölməyə kitab əlavə etmək
        public void addBook(Library.Book book) {
            books.add(book);
        }

        // Bölmədəki bütün kitabları göstərmək
        public void displayBooks() {
            for (Library.Book book : books) {
                System.out.println(" - " + book);
            }
        }
    }
}