# Turing Address Book

A desktop address book application developed in Java using Swing. The application allows authenticated users to manage personal contacts through a graphical user interface, with persistent data storage in a MySQL database.

## Features

- **User Authentication** – Login system with username and password.
- **Contact Management (CRUD)** – Create, view, edit, and delete contacts.
- **MySQL Persistence** – Store and retrieve contact information using JDBC.
- **External Database Configuration** – Database connection parameters are managed through an external properties file.
- **Graphical User Interface** – Built with Java Swing and enhanced with FlatLaf.
- **Toolbar Integration** – Toolbars with icons for easier navigation and interaction.
- **Logging** – Application events and errors are handled through SLF4J and Logback.

## Technologies

| Technology | Purpose                         |
| ---------- | ------------------------------- |
| Java 21    | Programming language            |
| Swing      | Desktop GUI                     |
| FlatLaf    | Modern UI appearance            |
| Maven      | Dependency management and build |
| MySQL      | Relational database             |
| JDBC       | Database connectivity           |
| SLF4J      | Logging API                     |
| Logback    | Logging implementation          |
| Ikonli     | UI icons                        |

## Prerequisites

Before running the application, make sure you have:

- Java 21 or later.
- Maven 3.9 or later.
- MySQL Server.
- A MySQL user with permissions to create and access the application database.

## Project Structure

```text
turing-address-book/
├── .github/
│   └── dependabot.yml
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── it/turing/
│   │   │       ├── config/
│   │   │       ├── model/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       └── ui/
│   │   │           ├── component/
│   │   │           └── window/
├── pom.xml
└── README.md
```

## Database Configuration

The application uses MySQL to persist users and contacts.

Database connection settings must be provided through an external configuration file.

Example:

```properties
# MySQL connection settings
db.host=localhost
db.port=3306
db.name=address_book

# Authentication
db.username=root
db.password=root
```



Replace the example credentials with your local MySQL configuration.

**Security note:** Never commit real database credentials to the repository. Keep local configuration files out of version control.

## Database Setup

1. Install and start MySQL Server.
2. Create the application database.
3. Execute the SQL initialization script (`schema_database.sql`) to create the required tables.
4. Configure the database connection properties.
5. Start the application.

## Build and Run

Clone the repository:

```bash
git clone https://github.com/YOUR_USERNAME/turing-address-book.git
cd turing-address-book
```

Build the project:

```bash
mvn clean package
```

Run the application:

```bash
java -jar target/turing-address-book.jar
```

The generated JAR filename depends on the Maven configuration in `pom.xml`.

## Usage

1. Launch the application.
2. The login window will be displayed.
3. Enter valid user credentials.
4. After successful authentication, the main address book window will open.
5. Use the toolbar to add, edit, and delete contacts.

## Dependency Management

This project uses GitHub Dependabot to monitor Maven dependencies and GitHub Actions for available updates.

Dependency update pull requests are scheduled weekly.

## Future Improvements

Possible enhancements include:

- Password hashing and stronger authentication mechanisms.
- User registration and account management.
- Search and filtering contacts.
- Contact import and export (CSV).
- Input validation and improved error handling.
- Automated unit and integration tests.
- Database migration management.

## License

This project is currently distributed without an explicit open-source license. See the repository for licensing information.
