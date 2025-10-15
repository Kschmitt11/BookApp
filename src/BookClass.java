import java.util.ArrayList;
import java.util.List;

/**
 *  Abstract class that acts as the base of both PrintedBook & AudioBook. It defines common attributes and methods.
 */

public abstract class BookClass implements BookInterface {
    //declare variables
    protected String title, author, genre;
    protected int cost;

    //create array list
    protected static List<BookClass> allBooks = new ArrayList<>();

    //constructor
    public BookClass(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    //setters and getters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public static void addToAllBooks(BookClass book) {
        allBooks.add(book);
    }

    public static List<BookClass> getAllBooks() {
        return allBooks;
    }

    //abstract method getCost
    public abstract int getCost();

    //implement interface methods
    @Override
    public void lastSixBooks() {
        for (int i = allBooks.size()-1; i >= allBooks.size()-6; --i) {
            System.out.println(allBooks.get(i));
        }
    }

    @Override
    //when called, takes user input that is then used to return a number of books
    public int booksByGenre(String genreLookup) {
        int count = 0;
        for (BookClass genre : allBooks) {
            if (genre.getGenre().equalsIgnoreCase(genreLookup)) {
                count++;
            }

        }
        return count;

    }

    @Override
    public double getTotalCost() {
        cost = 0;
        for (int i = 0; i < allBooks.size(); i++) {
            cost += allBooks.get(i).getCost();
        }
        return cost;
    }

    @Override
    public String toString() {
        return "Title: " + getTitle() + " | Author: " + getAuthor() +
                " | Genre: " + getGenre();
    }
}

