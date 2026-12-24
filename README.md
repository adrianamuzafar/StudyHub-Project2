# StudyHub – Project 2

**Course:** TM2213 Mobile Programming  
**SDG:** SDG 4 – Quality Education  
**Project:** Advanced Data, APIs & Sensor Integration

StudyHub is a simple educational study-planning application. This Project 2 version extends the existing Project 1 / Lab 5 application with a book-search REST API, Firebase Firestore community tips, and camera capture.

## Screens

1. Home
2. Student Profile
3. My Learning Profile
4. My Study Plan
5. Learning Progress
6. Learning Resources (Open Library API)
7. Study Community (Firebase Firestore)
8. Study Camera (camera sensor)

The application exceeds the minimum requirement of seven screens.

## Project 2 technical features

### 1. Local persistence – Room
Existing Room implementation stores personal study activities locally:
- `StudyActivityEntity`
- `StudyActivityDao`
- `StudyDatabase`
- `StudyActivityRepository`
- `StudentViewModel`

### 2. Cloud integration – Firebase Firestore
The Study Community screen reads and writes shared study tips in the `study_tips` Firestore collection.

**Required setup (your own Firebase project):**
1. Create a project at https://console.firebase.google.com/.
2. Add an Android app using application ID `com.example.a211023_adriana_norizal_lab1`.
3. Download `google-services.json`.
4. Put the file in the `app/` folder (same level as `app/build.gradle.kts`).
5. In Firebase Console, create a Cloud Firestore database.
6. For a classroom demo, configure Firestore security rules appropriately. Do not leave public read/write rules enabled for a real application.
7. Sync Gradle and run the app again.

The Google Services Gradle plugin is applied only when `app/google-services.json` exists. Without your own Firebase configuration, the app still builds, but the Study Community screen displays a setup message and cloud operations are unavailable. Firebase credentials cannot be generated generically; they must come from your Firebase project.

Suggested Firestore document fields in `study_tips`:
- `message` (String)
- `author` (String)
- `createdAt` (Number)

### 3. Web API – Open Library
The Learning Resources screen uses the public Open Library Search API:
- Base URL: `https://openlibrary.org/`
- Endpoint: `/search.json`
- Query parameter: `q`
- Results show book title, author and first publication year.

An internet connection is required.

### 4. Sensor – Camera
The Study Camera screen launches the Android camera app using `ActivityResultContracts.TakePicturePreview()` and displays the captured image. This demonstrates camera/image capture using the device camera. It does not decode QR codes.

## Build and run

1. Open this folder in Android Studio.
2. Allow Gradle sync to finish.
3. Add your own `app/google-services.json` as described above to enable Firebase.
4. Run the `app` configuration on an emulator or Android device.
5. Use Learning Resources to search a subject/book while connected to the internet.
6. Use Study Camera to capture an image (emulator camera support may vary; a physical phone is recommended).
7. Use Study Community after Firebase setup is complete.

## Dependencies added for Project 2

- Retrofit + Gson converter (Open Library REST API)
- Firebase BoM + Cloud Firestore
- Existing Room and Jetpack Compose dependencies

## Notes

- The project keeps the existing application package and Room data model to preserve Project 1 / Lab 5 work.
- Student profile values are still in ViewModel state; Room is used for study activities.
- The API and camera features can be tested without Firebase configuration.
- Firebase requires a project-specific `google-services.json` file; this is intentionally not included in the ZIP.



## Naming convention reminder

The guideline requires `MatricNo_Name_Instructor_Project2` for the GitHub repository and e-Portfolio title. Add your instructor's name to that convention when you create those submission items.
