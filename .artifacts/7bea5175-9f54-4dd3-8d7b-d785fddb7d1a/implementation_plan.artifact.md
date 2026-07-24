# CampusHub Professional Polish Plan (Phases 10-13)

This plan focuses on elevating the app's professional feel through improved UI components, interactive dialogs, branding, and a dedicated launch experience.

## Proposed Changes

### 🍱 Phase 10: Professional Course Cards

#### [MODIFY] [item_course.xml](file:///C:/Users/Okatho/AndroidStudioProjects/CampusHub/app/src/main/res/layout/item_course.xml)
- Redesign course items to use a horizontal layout with a dedicated `ImageView` for icons.
- Apply Zetech Blue stroke and rounded corners (16dp) to the `MaterialCardView`.

#### [MODIFY] [CourseAdapter.kt](file:///C:/Users/Okatho/AndroidStudioProjects/CampusHub/app/src/main/java/com/example/campushub/adapter/CourseAdapter.kt)
- Update data binding to match the new `item_course.xml` layout.
- Remove `tvDepartment` binding if it's removed from the layout, or adapt it to a new ID.

### 📝 Phase 11: Professional Registration Feedback

#### [MODIFY] [RegisterFragment.kt](file:///C:/Users/Okatho/AndroidStudioProjects/CampusHub/app/src/main/java/com/example/campushub/ui/register/RegisterFragment.kt)
- Replace the success `Toast` with a `MaterialAlertDialogBuilder` for a more polished user experience.

### 🎨 Phase 12: App Icon & Branding

#### [MODIFY] [AndroidManifest.xml](file:///C:/Users/Okatho/AndroidStudioProjects/CampusHub/app/src/main/AndroidManifest.xml)
- Update the application's `icon` and `roundIcon` to use a Zetech-branded resource.

### 🚀 Phase 13: Splash Screen

#### [NEW] [SplashActivity.kt](file:///C:/Users/Okatho/AndroidStudioProjects/CampusHub/app/src/main/java/com/example/campushub/SplashActivity.kt)
- Create a new activity that displays the Zetech logo on a blue background.
- Implement a delay (e.g., 2 seconds) before navigating to `LoginActivity`.

#### [NEW] [activity_splash.xml](file:///C:/Users/Okatho/AndroidStudioProjects/CampusHub/app/src/main/res/layout/activity_splash.xml)
- Design the splash screen layout with the logo and app title.

#### [MODIFY] [AndroidManifest.xml](file:///C:/Users/Okatho/AndroidStudioProjects/CampusHub/app/src/main/AndroidManifest.xml)
- Register `SplashActivity` and set it as the new launcher activity.

## Verification Plan

### Automated Tests
- Run `gradlew build` to ensure all new resources and activities are correctly configured.

### Manual Verification
1.  **Splash Screen**: Verify that the app starts with the Splash screen and automatically moves to Login.
2.  **Course List**: Check the new horizontal card design in the Courses tab.
3.  **Registration Dialog**: Register a student and verify the Material Alert Dialog appears.
4.  **App Icon**: Confirm the new icon is visible on the device's home screen.
