# The Original "Scrap House" Application — Complete Documentation Guide

This document provides a complete, plain-English overview of the **original** Scrap House Android application (before any offline modifications or layout refactoring). It details the app's purpose, every screen, user flows, database structure, and technical setups, so that it can be easily understood by anyone or translated/explained by ChatGPT into any other language.

---

## 1. Project Overview & Target Audience
**Scrap House** is a utility Android application designed to facilitate recycling and household waste management. 
*   **The Problem It Solves**: Homeowners often accumulate recyclable waste (scrap metal, old papers, books, plastics, and cotton) and do not have an easy way to schedule a recycling pick-up.
*   **The Solution**: The app allows users to authenticate via their mobile numbers, browse various scrap categories, select the approximate weight of the material they want to recycle, input their address/contact details, and schedule a pick-up booking.

---

## 2. Complete User Journey & Screen Flows

### Step 1: The Splash Screen (`MainActivity` & `SplashActivity`)
*   **What it displays**: A clean, branded introduction screen showing the original **Scrap House** logo.
*   **What it does**: When the user taps the app icon, this screen loads, holds for **2 seconds** using a background execution thread, and then automatically redirects the user to the Login screen.

### Step 2: The Authentication/Login Screen (`LoginActivity`)
*   **What it displays**: Inputs for a phone number and an OTP (One-Time Password) code, along with buttons to request the OTP and verify the login.
*   **How it worked originally**:
    1.  The user enters their **10-digit mobile number** and clicks **"GET OTP"**.
    2.  The app uses **Firebase Phone Authentication** to send a text message (SMS) code to the user's mobile device.
    3.  Once the user receives the code, they enter it into the **"Enter OTP"** field and click **"VERIFY NUMBER"**.
    4.  Firebase verifies the code. Upon successful verification, the app logs the user in and opens the Dashboard screen.

### Step 3: The Main Category Dashboard (`ScrollActivity`)
*   **What it displays**: A vertical scrollable catalog of recyclable items. It lists 11 categories of scrap:
    1.  *Cardboard Boxes*
    2.  *Newspaper Bundle*
    3.  *Magazines & Books*
    4.  *Raw Cotton*
    5.  *Cotton Clothes*
    6.  *Notebooks & Studies*
    7.  *Mixed Plastic*
    8.  *Office Document Paper*
    9.  *Automotive & Vehicle*
    10. *Heavy Iron & Metal*
    11. *Stainless Steel*
*   **What it does**: Each category card has a select button. Tapping a button records which category of scrap the user wants to recycle and redirects them to the weight selection screen.

### Step 4: The Weight/Quantity Selection Screen (`QuantityActivity`)
*   **What it displays**: The name of the selected scrap category at the top, along with four weight options represented by large buttons:
    *   *0 - 20 KG*
    *   *20 - 50 KG*
    *   *50 - 100 KG*
    *   *100+ KG*
*   **What it does**: The user selects the approximate weight range of their recyclable scrap. Selecting an option saves the choice and opens the booking detail form.

### Step 5: The Pickup Booking Form (`MainActivity2`)
*   **What it displays**: A form prompting the user to enter their pickup logistics:
    *   *Name* (Full Name of the contact person)
    *   *Address* (Full physical address where the pickup agent will collect the scrap)
    *   *Contact Number* (Phone number of the person at the pickup location)
    *   *Date* (Preferred date for the pickup)
*   **How it worked originally**: 
    1.  The user fills in the form fields and clicks **"Confirm"**.
    2.  The app packages the **selected scrap category**, **approximate weight range**, and the **user's contact/location form details** into a single data record.
    3.  The app writes this record directly to the **Firebase Realtime Database** under a `"bookings"` node.
    4.  Once the database successfully records the entry, the screen navigates the user to the Success page.

### Step 6: The Booking Success Screen (`MainActivity3`)
*   **What it displays**: A success illustration with a checkmark and a message stating that the pickup request has been successfully scheduled.
*   **What it does**: Clicking the **"Done"** button takes the user back to the main dashboard (`ScrollActivity`) so they can browse other scrap categories or make new requests.

---

## 3. Secondary Features & Auxiliary Screens

*   **App Information (`AppActivity`)**: Accessible from the toolbar info button. Displays metadata about the application version, developer ownership details (`Yash Rajyguru`), and option descriptions.
*   **Active Bookings Summary (`ConfirmActivity`)**: Queries the Firebase Realtime Database for all scheduled pickups associated with the logged-in user and displays them as a summary list so the user can track their requests.
*   **Feedback & Rating (`FeedbackActivity`)**: Allows users to rate the pickup service, submit comments, and help the team improve the application.
*   **Processing States (`ProcessActivity`)**: Displays a loading animation representing transaction updates or database calculations while processing booking confirmations.

---

## 4. Technical Architecture (Original Design)

*   **Development Platform**: Android Studio (native Java coding).
*   **Layout Framework**: XML files utilizing both `RelativeLayout` and `ConstraintLayout` components.
*   **Cloud Database & Backend**: 
    *   **Firebase Auth**: For secure, network-validated SMS OTP verification.
    *   **Firebase Realtime Database**: For writing and storing active pickup bookings, user profiles, and feedback submissions in real-time.
*   **Asset Management**: Customized drawable images representing each scrap type (e.g. `cartonbox.jpg`, `heavyiron.jpeg`, `mixplastic.jpg`) and logo assets for branding.
