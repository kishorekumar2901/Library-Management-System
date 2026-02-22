import java.util.HashMap;
import java.util.Map;

public class Library {
    private Map<Integer,Book> books = new HashMap<>();

    public boolean addBook(Book b){
        if(books.containsKey(b.getBookId())){
            return false;
        }
        books.put(b.getBookId(),b);
        return true;
    }

    public boolean removeBook(int removeId) {
        return books.remove(removeId) != null;
    }

    public Book searchBook(int searchId){
        return books.get(searchId);
    }

    public void displayBooks(){
        if(books.isEmpty()){
            System.out.println("No books in Library");
            return;
        }
        for(Book b:books.values()){
            System.out.println(b);
        }
    }

    public boolean updateBook(int bookId,String bookName, String author){
        Book updateBook=books.get(bookId);
        if(updateBook==null){
            return false;
        }
        else{
            updateBook.setBookName(bookName);
            updateBook.setAuthor(author);
            return true;
        }
    }
}
