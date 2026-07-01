# AGENT.md

## Project Goal

Build the smallest Java console system that teaches Process Synchronization clearly.

## Course Context

CSC520 Operating Systems  
Topic: Process Synchronization

## Presentation Constraint

The system must support a 10–15 minute presentation with live demo.

## Teaching Philosophy

Experience before explanation.

The audience should first observe the race condition, then learn why it happened, then see how mutex lock solves it.

## Approved Demo Scenario

Initial seats: 10

Customers:
- Alice requests 4 seats
- Bob requests 4 seats
- Charlie requests 3 seats
- Diana requests 3 seats

Correct safe result:
- Alice succeeds
- Bob succeeds
- Charlie fails
- Diana fails
- Final seats = 2

## Development Rules

- Keep the system console-based.
- Do not add GUI.
- Do not add database.
- Do not add login/register.
- Do not over-engineer.
- Prefer improving existing classes.
- Do not introduce new classes unless necessary.
- Code must be easy to explain line by line.

A new SimulationRunner class is allowed and preferred if it keeps Main simple.

Purpose:
- Run unsafe simulation
- Pause / guide demo flow
- Run mutex simulation
- Print comparison summary

Do not add other new classes unless clearly necessary.

## Existing Class Direction

Use these classes:
- Main
- BookingCustomer
- ITicketCounter
- TicketCounterUnsafe
- TicketCounter
- ConsoleColor

## Main Concepts to Demonstrate

- Shared resource
- Concurrent threads
- Race condition
- Critical section
- Mutex lock
- Mutual exclusion
- Data consistency

## Educational Terminology

When presenting the system:

- Use Operating Systems terminology first.
- Use Java terminology only when explaining implementation.

Presentation:
Customer → Concurrent Process

Implementation:
Concurrent Process → Java Thread

Always distinguish between the concept and the implementation.

## Presentation Rule

The presenter controls the pace.

ENTER pauses are part of the teaching experience.

Pause at major teaching moments and wait for ENTER.

Do not pause after every line.

Keep `java Main unsafe` and `java Main safe` as quick test modes without guided pauses.

# Definition of Done

The project is complete when:

✓ Both simulations run correctly.

✓ The presenter can control the entire demonstration using ENTER.

✓ The audience is asked to predict before each important reveal.

✓ The race condition is clearly visible.

✓ The mutex solution clearly fixes the problem.

✓ The entire demonstration fits within 10–15 minutes.

✓ Every important code segment can be explained confidently.

✓ No unnecessary features exist.
