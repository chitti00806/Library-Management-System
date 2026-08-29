LIBRARY MANAGEMENT SYSTEM - SPRING BOOT

Requirements:
1. Java 17 or later
2. Spring Tool Suite (STS) / Eclipse with Spring support
3. Maven (STS can use the Maven wrapper/dependency management)

How to run:
1. Extract LibraryManagementSystem.zip.
2. Open Spring Tool Suite.
3. Choose File -> Import -> Maven -> Existing Maven Projects.
4. Select the extracted LibraryManagementSystem folder.
5. Finish the import and wait for Maven dependencies to download.
6. Right-click LibraryManagementApplication.java.
7. Select Run As -> Spring Boot App.
8. Open Chrome and go to:
   http://localhost:8080/

Features:
- View books
- Add a book
- Issue a book
- Return a book
- Delete a book

Note:
This simple version stores books in memory, so data resets when the application is restarted.
