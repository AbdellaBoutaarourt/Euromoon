# Euromoon - Train Booking CLI (Java)

Project Euromoon is a small command-line Java application to manage passengers, journeys, trains and tickets for an international train operator.

## What to submit
- Public GitHub repository containing source code, this README and the product backlog/planning.
- Add the instructor as collaborator if the repo is private.

## Included
- Source code with CLI menu: register passenger, create journey, assign train, sell ticket, print boarding list.
- Product backlog / basic planning (below).
- References to external sources and AI tools used.

## Product backlog (kort)
- Create project structure and core classes (Person, Passenger, StaffMember, Train, Wagon, Locomotive, Journey, Ticket) - done
- CLI menu and input handling - done
- Ticket sales with capacity checks - done
- Enforce staff requirements per journey (driver + min 3 stewards) - done
- Boarding list export to text file - done
- Documentation (Javadoc) - in progress
- README and submission packaging - in progress

## Planning
Sprint 1 (setup, core model, CLI): 2 dagen
Sprint 2 (tickets, capacity, staff rules, boarding list): 2 dagen
Sprint 3 (documentation, polish, submission): 1 dag

## References / external sources
- No external libraries used beyond standard Java and Maven.
- AI assistance used: OpenAI ChatGPT (code suggestions and refactoring guidance).

## How to build
Requires Java 11+ and Maven.

```bash
mvn compile
mvn package
```

## Notes
- Filenames for boarding lists use the pattern `Departure_Arrival_YYYY-MM-DDTHH-MM.txt` (colons replaced with `-` for cross-platform safety).