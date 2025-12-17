# Setup Instructions

## Firebase Configuration

This project requires a Firebase configuration file that is **not** included in the repository for security reasons.

### Setup Steps:

1. **Create a Firebase Project**
   - Go to [Firebase Console](https://console.firebase.google.com/)
   - Create a new project or use existing project

2. **Download google-services.json**
   - In Firebase Console, go to Project Settings
   - Select your Android app
   - Download `google-services.json`

3. **Place the file**
   - Copy `google-services.json` to `app/` directory
   ```
   MobileApp_Project-main/
   └── app/
       └── google-services.json  ← Place here
   ```

4. **Build the project**
   ```bash
   gradlew.bat assembleDebug
   ```

## Important Files (Do NOT commit):
- ✅ `google-services.json` - Firebase configuration
- ✅ `local.properties` - SDK location
- ✅ `*.keystore` / `*.jks` - Signing keys
- ✅ `*.apk` / `*.aab` - Build outputs

These files are already added to `.gitignore` for your protection.

