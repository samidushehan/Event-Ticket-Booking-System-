import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Booking[] bookings = new Booking[10];
        bookings[0] = new RegularBooking("Nimal", 3);
        bookings[1] = new VIP("Kamal", 2, 300);

        int count = 2;

        boolean running = true;

        while (running) {

            //Booking booking = new Booking("Nimal",3);

            System.out.println("A : Display bookings");
            System.out.println("B : Search booking");
            System.out.println("C : Discount quotation");
            System.out.println("D : Booking report");
            System.out.println("E : Exit");

            System.out.println("Enter your Option :> ");
            String letter = input.next();

            switch (letter) {
                case "A":
                    for (int i = 0; i < count; i++) {
                        System.out.println(bookings[i]);
                        System.out.println(bookings[i].calculateCharge());
                    }
                    break;
                case "B":

                    System.out.print("Enter Booking ID: ");
                    int Id = input.nextInt();

                    boolean Found = false;

                    for (int i = 0; i < count; i++) {

                        if (bookings[i].getBookingId() == Id) {

                            System.out.println(bookings[i]);

                            System.out.println("Charge: Rs. " +
                                    bookings[i].calculateCharge());

                            Found = true;
                            break;
                        }
                    }

                    if (!Found) {
                        System.out.println("Booking ID not found!");
                    }

                    break;
                case "C":
                    System.out.print("Enter Booking ID: ");
                    int id = input.nextInt();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {

                        if (bookings[i].getBookingId() == id) {

                            System.out.print("Enter Discount Percentage: ");
                            double discount = input.nextDouble();

                            double charge = bookings[i].calculateCharge(discount);

                            System.out.println("Original Charge: Rs. " +
                                    bookings[i].calculateCharge());

                            System.out.println("Discounted Charge: Rs. " + charge);

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Booking ID not found!");
                    }

                    break;
                case "D":

                    double total = 0;

                    for (int i = 0; i < count; i++) {

                        total += bookings[i].calculateCharge();

                    }

                    System.out.println("Total Bookings: " +
                            Booking.getTotalBookings());

                    System.out.println("Total Original Charges: Rs. " + total);

                    break;

                case "E":
                    System.out.println("Thank You!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}