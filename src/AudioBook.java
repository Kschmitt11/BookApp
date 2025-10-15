import java.util.List;

/**
 * This class handles all interactions with the AudioBook class. This includes computing the total cost of all audio
 * books, finding the average length, and printing the last three audiobooks added.
 */

public class AudioBook extends BookClass{
    private double length;
    private final int COST_PER_MINUTE = 5;

    public AudioBook(String title, String author, String genre, double length) {
        super(title, author, genre);
        this.length = length;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getCOST_PER_MINUTE() {
        return COST_PER_MINUTE;
    }

    public static double averageLength(List<BookClass> allBooks) {
        int count = 0;
        double sum = 0.0;

        for (BookClass book : allBooks) {
            if (book instanceof AudioBook audio) {
                count += 1;
                sum += audio.getLength();
            }

        }
        if (count==0) {
            return 0;
        }
        else {
            double average = (double) sum / count;
            String formattedAverage = String.format("%.2f", average);
            return Double.parseDouble(formattedAverage);
        }
    }


    public void lastThreeBooks(List<BookClass> allBooks) {
        int count = 0;
        for (int i = allBooks.size() - 1; i >= 0 && count < 3; i--) {
            BookClass book = allBooks.get(i);
            if (book instanceof AudioBook) {
                System.out.println(book);
                count++;
            }
        }
    }

    public void computeCostAll(List<BookClass> allBooks) {
        int sum = 0;
        for (BookClass book : allBooks) {
            if (book instanceof AudioBook printed) {
                sum += printed.getCost();
            }
        }

        if (sum==0) {
            System.out.println("No audiobooks found.");
        }
        else {
            System.out.printf("Total cost of all audio books:     $%,.2f", (double) sum);
            System.out.println();
        }
    }


    @Override
    public int getCost() {
        return (int) getLength() * COST_PER_MINUTE;
    }

    @Override
    public String toString() {
        return  super.toString() + " | Length: " + getLength() +
                " | Cost: " + getCost() + " |";

    }
}


