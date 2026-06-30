public interface ITicketCounter {
    void bookSeats(String customerName, int requestedSeats);
    int getAvailableSeats();
}
