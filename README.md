# Scrap House Android Application

Scrap House is a basic Android application designed for scrap/waste management booking, quantity tracking, and user feedback collection. 

This repository is provided solely for **academic and educational purposes**.

---

## ⚖️ License & Terms of Use

This project is licensed under a custom **Educational Use License (EUL v4.0)**. All rights are reserved by the author, **Yash Rajyguru**.

* **Educational Use Only**: You are permitted to view, study, and modify this codebase strictly for personal learning, coursework, or academic assignments.
* **No Commercial Use**: Commercialization, monetization, or rebranding of this software is strictly prohibited.
* **Liability disclaimed**: The Author bears no responsibility for any misuse or unlawful activity conducted using this software.

See the full legal text in the [LICENSE](LICENSE) file.

---

## 🔒 Firebase Integration Policy

To protect the developer's credentials and prevent API quota abuse, **no active Firebase backend services are provided with this repository**. The API configuration inside `app/google-services.json` has been replaced with a secure dummy placeholder.

If you wish to run the Firebase Phone Authentication features of this application, **you must integrate your own Firebase project**:

### How to Integrate Your Own Firebase:
1. Go to the [Firebase Console](https://console.firebase.google.com/).
2. Click **Add Project** and follow the setup instructions.
3. Once created, click the **Android icon** to register an app:
   * **Android Package Name**: `com.example.scraphouse` (or your modified package name).
4. Download the `google-services.json` config file.
5. Copy your downloaded `google-services.json` file and paste it into the `app/` directory of this project, overwriting the default placeholder.
6. Enable **Phone Authentication** in the Firebase Console under **Authentication > Sign-in method**.

---

## 🚀 How to Run the Project

1. Install [Android Studio](https://developer.android.com/studio).
2. Clone or download this repository.
3. In Android Studio, go to **File > Open** and select the root directory of this project.
4. Let Gradle sync and download dependencies.
5. Connect an Android device or start an emulator.
6. Click the **Run** button (green arrow) to compile and install the application.

---

© 2026 Yash Rajyguru. All Rights Reserved.  
*Powered by ScrapCore Engine v0.1*
