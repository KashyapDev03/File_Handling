Java File Operations Utility

A simple Java console-based application that performs various file operations such as reading, writing, appending, replacing specific lines, and deleting a file. This utility is helpful for understanding core file handling operations in Java.

Features

- Write to a file (overwrites existing content)
- Read content from the file (with line numbers)
- Append new content to the file
- Replace a specific line with new content
- Delete the file
- User-friendly menu-driven interface

File Used

- `File Handling Utility.txt`  
  This is the main file on which all operations are performed.

Technologies Used

- Java (Core)
- File I/O Streams (`FileReader`, `BufferedReader`, `FileWriter`, `BufferedWriter`)
- Exception Handling
- Scanner for user input

How to Run

1. Clone or download the project.

2. Compile the Java file:
   ```bash
   javac FileOperations.java
# File_Handling

3. Run the application:
    java filehandling.FileOperations

4. Choose an option from the menu to perform file operations.

Sample Menu:

     === JAVA FILE OPERATIONS ===

    Choose an Operation:
    1. Write to file (overwrite)
    2. Read file
    3. Append to file
    4. Replace specific line
    5. Deleting your file
    6. Exit

Notes:

    1. Make sure File Handling Utility.txt is not open in any other editor while performing operations.

    2. If the file does not exist, read and replace operations will show an appropriate error.