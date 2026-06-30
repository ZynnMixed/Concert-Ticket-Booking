# LESSONS_LEARNED.md

## LL-001 - Avoid Over-Engineering

Problem:
The project can easily become too large if treated like a real ticket booking system.

Resolution:
Keep it as a synchronization teaching demo.

Rule:
Only add features that improve CSC520 synchronization explanation.

## LL-002 - GUI Rejected

Problem:
GUI may look nicer but does not improve understanding of race condition or mutex lock.

Resolution:
Use console output.

Rule:
Console output is the main teaching interface.

## LL-003 - Race Condition Must Be Visible

Problem:
Race conditions may not appear consistently.

Resolution:
Use controlled delay between read and write in the unsafe version.

Rule:
The delay is for educational demonstration only.

## LL-004 - Code Must Be Explainable

Problem:
Complex code reduces presentation clarity.

Resolution:
Keep methods short and comments meaningful.

Rule:
Every important line should be easy to explain during presentation.

## LL-005 - Unsafe Final Count Is Unreliable

Problem:
In the unsafe simulation, the final seat count can vary because the read, decision, and write operations all race.

Resolution:
Explain overbooking by showing that 14 requested seats were approved even though only 10 seats existed.

Rule:
For the unsafe demo, focus on approved bookings exceeding capacity, not only on whether the final count becomes negative.
