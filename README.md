# Anatomy Schedule
Native offline Android study planner for first-professional veterinary anatomy. No paid APIs, servers or Internet permission.

## Features
- Ten days of the supplied RAJUVAS/VCI study plan, two paper-specific mock tests, exact requested meal and rest schedule.
- Calendar with editable exam date; defaults to the next October 21 exam when the prior study window has elapsed.
- Persistent checkmarks, planned study minutes, paper progress, daily notes and mock scores.
- In-app 25-minute focus timer, Android study-session reminders, lead-time controls, test notification and reboot/time-change rescheduling.
- Notifications require permission. Exact alarms require Android special access; otherwise Android may delay delivery. Force stopping an app can suppress alarms until reopened. The focus timer is not a background alarm.

## Install
Open the repository Actions tab, choose a successful Android build and download Anatomy-Schedule-APK. Extract the APK and install on Android 8.0 or newer. Debug APK for personal use; not a Play Store release.

## Verification
CI compiles and executes ten independent schedule integrity assertions, assembles the debug APK and runs Android lint. Device behavior, notification delivery, and accessibility still require real-device testing. Progress is local and cleared on uninstall. No raw question-paper PDF is included in this public repository.

## Sources
Schedule based on the study plan supplied in the conversation, with Paper I Units 1–4 and Paper II Units 5–8. Exam year is configurable, not verified with the college.
