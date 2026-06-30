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