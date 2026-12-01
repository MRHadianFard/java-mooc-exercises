
public class Apartment {

    private int rooms;
    private int squares;
    private int princePerSquare;
    private int price;

    public Apartment(int rooms, int squares, int pricePerSquare) {
        this.rooms = rooms;
        this.squares = squares;
        this.princePerSquare = pricePerSquare;
        this.price = this.squares * this.princePerSquare;
    }
    
    public boolean largerThan(Apartment compared) {
        if (this.squares > compared.squares) {
            return true;
        }
        return false;
    }
    
    public int priceDifference(Apartment compared) {
        int price1 = this.squares * this.princePerSquare;
        int price2 = compared.squares * compared.princePerSquare;
        
        if (price1 > price2) {
            return price1 - price2;
        }
        
        return price2 - price1;
    }
    
    public boolean moreExpensiveThan(Apartment compared) {
        if (this.price > compared.price) {
            return true;
        }
        
        return false;
    }

}
