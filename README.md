# HospitalManagementSystem

A simple console application in Java for managing patients, doctors, departments and appointments.

## How to run
Open the project in IntelliJ IDEA and run `src/Main.java`.

## Inheritance
`Person` is the direct superclass of `Patient` and `Doctor`. `Object` is their indirect superclass.
`toString()` from `Object` is overridden.

## UML
See `docs/uml.png`.

## Tests
| Scenario | Input | Expected result | Actual result |
|---|---|---|---|
| Unique IDs | start the program | IDs are unique | IDs 1-6 |
| Invalid constructor values | name "", age 200, balance -1, salary -5 | safe defaults | Unknown, 0, 0.0 |
| Invalid setters | age -1, name " ", salary NaN | value unchanged | returned false, unchanged |
| Charge | 6, ID 1, 2000 | balance 5000 -> 7000 | 7000.0 |
| Payment | 7, ID 1, 3000 | balance 7000 -> 4000 | 4000.0 |
| Payment too big | 7, ID 1, 5000 | rejected | rejected, 4000.0 |
| Zero, negative, nonfinite | 0, -5, NaN, Infinity | rejected | rejected, 4000.0 |
| Update specialization | 8, ID 4, Cardiologist, then 4 | appointment shows new value | Cardiologist |
| Departments and appointments | 3, 4 | linked objects and details | displayed correctly |
| Unknown ID / invalid input | 5, 99 and abc | error, menu continues | error shown, menu continued |
| Exit | 0 | program ends | "Goodbye!" |
