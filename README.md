# Theater Management System

A client-server desktop application for managing theater operations, with a focus on ticket sales and keeping track of sponsors and donations. Developed as a university seminar project.

## Features

- Issuing invoices with one or more items, each linked to a play
- Assigning a specific seat to each spectator
- Keeping records of plays, seats, spectators and theater employees
- Keeping records of sponsors and donations

## Tech Stack

- Java
- Swing (desktop GUI)
- Sockets (client-server communication)
- MySQL (data persistence)

## Architecture

The system follows object-oriented design principles and a multi-layer architecture that separates the user interface, business logic and data persistence. The client and server modules communicate over sockets, and shared classes are located in the `Zajednicki` module.

## Running the Project

1. Create a MySQL database and run `database.sql`.
2. Set the database connection parameters in the server configuration.
3. Start the server application.
4. Start the client application and log in.
