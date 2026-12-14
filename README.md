# Campus Ride Matching - Java OOP Practice Program

A small console program, written as practice for my Java OOP course and lab.
It models a simplified version of the ride-matching idea from my RydSET mini project.

## OOP concepts used
| Concept | Where |
|---|---|
| Encapsulation | Private fields with getters in `User`, `Ride` |
| Abstraction | Abstract class `User`, interface `Matchable` |
| Inheritance | `Driver` and `Rider` extend `User` |
| Polymorphism | `getRole()` overridden per subclass; `matches()` from the interface |
| Exception handling | Custom `NoSeatAvailableException` |
| Collections | `ArrayList` of rides and riders |

## How it works
1. A driver offers a ride (source, destination, seats).
2. A rider requests a route; `RideService.findMatch` returns the first ride with the same route and a free seat.
3. Booking adds the rider; if the ride is full, the exception is caught and a message is shown.

## Run
Requires JDK 11 or later.

    java RideMatchDemo.java

or

    javac RideMatchDemo.java
    java RideMatchDemo

## Sample output
    Driver: Anil (anil@college.edu)
    Rider: Steeve (steeve@college.edu)

    Steeve booked: Kakkanad -> Campus | driver: Anil (KL-07-AB-1234) | seats left: 1
    Maya booked: Kakkanad -> Campus | driver: Anil (KL-07-AB-1234) | seats left: 0
    Joel: no ride available for Kakkanad -> Campus
    Nisha: no ride available for Aluva -> Campus

## Possible improvements
- Store rides in a database (SQL) instead of memory
- Match by time and nearest pickup point
- Add unit tests with JUnit
