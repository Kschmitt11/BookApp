public interface BookInterface {

    //displays the last six books
    default void lastSixBooks() {
        System.out.println("Last six books: ");
    }

    //returns the number of books per genre
    int booksByGenre(String genre);

    //calculates the total cost of all books
    double getTotalCost();
    static void printActions(){
        //use java textBlock to print the menu options
        String textBlock = """
                ============================================================================================================================
                                            BOOK APPLICATION MENU
                ============================================================================================================================
                0  - List all books                                 6  - Get total number of books by genre  
                1  - Add a new book (Printed or Audio)              7  - Get total cost of all books
                2  - Remove a book by title                         8  - Get average number of pages (PrintedBooks only)
                3  - Display last 6 books added                     9  - Get average length in minutes (AudioBooks only)
                4  - Display last 3 printed books                   10 - Search for a book by title
                5  - Display last 3 audio books                     11 - Exit the application
                ----------------------------------------------------------------------------------------------------------------------------
                Enter a number for the action you'd like to perform: """;


        System.out.print(textBlock + " ");

    }


}
