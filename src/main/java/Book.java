import java.util.Scanner;

public class Book {
    static Scanner scanner = new Scanner(System.in);
    static BookProperties[] books = new BookProperties[10];

    public static void main(String[] args) {
        initializeBooks();
        System.out.println(books[1].title);
        boolean exit = false;
        do {
            welcomeScreen();
        }
        while (!exit);
    }





    public static void initializeBooks() {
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

    public static void welcomeScreen() {
        String welcomeScreen = """
                            Hello! Welcome to the Library of Ohara.
                ------------------------------------------------------------
                Here are your menu options.
                1. Show Available Books
                2. Show Checked Out Books
                3. Exit - closes out of the application
                (Enter 1/2/3) :""";
        System.out.println(welcomeScreen);
        String userInput = scanner.nextLine();
        switch (userInput) {
            case "1":
                //available books
                showAvailableBooks();
                break;
            case "2":
                showCheckedoutBooks();
                break;
            case "3":
                //exit the application
                break;
            default:
                System.out.println("wrong entry made");
        }
    }

    public static void showAvailableBooks() {
        System.out.println("ID \t ISBN \t \t Title");
        for (BookProperties currentBook : books) {
            if(currentBook.isCheckedOut == false){
                System.out.print(currentBook.id + "\t");
                System.out.print(currentBook.isbn + "\t");
                System.out.println(currentBook.title + "\t");
            }
            String availableBooksMenu = """
                    Here are your options.
                    a. Checkout a book? (press 1)
                    b. Main Menu (press 2)
                    """;
            System.out.println(availableBooksMenu);
            String userinput = scanner.nextLine();

            switch (userinput) {
                case "1":
                    System.out.println("Which book would you like to check out? (Enter the book ID)");
                    userinput = scanner.nextLine();
                    int id = Integer.parseInt(userinput);

                    System.out.println("What is your name?");
                    String name = scanner.nextLine();

                    books[id - 1].isCheckedOut = true;
                    books[id - 1].checkedOutTo = name;
                    break;
                case "2":
                    break;
                default:
                    System.err.println("Wrong Selection");
            }
        }
    }



    public static void showCheckedoutBooks() {
        System.out.println("None of the books are checked.");

    }
}



