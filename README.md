<div align="center">

<img src="assets/banner.svg" alt="AIUB Cafe Management" width="100%"/>

<br/>

![Java](https://img.shields.io/badge/Java-8%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java_Swing-5382A1?style=for-the-badge)
![OOP](https://img.shields.io/badge/Concepts-OOP_%7C_File_I%2FO-blueviolet?style=for-the-badge)
![Platform](https://img.shields.io/badge/Platform-Windows-0078D6?style=for-the-badge&logo=windows&logoColor=white)

**A desktop cafe management system built in Java Swing, with separate Admin and Customer sides, a food menu with billing, table reservations and bKash, Nagad and Rocket payment screens.**

[Features](#-features) · [Screenshots](#-screenshots) · [How it works](#-how-it-works) · [Run it](#-getting-started)

</div>

---

## 📖 About

**AIUB Cafe** is an Object-Oriented Programming (Java) course project. It runs entirely on the desktop: every screen is a Swing `JFrame`, and all data (accounts, reservations) is saved in plain text files with Java File I/O, so no database server is needed.

## ✨ Features

<table>
<tr>
<td width="50%" valign="top">

### 🙋 Customer
- Sign up and log in, with a show/hide password toggle
- **Forgot password** recovery in three steps
- **Food menu**: Burger, Pizza, Ice-cream, Coffee, Pie, Sandwich, Shakes and Drinks, each with a quantity
- **Bill** generation, plus reset and cancel
- **Payment** screens for **bKash**, **Nagad** and **Rocket**
- **Table reservation** by name, table number, time and date
- Check table availability and **cancel a reservation**
- **Visit**: a photo gallery of the cafe

</td>
<td width="50%" valign="top">

### 🛠️ Admin
- Separate admin login and sign-up
- **Edit food prices**, which update the customer menu
- **Employee management**: add, update, delete and clear employee records (ID, name, address, phone, salary) in a table
- Admin password recovery

</td>
</tr>
</table>

## 📸 Screenshots

| Welcome | Home |
|:---:|:---:|
| <img src="screenshots/welcome.jpg" width="420"/> | <img src="screenshots/home.jpg" width="420"/> |
| **Login** | **Sign up** |
| <img src="screenshots/login.jpg" width="420"/> | <img src="screenshots/signup.jpg" width="420"/> |
| **Customer options** | **Food menu and bill** |
| <img src="screenshots/user-options.jpg" width="420"/> | <img src="screenshots/food-menu.jpg" width="420"/> |
| **bKash payment** | **Table reservation** |
| <img src="screenshots/bkash-payment.jpg" width="420"/> | <img src="screenshots/table-reservation.jpg" width="420"/> |
| **Admin panel** | **Edit prices** |
| <img src="screenshots/admin-panel.jpg" width="420"/> | <img src="screenshots/admin-price-change.jpg" width="420"/> |

## ⚙️ How it works

```mermaid
flowchart TD
    M[Main.java<br/>console menu] -->|1| AL[Admin Login]
    M -->|2| HP[Home Page]
    AL --> AO[Admin Options]
    AO --> PC[Edit Prices]
    AO --> EE[Edit Employees]
    HP --> UL[User Login / Sign up]
    UL --> UO[User Options]
    UO --> FM[Food Menu → Bill]
    FM --> PAY{Payment}
    PAY --> BK[bKash]
    PAY --> NG[Nagad]
    PAY --> RK[Rocket]
    UO --> RS[Reservation]
    RS --> AV[Check availability]
    RS --> CN[Cancel]
    UO --> VS[Visit gallery]
    UL & AL -. read/write .-> F[(files/*.txt)]
    RS -. write .-> F
```

| Package | What's inside |
|---|---|
| `Main.java` | Console welcome menu: choose **Admin** or **User** |
| `Admin/` | Login, sign-up, forgot password, admin options, price change, employee editor |
| `User/` | Home, login, sign-up, forgot password, menu, payments, reservation, availability, cancel |
| `files/` | Text-file storage for accounts and reservations |
| `images/` | Every UI image and background |

## 🚀 Getting started

**Requirements:** JDK 8 or newer, on **Windows**. The file paths in the code use Windows separators (`.\files\...`).

```bash
git clone https://github.com/shadman-Browncheez/aiub-cafe-management.git
cd aiub-cafe-management

# compile
javac Main.java Admin/*.java User/*.java

# run (from the project folder, so images/ and files/ resolve)
java Main
```

At the console prompt, type **1** for Admin or **2** for User.

### 🔑 Demo account

| Username | Password |
|---|---|
| `demo` | `demo123` |

You can also create your own account from the **Sign up** screen.

## 🧭 Possible improvements

- [ ] Use `File.separator` or `Paths` so the app also runs on macOS and Linux
- [ ] Move storage from text files to SQLite or MySQL
- [ ] Hash stored passwords

## 👥 Team

Built as a university group project for **Object-Oriented Programming (Java)** at **AIUB**.
Maintained by **[Sadab Shadman](https://github.com/shadman-Browncheez)**.

<div align="center">

☕ ⭐ Star the repo if you enjoyed it!

</div>
