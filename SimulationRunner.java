import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SimulationRunner {

    private static final int INITIAL_SEATS = 10;
    private static final int EXPECTED_SAFE_FINAL_SEATS = 2;
    private static final int TOTAL_REQUESTED_SEATS = 14;

    private int unsafeFinalSeats;
    private int safeFinalSeats;
    private final BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

    public void run(boolean runUnsafe, boolean runSafe, boolean guidedMode) throws InterruptedException, IOException {
        printWelcome();

        printPredictionQuestion(guidedMode);
        pause(guidedMode, "Press ENTER when everyone is ready...");

        if (runUnsafe) {
            if (guidedMode) {
                // Presenter note: customers represent concurrent processes in the OS concept.
                System.out.println("Four customers attempt to book tickets at almost the same time.\n");
            }
            unsafeFinalSeats = runSimulation(false, guidedMode);
            pause(guidedMode, "Press ENTER to investigate why this happened...");
            explainRaceCondition(guidedMode);
        }

        if (runSafe) {
            printSecondChallenge(guidedMode);
            pause(guidedMode, "Press ENTER to apply the mutex lock...");
            safeFinalSeats = runSimulation(true, guidedMode);
        }

        if (runUnsafe && runSafe) {
            pause(guidedMode, "Press ENTER to compare both results...");
            printComparison(guidedMode);
        }

        printEnd(runUnsafe, runSafe);
    }

    private int runSimulation(boolean useMutex, boolean guidedMode) throws InterruptedException {
        printRoundHeader(useMutex, guidedMode);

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
        printIntegrityCheck(finalSeats, useMutex, guidedMode);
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

    private void printPredictionQuestion(boolean guidedMode) {
        // Presenter note: ask for the logical outcome before revealing concurrency problems.
        if (guidedMode) {
            printActTitle("Act 1 - The Prediction");
        } else {
            System.out.println(ConsoleColor.YELLOW_BOLD + "Prediction:" + ConsoleColor.RESET);
        }
        System.out.println("A concert has 10 seats.");
        System.out.println();
        System.out.println("Booking Requests");
        System.out.println();
        System.out.println("Alice      4 seats");
        System.out.println("Bob        4 seats");
        System.out.println("Charlie    3 seats");
        System.out.println("Diana      3 seats");
        System.out.println();
        System.out.println("Which outcome SHOULD happen?");
        System.out.println();
        System.out.println("A. Alice and Bob succeed.");
        System.out.println("   Charlie and Diana are rejected.");
        System.out.println();
        System.out.println("B. All four customers succeed.");
        System.out.println();
        System.out.println("C. No customer succeeds.");
        System.out.println();
        System.out.println("Take a few seconds to choose your answer.");
        System.out.println();
    }

    private void printSecondChallenge(boolean guidedMode) {
        if (!guidedMode) {
            return;
        }

        // Presenter note: introduce mutex lock as the OS solution before Simulation 2.
        printActTitle("Act 4 - The Solution");
        System.out.println("Now we run the same booking attempt again.");
        System.out.println();
        System.out.println("This time, the system uses a mutex lock.");
        System.out.println();
        System.out.println("What do you think will happen?");
        System.out.println();
        System.out.println("A. The same overbooking problem happens again.");
        System.out.println();
        System.out.println("B. Alice and Bob succeed.");
        System.out.println("   Charlie and Diana are rejected.");
        System.out.println();
        System.out.println("C. All four customers fail because processes must wait.");
        System.out.println();
        System.out.println("Take a few seconds to choose your answer.");
        System.out.println();
    }

    private void printRoundHeader(boolean useMutex, boolean guidedMode) {
        if (guidedMode && !useMutex) {
            printActTitle("Act 2 - The Mystery");
        } else if (guidedMode) {
            System.out.println(ConsoleColor.GREEN_BOLD);
            System.out.println("Simulation 2 - Same Booking Attempt, With Mutex Lock");
            System.out.println(ConsoleColor.RESET + "Before entering the critical section, each process must acquire a mutex lock.");
            System.out.println("Only one process may access the shared ticket data at a time.");
            System.out.println("The remaining processes wait until the mutex lock is released.\n");
        } else if (useMutex) {
            System.out.println(ConsoleColor.GREEN_BOLD);
            System.out.println("Simulation 2 - With Mutex Lock");
            System.out.println(ConsoleColor.RESET + "Mutex lock protects the critical section.\n");
        } else {
            System.out.println(ConsoleColor.RED_BOLD);
            System.out.println("Simulation 1 - Live Booking Attempt");
            System.out.println(ConsoleColor.RESET + "Concurrent booking requests run at almost the same time.\n");
        }
    }

    private void printSeatDisplay() {
        System.out.print("Starting seats: ");
        for (int i = 0; i < INITIAL_SEATS; i++) {
            System.out.print(ConsoleColor.GREEN + "[#]" + ConsoleColor.RESET);
        }
        System.out.println(" (" + INITIAL_SEATS + " available)\n");
    }

    private void explainRaceCondition(boolean guidedMode) {
        // Presenter note: explain shared resource, critical section, and race condition here.
        if (guidedMode) {
            printActTitle("Act 3 - The Investigation");
        } else {
            System.out.println(ConsoleColor.YELLOW_BOLD + "Investigation" + ConsoleColor.RESET);
        }

        if (guidedMode) {
            System.out.println("Each customer represents a concurrent process.");
            System.out.println("In this Java implementation, each concurrent process is simulated using one Java thread.");
            System.out.println("All processes accessed the same shared ticket data.");
            System.out.println("The booking operation is the critical section.");
            System.out.println("Without synchronization, multiple processes entered the critical section simultaneously.");
            System.out.println("This is a race condition.\n");
        } else {
            System.out.println("Several concurrent processes read the same shared seat value before any one finishes updating it.");
            System.out.println("Observation: 14 requested seats were approved even though only 10 seats existed.");
            System.out.println("The exact final count may vary because the unsafe seat updates are racing too.\n");
        }
    }

    private void printIntegrityCheck(int finalSeats, boolean useMutex, boolean guidedMode) {
        System.out.println();
        if (guidedMode && useMutex) {
            System.out.println("Expected final seats : " + EXPECTED_SAFE_FINAL_SEATS);
            System.out.println("Actual final seats   : " + finalSeats);
            System.out.println();
            System.out.println(ConsoleColor.GREEN_BOLD + "SYSTEM STATUS:" + ConsoleColor.RESET);
            // Presenter note: connect mutual exclusion to data consistency.
            System.out.println(ConsoleColor.GREEN + "MUTUAL EXCLUSION ACHIEVED" + ConsoleColor.RESET);
            System.out.println(ConsoleColor.GREEN + "DATA CONSISTENCY PRESERVED" + ConsoleColor.RESET + "\n");
            return;
        }

        if (guidedMode) {
            System.out.println("Expected capacity : " + INITIAL_SEATS + " seats");
            System.out.println("Approved bookings : " + TOTAL_REQUESTED_SEATS + " seats");
            System.out.println("Remaining seats   : " + finalSeats);
            System.out.println();
            System.out.println(ConsoleColor.RED_BOLD + "SYSTEM STATUS:" + ConsoleColor.RESET);
            System.out.println(ConsoleColor.RED + "DATA INCONSISTENCY DETECTED" + ConsoleColor.RESET + "\n");
            return;
        }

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

    private void printComparison(boolean guidedMode) {
        if (guidedMode) {
            // Presenter note: compare OS concepts, then mention Java implementation only if needed.
            printActTitle("Act 5 - The Verdict");
            System.out.println("WITHOUT SYNCHRONIZATION");
            System.out.println("- Concurrent processes entered the critical section together");
            System.out.println("- Shared data became inconsistent");
            System.out.println("- Race condition occurred\n");
            System.out.println("WITH MUTEX LOCK");
            System.out.println("- Only one process entered the critical section at a time");
            System.out.println("- Mutual exclusion preserved shared data");
            System.out.println("- Data remained consistent\n");
        } else {
            System.out.println(ConsoleColor.YELLOW_BOLD + "Verification:" + ConsoleColor.RESET);
            System.out.println("Without synchronization final seats: " + unsafeFinalSeats);
            System.out.println("With mutex lock final seats        : " + safeFinalSeats);
            System.out.println("Expected safe final seats          : " + EXPECTED_SAFE_FINAL_SEATS + "\n");
        }
    }

    private void printActTitle(String title) {
        System.out.println(ConsoleColor.YELLOW_BOLD);
        System.out.println("==============================");
        System.out.println(title);
        System.out.println("==============================");
        System.out.println(ConsoleColor.RESET);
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

    private void pause(boolean guidedMode, String message) throws IOException {
        if (!guidedMode) {
            return;
        }

        System.out.print(ConsoleColor.YELLOW + message + ConsoleColor.RESET);
        input.readLine();
        System.out.println();
    }
}
