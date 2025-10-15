import java.util.List;

/**
 * This class handles all interactions with the PrintedBook class. This includes calculating the average amount of
 * pages from allBooks list (only PrintedBooks), print the last three books instantiated from PrintedBooks, and compute
 * the total cost of all PrintedBooks. This also demonstrates inheritance (extends).
 */

public class PrintedBook extends BookClass{
    //declare & initialize constant variable
    private int pageCount;
    private final int COST_PER_PAGE = 10;

    //constructor
    public PrintedBook(String title, String author, String genre, int pageCount) {
        super(title, author, genre);
        this.pageCount = pageCount;
    }

    //setters and getters
    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public static double averagePages(List<BookClass> allBooks) {
        //computes the average pages in the allBooks list and returns it
        //initialize count and sum
        int count = 0, sum = 0;
        //for loop that iterates through each book in allBooks and checks to see if it is an instance of PrintedBook
        for (BookClass book : allBooks) {
            if (book instanceof PrintedBook printed) {
                //if so, increments count by 1 and stores the pages in the sum variable
                count += 1;
                sum += printed.getPageCount();
            }

        }
        //if there were no instances created by PrintedBook, return 0.
        if (count==0) {
            return 0;
        }
        else {
            //calculate average and return it formatted
            double average = (double) sum / count;
            String formattedAverage = String.format("%.2f", average);
            return Double.parseDouble(formattedAverage);
        }
    }
    public void lastThreeBooks(List<BookClass> allBooks) {
        //returns the last three printed books stored in allBooks
        int count = 0;
        //starts at the back of the list and will only return 3 books
        for (int i = allBooks.size() - 1; i >= 0 && count < 3; i--) {
            BookClass book = allBooks.get(i);
            if (book instanceof PrintedBook) {
                count++;
            }
        }
    }
    public void computeCostAll(List<BookClass> allBooks) {
        //computes the cost of all printed books
        int sum = 0;
        for (BookClass book : allBooks) {
            if (book instanceof PrintedBook printed) {
                sum += printed.getCost();
            }
        }

        if (sum==0) {
            System.out.println("No printed books found.");
        }
        else {
            System.out.printf("Total cost of all printed books:   $%,.2f", (double) sum);
            System.out.println();
        }
    }

    @Override
    public int getCost() {
        return COST_PER_PAGE * pageCount;
    }

    @Override
    public String toString() {
        return  super.toString() + " | Pages: " + getPageCount() +
                " | Cost: " + getCost() + " |";

    }
}
