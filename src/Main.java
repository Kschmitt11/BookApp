import java.util.*;
import java.text.NumberFormat;

public class Main {
    public static void main(String[] args) {
        //Create scanner object
        Scanner keyboard = new Scanner(System.in);
        //Create FileManager object
        FileManager fm = new FileManager(); //encapsulation: file manager will handle all file operations


        //load all books on startup
        fm.read();

        boolean flag = true;

        while (flag) {
            BookInterface.printActions();
            try {
                int choice = keyboard.nextInt();
                keyboard.nextLine(); //consume line

                switch (choice) {
                    case 0:
                        //Prints all books by calling the file manager printBooks method
                        //polymorphism: filemanager works with a list from BookClass, which can be printed or audio
                        fm.printBooks();
                        break;
                    case 1:
                        //Create a loop so if user has an invalid input, they get prompted again instead of being
                        //booted back to the main menu
                        while (true) {
                            System.out.println("Would you like to add a printed book or audio? Type 1 for printed," +
                                    " 2 for audio.");
                            int choiceOfBook;

                            try {
                                //try method that will make sure the input is an integer
                                choiceOfBook = keyboard.nextInt();
                                //consumes line after input
                                keyboard.nextLine();

                                //if statement that makes sure input stays between 1 and 2
                                if (choiceOfBook < 1 || choiceOfBook > 2) {
                                    System.out.println("Please enter a number between 1 and 2.");
                                    continue;
                                }

                                System.out.println("What is the title?");
                                String title = keyboard.nextLine();
                                System.out.println("Who is the author?");
                                String author = keyboard.nextLine();

                                //makes sure the title doesn't already exist on the list to avoid duplication
                                if (isDuplicate(title, author)) {
                                    break;
                                }

                                System.out.println("What is the genre?");
                                String genre = keyboard.nextLine();

                                //calls the appropriate subclass depending on integer input
                                if (choiceOfBook == 1) {
                                    System.out.println("How many pages are in \"" + title +"\"?");
                                    int pages = keyboard.nextInt();
                                    //encapsulation: printedbook hides its data and shows only necessary behavior
                                    //through methods
                                    //inheritance: printedbook is a subclass of BookClass
                                    PrintedBook book = new PrintedBook(title, author, genre, pages);
                                    //Adds printed book to list
                                    BookClass.addToAllBooks(book);
                                    //Adds printed book to .txt file
                                    fm.append(book);
                                    System.out.println("Book added successfully!");
                                    break;
                                } else {
                                    System.out.println("What is the duration (in minutes)?");
                                    double dur = keyboard.nextDouble();

                                    //inheritance: audiobook extends bookclass
                                    AudioBook aud = new AudioBook(title, author, genre, dur);

                                    //Adds audiobook to list
                                    BookClass.addToAllBooks(aud);
                                    //Add audiobook to .txt file
                                    fm.append(aud);

                                    System.out.println("Book added successfully!");
                                    break;
                                }

                            } catch (InputMismatchException e) {
                                System.out.println("Please input a number.");
                                keyboard.nextLine();
                            }
                        }

                        break;

                    case 2:
                        System.out.println("What book would you like to remove?");
                        String titleRemoval = keyboard.nextLine();

                        //Calls file manager removeBookByTitle method to remove title provided by user
                        fm.removeBookByTitle(titleRemoval);

                        break;

                    case 3:
                        //check if book list is not empty
                        if (!BookClass.getAllBooks().isEmpty()) {
                            //get last 6 books that also ensures a negative index isn't returned by using the Math.max
                            //method
                            List<BookClass> lastSixBooks = BookClass.getAllBooks().subList(Math.max(
                                    BookClass.getAllBooks().size() - 6, 0), BookClass.getAllBooks().size());


                            //iterate over list and display last six
                            System.out.println("Last six books:");
                            for (BookClass book : lastSixBooks) {
                                System.out.println(book);
                            }
                        } else {
                            System.out.println("No books available.");
                        }
                        break;
                    case 4:
                        //check if book list is not empty
                        if (!BookClass.getAllBooks().isEmpty()) {
                            //create temporary list
                            List<PrintedBook> lastThreePrintedBooks = new ArrayList<>();

                            for (BookClass book : BookClass.getAllBooks()) {
                                if (book instanceof PrintedBook) {
                                    lastThreePrintedBooks.add((PrintedBook) book);
                                }
                            }

                            int startIndex = Math.max(lastThreePrintedBooks.size() - 3, 0);
                            List<PrintedBook> lastThree = lastThreePrintedBooks.subList(startIndex, lastThreePrintedBooks.size());

                            System.out.println("Last three printed books: ");
                            for (PrintedBook printedbook : lastThree) {
                                System.out.println(printedbook);
                            }
                        }
                        break;

                    case 5:
                        //check if book list is not empty
                        if (!BookClass.getAllBooks().isEmpty()) {
                            //create temporary list
                            List<AudioBook> lastThreeAudioBooks = new ArrayList<>();

                            for (BookClass book : BookClass.getAllBooks()) {
                                if (book instanceof AudioBook) {
                                    lastThreeAudioBooks.add((AudioBook) book);
                                }
                            }

                            int startIndex = Math.max(lastThreeAudioBooks.size() - 3, 0);
                            List<AudioBook> lastThree = lastThreeAudioBooks.subList(startIndex, lastThreeAudioBooks.size());

                            System.out.println("Last three audiobooks: ");
                            for (AudioBook audioBook : lastThree) {
                                System.out.println(audioBook);
                            }
                        }
                        break;


                    case 6:
                        System.out.println("What genre would you like to query? ");
                        String genreLookup = keyboard.nextLine();
                        //Create temporary object in order to call booksByGenre search. Also demonstrates polymorphism.
                        BookClass bc = new PrintedBook("Temp", "Temp", "Temp", 0);
                        //Return a number to user
                        int count = bc.booksByGenre(genreLookup);
                        System.out.println(count + " " + genreLookup + " books found.");
                        //Remove temporary object
                        BookClass.getAllBooks().remove(bc);
                        break;


                    case 7:
                        //Create temporary object in order to call getTotalCost method
                        BookClass bc1 = new PrintedBook("Temp1", "Temp", "Temp", 0);
                        PrintedBook pb1 = new PrintedBook("Temp2", "Temp", "Temp", 0);
                        AudioBook ab1 = new AudioBook("Temp3", "Temp", "Temp", 0);
                        //Create a formatter to return it as a currency ($x,xxx.00)
                        NumberFormat formatter = NumberFormat.getCurrencyInstance();

                        //polymorphism: computeCostAll is calculated differently depending on the subclass
                        pb1.computeCostAll(BookClass.getAllBooks());
                        ab1.computeCostAll(BookClass.getAllBooks());
                        System.out.println("\nTotal Cost:                        "
                                + formatter.format(bc1.getTotalCost()));
                        //Remove temporary objects so they do not get saved into .txt file
                        BookClass.getAllBooks().remove(bc1);
                        BookClass.getAllBooks().remove(pb1);
                        BookClass.getAllBooks().remove(ab1);

                        break;
                    case 8:
                        //Returns average page count of printed books. Makes sure the average is greater than zero.
                        double avgPageLength = PrintedBook.averagePages(BookClass.getAllBooks());
                        if (avgPageLength > 0) {
                            System.out.println("Average page count of printed books: " + avgPageLength + " pages");
                        }
                        else {
                            System.out.println("No printed books found.");
                        }
                        break;
                    case 9:
                        //Returns average length of audiobooks. Makes sure the average is greater than zero.
                        double avg = AudioBook.averageLength(BookClass.getAllBooks());
                        if (avg > 0) {
                            System.out.println("Average length of audiobooks: " + avg + " minutes.");
                        } else {
                            System.out.println("No audiobooks found.");
                        }

                        break;
//                    case 10:
//                        //If statement that clears the current List and loads all books from the .txt file.
//                        if (file.exists()) {
//                            books.clear();
//                            fm.read(books);
//                            System.out.println("Books loaded from file.");
//                        } else {
//                            System.out.println("No save file found.");
//                        }
//                        break;
                    case 10:
                        //Simple title search. Prompt user for input and then call the findBookByTitle method in
                        //file manager
                        System.out.println("Please type the title of the book you are looking for:");
                        String titleLookup = keyboard.nextLine();

                        fm.findBookByTitle(titleLookup);
                        break;
                    case 11:
                        //Exits application
                        System.out.println("Thanks for using our Book App!");
                        keyboard.close();
                        System.exit(0);
                        break;

                }

            } catch (InputMismatchException e) {
                System.out.println("Please input a valid number.");
                keyboard.nextLine(); //consume the invalid input
                continue;
            }



            //prompt user if they'd like to continue
            System.out.println("Would you like to continue? 'y' for yes, 'n' for no");
            String repeat = keyboard.next();
            if (!repeat.equalsIgnoreCase("Y")) {
                System.out.println("Thank you for using our book application. Goodbye!");
                return;
                }

        }

    }

    public static boolean isDuplicate(String title, String author) {
        //method that checks to see if title being added by user is a duplicate. uses author as well in case title
        //is the same.
        for (BookClass book : BookClass.getAllBooks()) {
            if (book.getTitle().equalsIgnoreCase(title) &&
                    book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println("A book with that name already exists!");
                return true;
            }

        }
        //returns false if no title & author match is found
        return false;
    }
}



