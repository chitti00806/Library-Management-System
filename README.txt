LIBRARY MANAGEMENT SYSTEM - SPRING BOOT

Requirements:
1. Java 17 or later
2. Spring Tool Suite (STS) / Eclipse with Spring support
3. Maven (STS can use the Maven wrapper/dependency management)

How to run:

1. Download or clone this repository from GitHub.
2. Open Spring Tool Suite (STS).
3. Go to File → Import → Maven → Existing Maven Projects.
4. Select the Library-Management-System project folder.
5. Click Finish and wait for Maven dependencies to download.
6. Open src/main/java and find LibraryManagementApplication.java.
7. Right-click LibraryManagementApplication.java.
8. Select Run As → Spring Boot App.
9. Open Google Chrome.
10. Enter the following URL:

http://localhost:8080/

11. The Library Management System will open in the browser.

Features:
- View books
- Add a book
- Issue a book
- Return a book
- Delete a book

Note:
This simple version stores books in memory, so data resets when the application is restarted.
