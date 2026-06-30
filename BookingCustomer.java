public class BookingCustomer extends Thread {

    private final String customerName;
    private final int requestedSeats;
    private final ITicketCounter counter;

    public BookingCustomer(String customerName, int requestedSeats, ITicketCounter counter) {
        this.customerName = customerName;
        this.requestedSeats = requestedSeats;
        this.counter = counter;
    }

    @Override
    public void run() {
        System.out.println(ConsoleColor.CYAN +
                "[BookingCustomer]   " + String.format("%-10s", customerName) +
                " requests " + requestedSeats + " seats" +
                ConsoleColor.RESET);

        counter.bookSeats(customerName, requestedSeats);
    }
}
