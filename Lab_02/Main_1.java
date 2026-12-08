/* Working with java objects and classes */
class Book{
    String title = "Clean Code";
    String author = "Robert C.Martin";
    int pages = 464;
    public
    void display(){
        System.out.println(title + "\n" + author + "\n" + pages);
    }
}

public class Main_1{
    public static void main(String[] args){
        Book book = new Book();
        book.display();
    }
}
