//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        public class Author {
            private String firstName; // Имя автора
            private String lastName; // Фамилия автора

            // Конструктор класса Author
            public Author(String firstName, String lastName) {
                this.firstName = firstName;
                this.lastName = lastName;
            }

            // Геттер для имени автора
            public String getFirstName() {
                return firstName;
            }

            // Геттер для фамилии автора
            public String getLastName() {
                return lastName;
            }
        }

// Класс Book
        public class Book {
            private String title; // Название книги
            private Author author; // Автор книги
            private int publicationYear; // Год публикации

            // Конструктор класса Book
            public Book(String title, Author author, int publicationYear) {
                this.title = title;
                this.author = author;
                this.publicationYear = publicationYear;
            }

            // Геттер для названия книги
            public String getTitle() {
                return title;
            }

            // Геттер для автора книги
            public Author getAuthor() {
                return author;
            }

            // Геттер для года публикации
            public int getPublicationYear() {
                return publicationYear;
            }

            // Сеттер для года публикации
            public void setPublicationYear(int publicationYear) {
                this.publicationYear = publicationYear;
            }
        }

// Класс для запуска приложения
        public class LibraryApp {
            public static void main(String[] args) {
                // Создание авторов
                Author author1 = new Author("Leo", "Tolstoy");
                Author author2 = new Author("Fyodor", "Dostoevsky");

                // Создание книг
                Book book1 = new Book("War and Peace", author1, 1869);
                Book book2 = new Book("Crime and Punishment", author2, 1866);

                // Вывод информации о книгах
                System.out.println("Книга: " + book1.getTitle() + ", Автор: " + book1.getAuthor().getFirstName() + " " + book1.getAuthor().getLastName() + ", Год публикации: " + book1.getPublicationYear());
                System.out.println("Книга: " + book2.getTitle() + ", Автор: " + book2.getAuthor().getFirstName() + " " + book2.getAuthor().getLastName() + ", Год публикации: " + book2.getPublicationYear());

                // Изменение года публикации для одной из книг с помощью сеттера
                book1.setPublicationYear(1873);
                System.out.println("Обновленный год публикации для книги \"
                        + book1.getTitle() + "\": " + book1.getPublicationYear());
            }
        }
    }
}