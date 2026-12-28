# Student Manager

Student Manager is an Android application developed using Kotlin and Jetpack Compose. It allows users to add, view, update, and delete student records through a simple and user-friendly interface.

Student information is stored locally using SQLite, ensuring that records remain available even after the application is closed.

## Features

- Add new student records.
- View all added students.
- Edit existing student information.
- Delete student records.
- Long-press a student entry to access Edit and Delete options.
- Persistent local data storage.

## Technologies Used

- **Kotlin** – Programming language.
- **Jetpack Compose** – UI development.
- **ViewModel** – Managing UI-related data and state.
- **SQLite** – Local database.
- **SQLiteOpenHelper** – Database creation and management.

## Screenshots
### Student List
![Student List](screenshots/student_list.jpeg)

### Add Student
![Add Student](screenshots/add_student.jpeg)

### Student Details
![Student Details](screenshots/student_details.jpeg)

### Options Menu
![Options Menu](screenshots/long_press_menu.jpeg)

### Edit Student
![Edit Student](screenshots/edit_student.jpeg)

## Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/snehal779/Student-Management-App.git
   ```
2. Open the project in Android Studio.
3. Allow Gradle synchronization to complete.
4. Run the application on an Android emulator or physical device.

---

**Developed as a learning project to explore Android development with Kotlin and Jetpack Compose.**
