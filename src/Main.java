// Main.java
public class Main {
    public static void main(String[] args) {
        // Kitabxana obyekti yarat
        Library<Library.Section> library = new Library<>();

        // Bölmələr yaradılır
        Library.Section fiction = new Library.Section("Fiction");
        Library.Section science = new Library.Section("Science");
        Library.Section history = new Library.Section("History");

        // Kitablar yaradılır (inner class vasitəsilə)
        Library<Library.Section>.Book b1 = library.new Book("The Martian", "Andy Weir", 2011);
        Library<Library.Section>.Book b2 = library.new Book("Project Hail Mary", "Andy Weir", 2021);
        Library<Library.Section>.Book b3 = library.new Book("A Brief History of Time", "Stephen Hawking", 1988);
        Library<Library.Section>.Book b4 = library.new Book("1984", "George Orwell", 1949);
        Library<Library.Section>.Book b5 = library.new Book("Sapiens", "Yuval Noah Harari", 2011);

        // Kitablar bölmələrə əlavə olunur
        fiction.addBook(b1);
        fiction.addBook(b2);
        fiction.addBook(b4);
        science.addBook(b3);
        history.addBook(b5);

        // Bölmələr kitabxanaya əlavə olunur
        library.addSection(fiction);
        library.addSection(science);
        library.addSection(history);

        System.out.println("========== BÜTÜN BÖLMƏLƏR ==========");
        // Bütün bölmələri göstər
        library.displayAllSections();

        System.out.println("\n========== FILTER 1: 2015-dən sonra yazılan kitablar ==========");
        // Anonymous class vasitəsilə filter tətbiqi
        library.filterBooks(new BookFilter() {
            @Override
            public boolean filter(Library.Book book) {
                return book.getYear() > 2015; // yalnız 2015-dən sonra yazılan kitablar
            }
        });

        System.out.println("\n========== FILTER 2: Müəllifi Andy Weir olan kitablar ==========");
        // Başqa bir filter
        library.filterBooks(new BookFilter() {
            @Override
            public boolean filter(Library.Book book) {
                return book.getAuthor().equals("Andy Weir");
            }
        });

        System.out.println("\n========== FILTER 3: 2000-dən əvvəl yazılan kitablar ==========");
        // Lambda ifadəsi ilə də yazmaq olar (Java 8+)
        library.filterBooks(book -> book.getYear() < 2000);

        System.out.println("\n========== FILTER 4: Adında 'History' olan kitablar ==========");
        library.filterBooks(new BookFilter() {
            @Override
            public boolean filter(Library.Book book) {
                return book.getTitle().contains("History");
            }
        });
    }
}