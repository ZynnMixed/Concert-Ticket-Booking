public class TicketCounterUnsafe implements ITicketCounter {

    // Shared resource accessed by all customer threads.
    private int availableSeats;

    public TicketCounterUnsafe(int totalSeats) {
        this.availableSeats = totalSeats;
    }

    @Override
    public void bookSeats(String customerName, int requestedSeats) {
        try {
            int seatsRead = availableSeats;
            System.out.println(ConsoleColor.YELLOW +
                    "[READ]    " + pad(customerName) +
                    " sees " + seatsRead + " seats available, wants " + requestedSeats +
                    ConsoleColor.RESET);

            // Race condition area: another thread may change availableSeats during this delay.
            Thread.sleep(300);

            if (seatsRead >= requestedSeats) {
                availableSeats -= requestedSeats;
                System.out.println(ConsoleColor.RED +
                        "[BOOKED]  " + pad(customerName) +
                        " booked " + requestedSeats +
                        " seats. Remaining now: " + availableSeats +
                        ConsoleColor.RESET);
            } else {
                System.out.println(ConsoleColor.RED +
                        "[FAILED]  " + pad(customerName) +
                        " needed " + requestedSeats +
                        " seats, but only read " + seatsRead +
                        ConsoleColor.RESET);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public int getAvailableSeats() {
        return availableSeats;
    }

    private String pad(String name) {
        return String.format("%-10s", name);
    }
}
