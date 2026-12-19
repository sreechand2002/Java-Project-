# Train Ticket Reservation

A desktop train ticket reservation application built with Java Swing. It provides a simple graphical experience for account creation, ticket booking, ticket cancellation, ticket lookup, password updates, and FAQs.

## Features

- User registration and login
- Ticket booking and PNR generation
- Ticket cancellation and lookup
- Password reset and account management
- Email support for account-related notifications
- Java Swing interface with bundled images and themes

## Tech Stack

- Java 8+ / Java Swing
- SQLite (default database)
- MySQL (optional)
- Eclipse IDE project layout
- JCalendar, SwingX, JavaMail, and SQLite/JDBC libraries

## Screenshots

| Login and registration | Dashboard | Booking |
| --- | --- | --- |
| ![Application screen](ss1.jpg) | ![Application screen](ss2.jpg) | ![Booking screen](ss3.jpg) |

## Getting Started

### Prerequisites

- JDK 8 or newer
- A graphical desktop environment
- Eclipse IDE (optional)

### Run with Eclipse

1. Clone the repository.
2. Open Eclipse and choose **File > Import > Existing Projects into Workspace**.
3. Select the `TrainTicketReservation` directory.
4. Run `src/train/Start.java` as a Java application.

The project includes its required JAR dependencies and uses the bundled SQLite database by default.

### Build and run from the command line

From the repository root:

```bash
cd TrainTicketReservation

mkdir -p build
cp Resources/*.png build/

javac -encoding UTF-8 \
  -cp "*:Resources" \
  -d build \
  $(find src/train -name "*.java")

java -cp "build:*:Resources" train.Start
```

On Windows, use Eclipse or PowerShell with `;` instead of `:` in Java classpaths.

## Database Configuration

SQLite is the default and requires no credentials. The application looks for `src/Data.db` by default.

To use another database, set these environment variables:

```bash
export DB_URL='jdbc:mysql://localhost:3306/train_reservation'
export DB_USERNAME='your_username'
export DB_PASSWORD='your_password'
java -cp "build:*:Resources" train.Start
```

Use an environment-specific database and never commit database credentials. The expected SQLite tables are `login` and `ticket`.

> The database connection is the only external service required for core application use. Email features require a valid mail provider configuration.

## Project Structure

```text
TrainTicketReservation/
├── src/train/       Java application source
├── src/Data.db      Default SQLite database
├── Resources/       Application image assets
├── bin/             Eclipse build output
└── *.jar            Project dependencies
```

## Contributing

Contributions are welcome. Before submitting a pull request:

1. Create a focused branch.
2. Keep changes small and well documented.
3. Test the Swing flow on a desktop environment.
4. Do not commit passwords, database URLs, or personal information.
5. Add screenshots for meaningful UI changes.

Please open an issue for significant features or design changes before starting work.

## License

This project is licensed under the [MIT License](LICENSE).

## Acknowledgements

Developed as a Java desktop project by Sree Chand and collaborators. Inspired by the goal of making train reservation workflows accessible through a simple desktop interface.
