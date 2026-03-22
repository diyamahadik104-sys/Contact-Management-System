# Contact Management System

A console-based Java application for managing contacts stored in a MySQL database.

## Features
- **Add** contacts (name, phone number, optional email)
- **View** all contacts
- **Search** contacts by name
- **Update** contact details by ID
- **Delete** contacts by ID
- **Backup** all contacts to a compressed ZIP file (`contacts_backup.zip`)

---

## Prerequisites
| Requirement | Version |
|---|---|
| Java (JDK) | 17 or later |
| MySQL | 8.0 or later |
| MySQL JDBC Driver | 8.x (Connector/J) |

Download the JDBC driver from: https://dev.mysql.com/downloads/connector/j/

---

## Setup

### 1. Configure the Database

Log into MySQL and run the schema script:

```bash
mysql -u root -p < schema.sql
```

This creates the `contact_management` database and the `contacts` table.

### 2. Update Database Credentials

Open `src/com/contacts/ContactDAO.java` and update the three constants at the top of the class:

```java
private static final String DB_URL      = "jdbc:mysql://localhost:3306/contact_management";
private static final String DB_USER     = "root";      // your MySQL username
private static final String DB_PASSWORD = "password";  // your MySQL password
```

---

## Building & Running

### Using the command line

Place the MySQL Connector/J JAR (e.g., `mysql-connector-j-8.x.x.jar`) in a `lib/` folder next to `src/`.

**Compile:**
```bash
# macOS / Linux
javac -cp lib/mysql-connector-j-8.x.x.jar -d out $(find src -name "*.java")

# Windows
javac -cp lib\mysql-connector-j-8.x.x.jar -d out src\com\contacts\*.java
```

**Run:**
```bash
# macOS / Linux
java -cp out:lib/mysql-connector-j-8.x.x.jar com.contacts.Main

# Windows
java -cp out;lib\mysql-connector-j-8.x.x.jar com.contacts.Main
```

### Using an IDE (IntelliJ IDEA / Eclipse)

1. Open the project and add `mysql-connector-j-8.x.x.jar` to the project's classpath / module dependencies.
2. Run `com.contacts.Main` as the main class.

---

## Project Structure

```
ContactManagementSystem/
├── schema.sql                      # MySQL setup script
├── README.md
└── src/
    └── com/
        └── contacts/
            ├── Main.java           # Application entry point
            ├── Contact.java        # Contact data model
            ├── ContactDAO.java     # Database & backup operations
            └── ContactManager.java # Console UI & business logic
```

---

## Example Session

```
Welcome to Contact Management System!
------------------------------------

1. Add Contact
2. View Contacts
3. Search Contact
4. Update Contact
5. Delete Contact
6. Backup Contacts
7. Exit
Enter your choice: 1

Enter Name: John Doe
Enter Phone Number: 123-456-7890
Enter Email (leave blank to skip): john.doe@example.com
Contact 'John Doe' added successfully!

Enter your choice: 2

--- Contact List ---
ID: 1, Name: John Doe, Phone: 123-456-7890, Email: john.doe@example.com
--------------------

Enter your choice: 6

Backup successful! Contacts saved to contacts_backup.zip
```

The `contacts_backup.zip` file contains `contacts.csv`:
```
ID,Name,PhoneNumber,Email
1,John Doe,123-456-7890,john.doe@example.com
```

---

## Security Notes

- All database queries use **PreparedStatements** to prevent SQL injection.
- Store credentials in environment variables or a config file (not hardcoded) for production use.
