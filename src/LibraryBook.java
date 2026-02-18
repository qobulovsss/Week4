
public class LibraryBook {
private String bookTitle;
private String author;
private int pages;
public LibraryBook(){
this.author = "Unknown";
this.bookTitle ="Unknown";
this.pages =1;
}
public String getBookTitle(){
return bookTitle;
}
public void setBookTitle(String bookTitle){
this.bookTitle = bookTitle;
}
    public String getAuthor(){
        return author;
    }
    public void setAuthor(String author){
        this.author = author;
    }
public int getPages(){
return pages;
}
public void setPages(int pages){
if(pages > 0){
this.pages =pages;
}
}
public boolean isThick(){
return pages > 500;
}
}
