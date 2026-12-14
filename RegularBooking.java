public class RegularBooking extends Booking{
    public RegularBooking(String customerName , int quantity){
        super(customerName , quantity);
    }
    public RegularBooking(){
        this("Walk in Customer",1);
    }
    @Override
    public double calculateCharge(){
        return getQuantity() * 500.0;
    }
}
