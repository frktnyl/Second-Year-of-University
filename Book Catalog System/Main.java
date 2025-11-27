import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("-- Please Enter the Information's --");
        System.out.println("Enter the name of author: ");
        String name = input.nextLine();
        System.out.println("Enter the surname of author: ");
        String surname = input.nextLine();
        System.out.println("Enter the birth date of author: ");
        int birthYear = input.nextInt();

        Author author = new Author(name, surname, birthYear);

        System.out.println("Enter the number of author's books: ");
        int numberOfBooks = input.nextInt();
        input.nextLine();

        ArrayList<Book> bookList = new ArrayList<>();

        for (int x = 1; x <= numberOfBooks; x++) {
            System.out.println("Enter the title of " + x + ". book: ");
            String title = input.nextLine();
            System.out.println("Enter the price(TL) of " + x + ". book: ");
            double price = input.nextDouble();
            input.nextLine();
            Book book = new Book(title, price);
            bookList.add(book);
        }

        input.close();

        System.out.println();
        author.printAuthorInfos();
        System.out.println();

        System.out.println("Author's Books: \n");
        for (Book book : bookList) {
            book.printBookDetails();
        }
    }
}