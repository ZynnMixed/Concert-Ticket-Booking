# DECISIONS.md

## Approved Decisions

### 001 - Console Application

Use Java console application.

Reason:
Clearer for showing thread execution and synchronization.

### 002 - No GUI

Do not build GUI.

Reason:
Presentation time is limited and GUI does not improve synchronization learning.

### 003 - Bug First, Fix Second

Show race condition first, then show mutex lock solution.

Reason:
This supports experience before explanation.

### 004 - Four Customer Scenario

Use:
- Alice: 4 seats
- Bob: 4 seats
- Charlie: 3 seats
- Diana: 3 seats

Initial seats: 10

Reason:
More realistic than two customers but still simple to explain.

### 005 - Keep Existing Structure

Use the existing project classes where possible.

Reason:
Avoid unnecessary refactoring and over-engineering.