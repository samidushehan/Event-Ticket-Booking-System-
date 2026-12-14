public class VIP extends Booking{
    private double serviceFee;
    public VIP(String customerName , int quantity , double serviceFee){
        super(customerName , quantity);
        setServiceFee(serviceFee);
    }
    public double getServiceFee(){
        return serviceFee;
    }
    public void setServiceFee(double serviceFee){
        if(serviceFee < 0.0){
            System.out.println("Invalid Entry");
            this.serviceFee = 0.0;
        }else{
            this.serviceFee = serviceFee;
        }
    }

    @Override
    public double calculateCharge() {
        return (getQuantity()*1000.0)+serviceFee;
    }
    @Override
    public String toString(){
        return super.toString()+"Service Fee : "+serviceFee;
    }
}
