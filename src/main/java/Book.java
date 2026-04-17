public class Book {
    public static void main(String[] args) {
        BookProperties[] books = new BookProperties[10];
        books[0] = new BookProperties(1, "9780439708180", "Harry Potter and the Sorcerer's Stone", false, "");
        books[1] = new BookProperties(2, "978-0439139601", "Harry Potter and the Goblet of Fire", false, "");
        books[2] = new BookProperties(3, "978-0061120084", "To Kill a Mockingbird", false, "");
        books[3] = new BookProperties(4, "978-0451524935", "1984", false, "");
        books[4] = new BookProperties(5, "978-0307277671", "The Road", true, "Dave");
        books[5] = new BookProperties(6, "978-0743273565", "The Great Gatsby", false, "");
        books[6] = new BookProperties(7, "978-0316769488", "The Catcher in the Rye", false, "");
        books[7] = new BookProperties(8, "978-0544003415", "The Hobbit", false, "");
        books[8] = new BookProperties(9, "978-1501128035", "It", false, "");
        books[9] = new BookProperties(10, "978-0385472579", "Zen and the Art of Motorcycle Maintenance", true, "Jose");

    }

    public static void checkout(String) {

    }

}
