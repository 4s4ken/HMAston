import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        List<Student> students = readStudents(Path.of("students.txt"));

        students.stream()
                .peek(System.out::println)
                .flatMap(student -> student.getBooks().stream())
                .sorted(Comparator.comparingInt(Book::getPages))
                .distinct()
                .filter(book -> book.getYear() > 2000)
                .limit(3)
                .map(Book::getYear)
                .findFirst()
                .ifPresentOrElse(System.out::println,
                        () -> System.out.println("Book not found"));
    }

    private static List<Student> readStudents(Path path) throws IOException {
        List<Student> students = new ArrayList<>();
        for (String line : Files.readAllLines(path)) {
            if (line.isBlank()) continue;
            String[] fields = line.split(";", -1);
            List<Book> books = new ArrayList<>();
            for (int i = 1; i < fields.length; i++) {
                String[] data = fields[i].split("\\|", -1);
                if (data.length != 4) {
                    throw new IllegalArgumentException("Invalid book: " + fields[i]);
                }
                books.add(new Book(data[0], data[1],
                        Integer.parseInt(data[2]), Integer.parseInt(data[3])));
            }
            students.add(new Student(fields[0], books));
        }
        return students;
    }
}
