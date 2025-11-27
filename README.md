# EduPlan - Smart Study Planner and Exam Countdown

A comprehensive Android application built entirely in Java to help students organize their academic workload, manage study schedules, and stay aware of important academic deadlines.

## Features

### 1. **Subject Management**
- Create and manage multiple subjects
- Organize all study sessions, exams, and assignments by subject
- Delete subjects when no longer needed

### 2. **Study Timetable**
- Create personalized study schedules
- Allocate time to different subjects or topics
- Track study sessions by day of the week
- Mark sessions as completed to track consistency
- View duration of each study session

### 3. **Exam Countdown**
- Add upcoming exams with dates and locations
- Automatic countdown showing days until exam
- Track exam preparation progress
- Receive notifications 7 days before exam
- View exam details including location and notes

### 4. **Assignment Tracking**
- Create and manage assignments with due dates
- Mark assignments as completed
- Automatic overdue detection
- Receive notifications 3 days before due date
- Delete completed assignments

### 5. **Reminders & Notifications**
- Automatic reminder service running in background
- Exam reminders 7 days before exam date
- Assignment reminders 3 days before due date
- Push notifications with exam/assignment details
- Offline functionality - all data stored locally

### 6. **Dashboard**
- Quick overview of study statistics
- Display next upcoming exam
- Display next upcoming assignment
- Easy navigation to all features

## Technical Stack

- **Language**: Java (100% Java-based Android development)
- **Database**: SQLite with Room ORM
- **Architecture**: MVVM with Repository pattern
- **UI Framework**: Android AppCompat with Material Design
- **Data Persistence**: Room Database (offline-first)
- **Notifications**: Android Notification API
- **Background Services**: Android Service & BroadcastReceiver

## Project Structure

```
EduPlan/
├── app/
│   ├── src/main/
│   │   ├── java/com/icuzambia/eduplan/
│   │   │   ├── MainActivity.java                 # Main dashboard activity
│   │   │   ├── model/                            # Data models
│   │   │   │   ├── Subject.java
│   │   │   │   ├── StudySession.java
│   │   │   │   ├── Exam.java
│   │   │   │   └── Assignment.java
│   │   │   ├── database/                         # Room database setup
│   │   │   │   ├── EduPlanDatabase.java
│   │   │   │   ├── SubjectDao.java
│   │   │   │   ├── StudySessionDao.java
│   │   │   │   ├── ExamDao.java
│   │   │   │   └── AssignmentDao.java
│   │   │   ├── ui/                               # Activity classes
│   │   │   │   ├── SubjectManagerActivity.java
│   │   │   │   ├── TimetableActivity.java
│   │   │   │   ├── ExamCountdownActivity.java
│   │   │   │   └── AssignmentActivity.java
│   │   │   ├── adapter/                          # RecyclerView adapters
│   │   │   │   ├── SubjectAdapter.java
│   │   │   │   ├── StudySessionAdapter.java
│   │   │   │   ├── ExamAdapter.java
│   │   │   │   └── AssignmentAdapter.java
│   │   │   ├── service/                          # Background services
│   │   │   │   └── ReminderService.java
│   │   │   ├── receiver/                         # Broadcast receivers
│   │   │   │   └── ReminderReceiver.java
│   │   │   └── util/                             # Utility classes
│   │   │       └── NotificationHelper.java
│   │   ├── res/
│   │   │   ├── layout/                           # XML layouts
│   │   │   ├── drawable/                         # Drawable resources
│   │   │   ├── values/                           # Colors, strings, arrays
│   │   │   └── ...
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
└── README.md
```

## Database Schema

### Subjects Table
- `id` (Primary Key)
- `name` (String)
- `color` (String)
- `createdAt` (Long)

### Study Sessions Table
- `id` (Primary Key)
- `subjectId` (Foreign Key)
- `dayOfWeek` (String)
- `startTime` (String)
- `endTime` (String)
- `durationMinutes` (Integer)
- `completed` (Boolean)
- `createdAt` (Long)

### Exams Table
- `id` (Primary Key)
- `subjectId` (Foreign Key)
- `name` (String)
- `examDate` (Long)
- `location` (String)
- `notes` (String)
- `notificationSent` (Boolean)
- `createdAt` (Long)

### Assignments Table
- `id` (Primary Key)
- `subjectId` (Foreign Key)
- `title` (String)
- `description` (String)
- `dueDate` (Long)
- `completed` (Boolean)
- `reminderSent` (Boolean)
- `createdAt` (Long)

## Installation & Setup

1. Clone the repository
2. Open in Android Studio
3. Build the project: `./gradlew build`
4. Run on emulator or device: `./gradlew installDebug`

## Minimum Requirements

- Android SDK 24 (Android 7.0) or higher
- Target SDK 36 (Android 15)
- Java 11 or higher

## Dependencies

- AndroidX AppCompat
- AndroidX ConstraintLayout
- AndroidX RecyclerView
- AndroidX Room
- AndroidX Lifecycle
- Material Design Components

## Usage

### Adding a Subject
1. Tap "Manage Subjects" on the main dashboard
2. Click "Add Subject"
3. Enter subject name and confirm

### Creating Study Sessions
1. Tap "Study Timetable"
2. Click "Add Study Session"
3. Select subject, day, and time
4. Session duration is calculated automatically
5. Mark as completed when done

### Adding Exams
1. Tap "Exam Countdown"
2. Click "Add Exam"
3. Select subject, enter exam name and date
4. Add optional location and notes
5. Automatic countdown begins

### Managing Assignments
1. Tap "Assignments"
2. Click "Add Assignment"
3. Select subject, enter title and due date
4. Mark as completed when done
5. Overdue assignments are highlighted

## Features in Detail

### Offline Functionality
- All data is stored locally using SQLite
- No internet connection required
- Perfect for students in areas with limited connectivity

### Smart Reminders
- Background service checks for upcoming exams and assignments
- Notifications sent at optimal times (7 days for exams, 3 days for assignments)
- Customizable reminder settings

### Progress Tracking
- Track completed study sessions
- Monitor assignment completion status
- View exam countdown in real-time
- Dashboard statistics for motivation

### User-Friendly Interface
- Clean, intuitive design
- Easy navigation between features
- Quick action buttons
- Responsive layouts for all screen sizes

## Future Enhancements

- Study statistics and analytics
- Custom reminder times
- Study goal setting
- Performance tracking
- Cloud synchronization
- Dark mode support
- Multi-language support

## License

This project is developed for educational purposes.

## Support

For issues, suggestions, or contributions, please contact the development team.

---

**EduPlan** - Empowering students to take control of their academic success through structured planning and disciplined study routines.
