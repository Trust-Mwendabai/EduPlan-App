# EduPlan - Quick Start Guide

## Getting Started

### Step 1: Build the Project
```bash
cd EduPlan
./gradlew build
```

### Step 2: Run on Emulator or Device
```bash
./gradlew installDebug
```

Or use Android Studio:
- Click "Run" button (Shift + F10)
- Select emulator or connected device

## First Time Usage

### 1. Create Subjects
- Tap **"Manage Subjects"** button
- Click **"Add Subject"**
- Enter subject name (e.g., "Mathematics", "Physics")
- Tap **"Add"**
- Repeat for all subjects

### 2. Add Study Sessions
- Tap **"Study Timetable"**
- Click **"Add Study Session"**
- Select subject from dropdown
- Select day of week
- Tap start time and select time
- Tap end time and select time
- Duration is calculated automatically
- Tap **"Add"**

### 3. Add Exams
- Tap **"Exam Countdown"**
- Click **"Add Exam"**
- Select subject
- Enter exam name
- Tap date field and select exam date
- Add location (optional)
- Add notes (optional)
- Tap **"Add"**

### 4. Add Assignments
- Tap **"Assignments"**
- Click **"Add Assignment"**
- Select subject
- Enter assignment title
- Enter description (optional)
- Tap due date and select date
- Tap **"Add"**

### 5. Track Progress
- Mark study sessions as completed by checking the checkbox
- Mark assignments as completed by checking the checkbox
- View dashboard for upcoming events
- Check notifications for reminders

## Main Features

### Dashboard
- **Stats**: Total study sessions created
- **Next Exam**: Countdown to nearest exam
- **Next Assignment**: Countdown to nearest assignment
- **Quick Navigation**: Buttons to all features

### Study Timetable
- Create weekly study schedule
- Track completed sessions
- View time allocation per subject
- Delete sessions as needed

### Exam Countdown
- Add exams with dates and locations
- Automatic countdown display
- Receive notifications 7 days before
- Delete exams when passed

### Assignments
- Track all assignments
- Mark as completed
- See overdue assignments (highlighted in red)
- Delete completed assignments

### Subject Manager
- Create subjects for organization
- View all subjects
- Delete subjects (removes all related data)

## Tips & Tricks

### Maximize Productivity
1. Create subjects for each course
2. Plan study sessions for the week
3. Add all exams and assignments at semester start
4. Check dashboard daily for motivation
5. Mark sessions complete to track consistency

### Time Management
- Use 1-hour study sessions for better focus
- Schedule breaks between sessions
- Allocate more time for difficult subjects
- Review sessions before exams

### Stay Organized
- Use consistent subject names
- Add detailed notes for exams
- Set realistic study goals
- Review and adjust schedule weekly

## Troubleshooting

### No Subjects Appearing
- Make sure you've added subjects first
- Refresh the screen by going back and returning
- Check that subjects were saved (should see toast message)

### Reminders Not Working
- Ensure notifications are enabled in system settings
- Check that app has notification permission
- Verify exam/assignment dates are in the future
- Restart the app to trigger reminder service

### Data Not Saving
- Check device storage space
- Ensure app has write permissions
- Try restarting the app
- Check Android logs for errors

### Time Picker Issues
- Make sure to tap the time field to open picker
- Select time in 24-hour format
- Confirm selection by tapping OK

## Keyboard Shortcuts (Android Studio Testing)

- **Back**: ESC key
- **Home**: Home key
- **Recent Apps**: Shift + Home
- **Volume Up/Down**: Ctrl + Scroll

## Performance Tips

- Close other apps to free up memory
- Clear app cache if running slow: Settings > Apps > EduPlan > Storage > Clear Cache
- Restart device if experiencing issues
- Keep Android OS updated

## Data Backup

Currently, all data is stored locally. To backup:
1. Connect device to computer
2. Navigate to `/data/data/com.icuzambia.eduplan/`
3. Copy database files to safe location

## Uninstall

```bash
./gradlew uninstallDebug
```

Or use Android Studio:
- Right-click app in device file explorer
- Select "Delete"

## Support

For issues or questions:
1. Check IMPLEMENTATION_SUMMARY.md for technical details
2. Review README.md for feature documentation
3. Check Android logs: `adb logcat`

## Next Steps

1. ✅ Build and run the app
2. ✅ Create your subjects
3. ✅ Add study sessions
4. ✅ Add exams and assignments
5. ✅ Check dashboard for overview
6. ✅ Enable notifications
7. ✅ Start tracking your progress!

---

**Happy Planning! 📚**

EduPlan - Your Personal Academic Assistant
