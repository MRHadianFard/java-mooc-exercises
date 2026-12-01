
public class Book {

    private String name;
    private int publicationYear;

    public Book(String name, int publicationYear) {
        this.name = name;
        this.publicationYear = publicationYear;
    }

    public String getName() {
        return name;
    }

    public int getPublicationYear() {
        return publicationYear;
    }
    
    public boolean equals(Object book) {
        if (this == book) {
            return true;
        }
        
        if (!(book instanceof Book)) {
            return false;
        }
        
        Book bookBook = (Book) book;
        
        if (this.name.equals(bookBook.name) && this.publicationYear == bookBook.publicationYear) {
            return true;
        }
        
        return false;
    }

}
