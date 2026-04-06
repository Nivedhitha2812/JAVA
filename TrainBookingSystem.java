class TrainTicket {
    int ticketId;
    String passengerName;
    String trainName;
    boolean isBooked = false;

    void bookTicket() {
        if(isBooked == false) {
            isBooked = true;
            System.out.println("Ticket Booked Successfully");
        } else {
            System.out.println("Ticket already booked");
        }
    }

    void cancelTicket() {
        if(isBooked == true) {
            isBooked = false;
            System.out.println("Ticket Cancelled Successfully");
        } else {
            System.out.println("Ticket was not booked");
        }
    }

    void displayTicket() {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Passenger Name: " + passengerName);
        System.out.println("Train Name: " + trainName);
        System.out.println("Booked: " + isBooked);
    }
}

public class TrainBookingSystem {

    public static void main(String[] args) {

        TrainTicket ticket1 = new TrainTicket();

        ticket1.ticketId = 201;
        ticket1.passengerName = "Chlo";
        ticket1.trainName = "Chennai Express";

        ticket1.displayTicket();

        ticket1.bookTicket();

        ticket1.displayTicket();

        ticket1.cancelTicket();

        ticket1.displayTicket();
    }
}