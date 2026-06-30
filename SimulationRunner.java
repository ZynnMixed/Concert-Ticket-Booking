public class SimulationRunner {

    private static final int INITIAL_SEATS = 10;
    private static final int EXPECTED_SAFE_FINAL_SEATS = 2;
    private static final int TOTAL_REQUESTED_SEATS = 14;

    private int unsafeFinalSeats;
    private int safeFinalSeats;

    public void run(boolean runUnsafe, boolean runSafe) throws InterruptedException {
        printWelcome();
        printPredictionQuestion();

        if (runUnsafe) {
            unsafeFinalSeats = runSimulation(false);
            explainRaceCondition();
        }

        if (runSafe) {
            safeFinalSeats = runSimulation(true);
        }

        if (runUnsafe && runSafe) {
            printComparison();
        }

        printEnd(runUnsafe, runSafe);
    }

    private int runSimulation(boolean useMutex) throws InterruptedException {
        printRoundHeader(useMutex);

        ITicketCounter counter = useMutex
                ? new TicketCounter(INITIAL_SEATS)
                : new TicketCounterUnsafe(INITIAL_SEATS);

        BookingCustomer[] customers = createCustomers(counter);
        printSeatDisplay();

        for (BookingCustomer customer : customers) {
            customer.start();
            if (useMutex) {
                Thread.sleep(80);
            }
        }

        for (BookingCustomer customer : customers) {
            customer.join();
        }

        int finalSeats = counter.getAvailableSeats();
        printIntegrityCheck(finalSeats, useMutex);
        return finalSeats;
    }

    private BookingCustomer[] createCustomers(ITicketCounter counter) {
        return new BookingCustomer[] {
                new BookingCustomer("Alice", 4, counter),
                new BookingCustomer("Bob", 4, counter),
                new BookingCustomer("Charlie", 3, counter),
                new BookingCustomer("Diana", 3, counter)
        };
    }

    private void printWelcome() throws InterruptedException {
        System.out.println(ConsoleColor.YELLOW_BOLD);
        System.out.println("==============================================");
        System.out.println(" CSC520 PROCESS SYNCHRONIZATION DEMO");
        System.out.println(" Concert Ticket Booking");
        System.out.println("==============================================");
        System.out.println(ConsoleColor.RESET);
        Thread.sleep(1000);
    }

    private void printPredictionQuestion() {
        System.out.println("Prediction:");
        System.out.println("Initial seats: 10");
        System.out.println("Alice wants 4, Bob wants 4, Charlie wants 3, Diana wants 3");
        System.out.println("Question: What can go wrong if all customers book at the same time?\n");
    }

    private void printRoundHeader(boolean useMutex) {
        if (useMutex) {
            System.out.println(ConsoleColor.GREEN_BOLD);
            System.out.println("Simulation 2 - With Mutex Lock");
            System.out.println(ConsoleColor.RESET + "ReentrantLock protects the critical section.\n");
        } else {
            System.out.println(ConsoleColor.RED_BOLD);
            System.out.println("Simulation 1 - Without Synchronization");
            System.out.println(ConsoleColor.RESET + "No mutex is used. Threads can overlap while booking.\n");
        }
    }

    private void printSeatDisplay() {
        System.out.print("Starting seats: ");
        for (int i = 0; i < INITIAL_SEATS; i++) {
            System.out.print(ConsoleColor.GREEN + "[#]" + ConsoleColor.RESET);
        }
        System.out.println(" (" + INITIAL_SEATS + " available)\n");
    }

    private void explainRaceCondition() {
        System.out.println(ConsoleColor.YELLOW_BOLD + "Race condition explanation:" + ConsoleColor.RESET);
        System.out.println("Several threads read the same shared seat value before any one finishes updating it.");
        System.out.println("Because the check and update are not protected, the program can approve too many seats.\n");
    }

    private void printIntegrityCheck(int finalSeats, boolean useMutex) {
        System.out.println();
        System.out.println("Final seats: " + finalSeats);
        if (useMutex && finalSeats == EXPECTED_SAFE_FINAL_SEATS) {
            System.out.println(ConsoleColor.GREEN +
                    "Integrity check: PASS - safe result matches expected final seats = 2" +
                    ConsoleColor.RESET + "\n");
        } else if (!useMutex) {
            System.out.println(ConsoleColor.RED +
                    "Integrity check: FAIL - unsafe run approved " + TOTAL_REQUESTED_SEATS +
                    " requested seats for only " + INITIAL_SEATS + " starting seats" +
                    ConsoleColor.RESET + "\n");
            System.out.println("Unsafe final count is unreliable because the seat updates also raced.\n");
        } else {
            System.out.println(ConsoleColor.RED +
                    "Integrity check: FAIL - result does not match the safe expected outcome" +
                    ConsoleColor.RESET + "\n");
        }
    }

    private void printComparison() {
        System.out.println(ConsoleColor.YELLOW_BOLD + "Integrity Check Comparison" + ConsoleColor.RESET);
        System.out.println("Without synchronization final seats: " + unsafeFinalSeats);
        System.out.println("With mutex lock final seats        : " + safeFinalSeats);
        System.out.println("Expected safe final seats          : " + EXPECTED_SAFE_FINAL_SEATS + "\n");
    }

    private void printEnd(boolean runUnsafe, boolean runSafe) {
        if (runUnsafe && runSafe) {
            System.out.println("End of demo: mutex lock gives mutual exclusion and keeps shared data consistent.");
        } else if (runSafe) {
            System.out.println("End of safe demo: mutex lock keeps shared seat data consistent.");
        } else {
            System.out.println("End of unsafe demo: overbooking shows why synchronization is needed.");
        }
    }
}
