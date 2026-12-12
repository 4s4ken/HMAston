import java.util.List;

public final class Student {
    private final String name;
    private final List<Book> books;

    public Student(String name, List<Book> books) {
        if (books.size() < 5) {
            throw new IllegalArgumentException("Student must have at least 5 books");
        }
        this.name = name;
        this.books = List.copyOf(books);
    }

    public List<Book> getBooks() { return books; }

    @Override
    public String toString() {
        return "Student{name='" + name + "', books=" + books + "}";
    }
}
