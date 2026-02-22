import java.util.Scanner;

public class Library_Menu {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            Library lib = new Library();
            System.out.println(" Welcome to Library Management System ");
            while (true) {
                System.out.println("""
                        1. Add Book\s
                        2. Remove Book\s
                        3. Search Book\s
                        4. Display All Books \s
                        5. Update Book\s
                        6. Exit""");
                System.out.print("Enter Operation: ");
                int operation;
                try {
                    operation = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Only numbers are allowed");
                    continue;
                }
                switch (operation) {
                    case 1:
                        handleAddBook(sc, lib);
                        break;

                    case 2:
                        handleRemoveBook(sc, lib);
                        break;

                    case 3:
                        handleSearchBook(sc, lib);
                        break;

                    case 4:
                        lib.displayBooks();
                        break;

                    case 5:
                        handleUpdateBook(sc, lib);
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Wrong entry..");

                }
            }
        }
    }

    public static void handleAddBook(Scanner sc, Library lib){
        int bookId;
        String bookName;
        String author;
        try{
            System.out.println("Enter Book ID: ");
            bookId = Integer.parseInt(sc.nextLine());
            System.out.println("Enter Book Name: ");
            bookName = sc.nextLine();
            System.out.println("Enter Author Name: ");
            author = sc.nextLine();
        }
        catch(NumberFormatException e){
            System.out.println("Only numbers are allowed...");;
            return;
        }
        Book newBook;
        boolean addedStatus;
        try {
            newBook = new Book(bookId, bookName, author);
            addedStatus=lib.addBook(newBook);
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
            return;
        }
        if(addedStatus){
            System.out.println("Book "+bookId+" added successfully..");
        }
        else{
            System.out.println("Book already exists: "+bookId);
        }
    }

    public static void handleRemoveBook(Scanner sc,Library lib){
        int removeId;
        try{
            System.out.println("Enter Book ID to remove: ");
            removeId = Integer.parseInt(sc.nextLine());
        }
        catch(NumberFormatException e){
            System.out.println("Only numbers are allowed..");
            return;
        }
        if(lib.removeBook(removeId)){
            System.out.println("Book removed successfully..");
        }
        else{
            System.out.println("Book not present with ID: "+removeId);
        }
    }

    public static void handleSearchBook(Scanner sc, Library lib){
        int searchId;
        try{
            System.out.println("Enter Book ID to search: ");
            searchId=Integer.parseInt(sc.nextLine());
        }
        catch(NumberFormatException e){
            System.out.println("Only numbers are allowed...");
            return;
        }
        Book bookObj = lib.searchBook(searchId);
        if(bookObj!=null){
            System.out.println(bookObj);
        }
        else{
            System.out.println("Book not found with ID: "+searchId);
        }
    }

    public static void handleUpdateBook(Scanner sc,Library lib){
        int newBookId;
        String newBookName;
        String newAuthor;
        try{
            System.out.println("Enter Book ID: ");
            newBookId = Integer.parseInt(sc.nextLine());
            System.out.println("Enter Book Name: ");
            newBookName = sc.nextLine();
            System.out.println("Enter Author Name: ");
            newAuthor = sc.nextLine();
        }
        catch(NumberFormatException e){
            System.out.println("Only numbers are allowed...");
            return;
        }
        boolean result=lib.updateBook(newBookId,newBookName,newAuthor);
        if(result){
            System.out.println("Book Updated Successfully");
        }
        else{
            System.out.println("Book Not found");
        }
    }
}
