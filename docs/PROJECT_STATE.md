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
- Console flow now supports:
  - Welcome
  - Prediction question
  - Simulation 1 without synchronization
  - Race condition explanation
  - Simulation 2 with mutex lock
  - Integrity check comparison
  - End message
- Approved customer scenario is implemented:
  - Alice requests 4 seats
  - Bob requests 4 seats
  - Charlie requests 3 seats
  - Diana requests 3 seats
- Unsafe simulation visibly demonstrates overbooking.
- Safe simulation uses `ReentrantLock` and gives the expected final seats = 2.
- `javac *.java` compiles successfully.
- `java Main` runs both simulations.
- `java Main unsafe` runs only the unsafe simulation.
- `java Main safe` runs only the safe simulation.
- Full demo completes well within 5 minutes.

## Next Step

Use the console output for the 10-15 minute presentation demo.

Optional presentation commands:
- `java Main` runs both simulations.
- `java Main unsafe` runs only the race condition simulation.
- `java Main safe` runs only the mutex lock simulation.

## Blockers

None.
