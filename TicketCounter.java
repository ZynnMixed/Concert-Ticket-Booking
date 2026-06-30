import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TicketCounter implements ITicketCounter {

    // Shared resource protected by the mutex.
    private int availableSeats;
    private final Lock mutex = new ReentrantLock(true);

    public TicketCounter(int totalSeats) {
        this.availableSeats = totalSeats;
    }

    @Override
    public void bookSeats(String customerName, int requestedSeats) {
        System.out.println(ConsoleColor.YELLOW +
                "[WAIT]    " + pad(customerName) + " waiting for mutex" +
                ConsoleColor.RESET);

        mutex.lock(); // Mutex acquire: only one customer enters the critical section.
        try {
            // Critical section: read, decision, and update happen together.
            int seatsRead = availableSeats;
            System.out.println(ConsoleColor.YELLOW +
                    "[READ]    " + pad(customerName) +
                    " sees " + seatsRead + " seats available, wants " + requestedSeats +
                    ConsoleColor.RESET);

            Thread.sleep(300);

            if (seatsRead >= requestedSeats) {
                availableSeats -= requestedSeats;
                System.out.println(ConsoleColor.GREEN +
                        "[BOOKED]  " + pad(customerName) +
                        " booked " + requestedSeats +
                        " seats. Remaining now: " + availableSeats +
                        ConsoleColor.RESET);
            } else {
                System.out.println(ConsoleColor.RED +
                        "[FAILED]  " + pad(customerName) +
                        " needed " + requestedSeats +
                        " seats, but only " + seatsRead + " available" +
                        ConsoleColor.RESET);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            mutex.unlock(); // Mutex release: next waiting customer may enter.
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
