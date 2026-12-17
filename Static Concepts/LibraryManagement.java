package Static;
class LibraryItem{
    int id;
    String title;
    int year;
 LibraryItem(int id,String title,int year){
    this.id = id;
    this.title = title;
    this.year = year;
}



}

class Book extends LibraryItem{
    String author;
    int pages;
    Book(int id,String title,int year,String author,int pages){
        super(id,title,year);
        this.author = author;
        this.pages =pages;

    }
}

class ReferanceBook extends Book{
    int edition;
    boolean isRestricted;
    ReferanceBook(int id,String title,int year,String author,int pages,int edition,boolean isRestricted){
    super(id,title,year,author,pages);
    this.edition = edition;
    this.isRestricted = isRestricted;
    }


}

class Magazine extends LibraryItem{


}



public class LibraryManagement {
    public static void main(String[] args){



    }
}
