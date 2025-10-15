import java.io.*;
import java.util.List;
/**
 * This class is designed to handle all file management related to books. It handles all reading, writing, and appending.
 * It also covers searching for titles and removing books from the list.
 */

public class FileManager {

    public void write(BookClass book) {
        writeToFile(book, false);
    }

    public void append(BookClass book) {

        writeToFile(book, true);
    }

    public void read() {
        //read from file.txt and create line string
        try (BufferedReader reader = new BufferedReader(new FileReader("file.txt"))) {
            String line;
            //while the line is not null, split all parts of the
            while ((line = reader.readLine()) != null) {
                //split up list and use "|" as the delimiter
                String[] parts = line.split("\\|");
                String title = parts[0].trim();
                String author = parts[1].trim();
                String genre = parts[2].trim();
                String pages = parts[3].trim();
                String duration = parts[4].trim();

                //declares book that holds the constructed book object
                BookClass book;
                //if pages is not "N/A", It's a PrintedBook
                if (!pages.equalsIgnoreCase("N/A")) {
                    try {
                        int pageCount = Integer.parseInt(pages.trim());
                        book = new PrintedBook(title, author, genre, pageCount);
                        //adds to global list
                        BookClass.addToAllBooks(book);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number for pages: " + pages);
                    }
                    } else {
                    //Otherwise it's an AudioBook
                            try {
                                double length = Double.parseDouble(duration);
                                book = new AudioBook(title, author, genre, length);
                                //adds to global list
                                BookClass.addToAllBooks(book);
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid number for length: " + duration);
                            }
                        }
                    }

        } catch (IOException e) {
            System.out.println("File does not exist.");
        }
    }

    public void printBooks() {
        //Iterate through allBooks and prints each book's details
        for (BookClass book : BookClass.getAllBooks()) {
            System.out.println(book);
        }
    }


    public void writeToFile(BookClass book, boolean append) {
        //Helper method that writes or appends a book to "file.txt" based on the append flag
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("file.txt", append))) {

            //string concatenation
            String line = book.getTitle() + " | "
                    + book.getAuthor() + " | "
                    + book.getGenre() + " | ";

            //Check if the book is from Printed/AudioBook, in which case it will appropriately handle pagecount vs length
            if (book instanceof PrintedBook) {
                line += ((PrintedBook) book).getPageCount() + " | N/A ";
            } else if (book instanceof AudioBook) {
                line += (" N/A |" + ((AudioBook) book).getLength());
            }

            //append the cost of the book
            line += " | " + book.getCost();

            //write into "file.txt" the line
            writer.write(line);

            //Creates new line for formatting
            writer.newLine();

            //catch input output exceptions
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    public void findBookByTitle(String titleSearch) {
        //Search through each book within AllBooks where the title matches the user input.
        //Improved accuracy by removing case
        boolean found = false;

        for (BookClass book : BookClass.getAllBooks()) {
            if (book.getTitle().toLowerCase().contains(titleSearch.toLowerCase())) {
                System.out.println(book);
                found = true;

                }
        }
        if (!found) {
            System.out.println("Book not found.");
        }
    }
    public void removeBookByTitle(String titleToRemove) {
        //Create a temporary file to store updated contents of "file.txt" after removing specified title.
        String tempFile = "temp.txt";
        File oldFile = new File("file.txt");
        File newFile = new File(tempFile);

        try (BufferedReader reader = new BufferedReader(new FileReader(oldFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(newFile))) {
            //Create a currentLine variable that will act as our while loop condition
            String currentLine;
            //Found boolean defaults to false unless found in our protected ArrayList. If found, found will be marked
            //true.
            boolean found = false;

            //while loop will read each line until the line is null
            while ((currentLine = reader.readLine()) != null) {
                //split each line into parts where there is a separator
                String[] parts = currentLine.split(" \\| ");
                String title = parts[0];
                //Makes sure the title can be found no matter what case is used and remove it.
                //Set boolean to true and remove from allBooks.
                if (title.equalsIgnoreCase(titleToRemove)) {
                    found = true;
                    //for each book in allBooks, check if book.getTitle() equals titleToRemove (ignoring case)
                    BookClass.allBooks.removeIf(book -> book.getTitle().equalsIgnoreCase(titleToRemove));
                    continue;
                }

                //write the line into the temp (new) file
                writer.write(currentLine);
                //create new line for formatting
                writer.newLine();
            }

            //if the book title is not found, give explanation to user. Otherwise, show result.
            if (!found) {
                System.out.println("Book not found.");
                }
            else {
                System.out.println("The book title, \"" + titleToRemove + "\", has been removed.");
            }
        } catch (IOException e) {
            System.out.println("Invalid input. PLease try again.");
        }

        //File cleanup after the book is removed. Check if oldFile exists and delete. Rename new file to old file.
        //This makes sure file.txt always exists otherwise it would break the program.
        if (oldFile.exists()) {
            if (oldFile.delete()) {
                //leaving blank but used this for testing purposes
                System.out.println();
            }
            else {
                System.out.println();
            }
        }
        if (newFile.exists()) {
            if (newFile.renameTo(oldFile)) {
                System.out.println();
            }
            else {
                System.out.println();
            }
        }
    }


}