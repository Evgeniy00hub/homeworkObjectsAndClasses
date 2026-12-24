public class Main {
    public static void main(String[] args) {
        Author author = new Author("Джордж", "Клейсон");
        Book book = new Book("Самый богатый человек в Вавилоне", "Джордж Клейсон", 1926);
        Book book1 = new Book("Гранатовый браслет", "Александр Куприн", 1911);
        System.out.println("author.getName() = " + author.getName());
        System.out.println("author.getSurname() = " + author.getSurname());
        System.out.println("book.getName() = " + book.getName());
        System.out.println("book.getAuthor() = " + book.getAuthor());
        System.out.println("book.getPublicationYear() = " + book.getPublicationYear());
        book.setPublicationYear(1927);
        System.out.println("book.getPublicationYear() = " + book.getPublicationYear());

    }
}