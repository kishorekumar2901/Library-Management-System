public class Book {
    private final int bookId;
    private String bookName;
    private String author;

    public Book(int bookId,String bookName, String author){
        if(bookId<=0){
            throw new IllegalArgumentException("Book Id Must be Positive...");
        }
        this.bookId=bookId;
        this.bookName=bookName;
        this.author=author;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName){
        this.bookName=bookName;
    }

    public void setAuthor(String author) {
        this.author=author;
    }

    @Override
    public String toString(){
        return "Book Id: "+bookId+", Book Name: "+bookName+", Author: "+author;
    }
}
