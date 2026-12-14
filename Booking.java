public class Booking {
    private final int bookingId;
    private String customerName;
    private int quantity;

    private static int totalBookings = 0;

    public Booking(String customerName, int quantity) {

        totalBookings++;

        this.bookingId = 1000 + totalBookings;

        setCustomerName(customerName);
        setQuantity(quantity);
    }

    public static int getTotalBookings() {
        return totalBookings;
    }
    public int getBookingId() {
        return bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getQuantity() {
        return quantity;
    }
    public void setCustomerName(String customerName) {

        if (customerName == null || customerName.isBlank()) {

            System.out.println("Warning: Invalid Entry!");

            this.customerName = "Unknown Customer";

        } else {

            this.customerName = customerName;
        }
    }
    public void setQuantity(int quantity) {

        if (quantity < 1 || quantity > 10) {

            System.out.println("Warning: Invalid Entry!");

            this.quantity = 1;

        } else {

            this.quantity = quantity;
        }
    }

    public double calculateCharge() {
        return 0;
    }

    @Override
    public String toString() {

        return "Booking ID: " + bookingId +
                "\nCustomer Name: " + customerName +
                "\nQuantity: " + quantity;
    }
    public double calculateCharge(double discountPercent) {

        double originalCharge = calculateCharge();

        if (discountPercent >= 0 && discountPercent <= 20) {

            return originalCharge -
                    (originalCharge * discountPercent / 100.0);
        }

        return originalCharge;
    }
}
