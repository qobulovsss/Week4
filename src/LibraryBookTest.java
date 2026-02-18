
public class LibraryBookTest {
public static void main(String[] args){
LibraryBook book1 = new LibraryBook();
book1.setBookTitle("The Great Gatsby");
book1.setAuthor("F. Scott Fitzgerald");
book1.setPages(180);
System.out.println("Book1:");
    System.out.println("Title: " +book1.getBookTitle());
    System.out.println("Author: " +book1.getAuthor());
    System.out.println("Pages: " +book1.getPages());
    System.out.println("Is thick: " +book1.isThick());

    LibraryBook book2 = new LibraryBook();
    book1.setBookTitle("War and peace");
    book1.setAuthor("Lev Tolstoy");
    System.out.println("Book2(before invalid attempt): ");
    System.out.println("Pages: " +book2.getPages());
    book1.setPages(-50);
    System.out.println("Book2(after invalid attempt): ");
    System.out.println("Pages: " +book2.getPages());
    System.out.println("Is thick: " +book2.isThick());
}
}
