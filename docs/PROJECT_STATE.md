# PROJECT_STATE.md

## Current Goal

Complete the CSC520 Synchronization demo system.

## Approved Direction

Java console application that demonstrates:
1. Race condition without synchronization
2. Correct booking using mutex lock

## Current Status

- CSC520 synchronization demo has been implemented.
- Final review completed successfully.
- Final presentation refinement completed with audience-curiosity flow.
- Console wording has been refined to teach Operating Systems terminology first.
- Java implementation details are now reserved for the Investigation explanation phase.
- Guided `java Main` mode now presents the demo as a five-act story.
- Console flow now supports:
  - Welcome
  - Act 1 - The Prediction
  - ENTER pauses at major teaching moments in the full guided demo
  - Act 2 - The Mystery, where Simulation 1 runs as a live booking attempt using concurrent-process language
  - Act 3 - The Investigation, which reveals shared data, critical section, Java threads, and race condition after the result
  - Act 4 - The Solution, which introduces the mutex challenge and Simulation 2
  - Act 5 - The Verdict, which compares both runs using Operating Systems terminology
  - End message
- Approved customer scenario is implemented:
  - Alice requests 4 seats
  - Bob requests 4 seats
  - Charlie requests 3 seats
  - Diana requests 3 seats
- Unsafe simulation visibly demonstrates overbooking.
- Safe simulation uses `ReentrantLock` and gives the expected final seats = 2.
- `javac *.java` compiles successfully.
- `java Main` runs both simulations as a guided presentation flow with ENTER pauses.
- `java Main unsafe` runs only the unsafe simulation without guided pauses.
- `java Main safe` runs only the safe simulation without guided pauses.
- Guided demo completes well within 5 minutes when prompts are advanced normally.
- Full presentation can fit within 10-15 minutes because the presenter controls the pace.

## Next Step

Use the console output for the 10-15 minute presentation demo.

Presentation flow:
- Act 1 - The Prediction: ask the audience to predict the logical result.
- Act 2 - The Mystery: run Simulation 1 as a live booking mystery without revealing synchronization or Java implementation details first.
- Show that 14 seats were approved from only 10 seats.
- Act 3 - The Investigation: explain that each customer represents a concurrent process, simulated in Java using one thread.
- Explain shared ticket data, critical section, missing synchronization, and race condition.
- Act 4 - The Solution: ask the mutex prediction question, then apply mutex lock synchronization.
- Act 5 - The Verdict: verify the safe final seats = 2 and compare both results.

Optional presentation commands:
- `java Main` runs both simulations with guided ENTER pauses.
- `java Main unsafe` runs only the race condition simulation.
- `java Main safe` runs only the mutex lock simulation.

## Blockers

None.
