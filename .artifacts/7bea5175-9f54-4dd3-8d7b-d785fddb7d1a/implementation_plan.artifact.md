# CampusHub v3: Real Firebase Authentication Flow

This plan transforms CampusHub into a secure application with real user accounts using Firebase Authentication.

## Proposed Changes

### 🔐 Phase 1: Login Refactoring

#### [MODIFY] [activity_login.xml](file:///C:/Users/Okatho/AndroidStudioProjects/CampusHub/app/src/main/res/layout/activity_login.xml)
- **Remove**: `textfieldName` (EditText).
- **Update**: Adjust spacing for a cleaner look.
- **New**: Add a "Don't have an account? Create Account" `TextView` for navigation.

#### [MODIFY] [LoginActivity.kt](file:///C:/Users/Okatho/AndroidStudioProjects/CampusHub/app/src/main/java/com/example/campushub/LoginActivity.kt)
- **Login Logic**: Replace hardcoded navigation with `auth.signInWithEmailAndPassword`.
- **Error Handling**: Add clear Toast messages for login failures (e.g., "Invalid credentials").
- **Navigation**: Link the "Create Account" text to the new `SignUpActivity`.

### 👤 Phase 2: Sign-Up Module

#### [NEW] [activity_signup.xml](file:///C:/Users/Okatho/AndroidStudioProjects/CampusHub/app/src/main/res/layout/activity_signup.xml)
- Design a registration screen containing:
    - **ImageView** (Logo)
    - **Full Name** (EditText)
    - **Email Address** (EditText)
    - **Password** (EditText)
    - **Confirm Password** (EditText)
    - **Register Button** (Button)
    - **Login Link** (TextView)

#### [NEW] [SignUpActivity.kt](file:///C:/Users/Okatho/AndroidStudioProjects/CampusHub/app/src/main/java/com/example/campushub/SignUpActivity.kt)
- Implement `createUserWithEmailAndPassword`.
- **Profile Update**: Use `UserProfileChangeRequest` to save the student's name in Firebase on account creation.
- On success, navigate directly to `MainActivity`.

### 🚀 Phase 3: Session Management & Identity

#### [MODIFY] [SplashActivity.kt](file:///C:/Users/Okatho/AndroidStudioProjects/CampusHub/app/src/main/java/com/example/campushub/SplashActivity.kt)
- **Auto-Login**: After the 2-second delay, check `FirebaseAuth.getInstance().currentUser`.
- If a user exists, skip login and go to `MainActivity`.

#### [MODIFY] [ProfileFragment.kt](file:///C:/Users/Okatho/AndroidStudioProjects/CampusHub/app/src/main/java/com/example/campushub/ui/profile/ProfileFragment.kt)
- **Real Identity**: Retrieve the student's name (`currentUser.displayName`) and email directly from Firebase instead of using the `companion object`.

## Verification Plan

### Automated Tests
- Run `gradlew build` to verify all new Activity and XML references.

### Manual Verification
1. **Creation**: Sign up with a new email/password and confirm the "Welcome" greeting shows your name.
2. **Persistence**: Force close the app and reopen; verify it lands directly on the Dashboard (Splash -> Dashboard).
3. **Logout**: Log out from the Profile screen and verify you are returned to the Login screen.
4. **Security**: Try logging in with a fake email and verify the error message.
