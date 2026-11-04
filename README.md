# APU Automotive Service Centre (APU-ASC)

**Module:** CT038-3-2-OODJ – Object-Oriented Development with Java  
**Institution:** Asia Pacific University of Technology & Innovation (APU)  
**Assignment:** Group Assignment – Technology Park Malaysia  
**Academic year:** 2026  
**Hand-out date:** 17 April 2026  
**Hand-in date:** 28 May 2026  

APU-ASC is a Java desktop application developed to support the daily operations of an automotive service centre. It provides role-based functions for Customers, Counter Staff, Technicians and Managers. The system covers customer registration and authentication, appointment booking and assignment, service management, payment processing, feedback and comments, reporting, email verification and notification management.

The application is developed with **Java Swing** for its graphical user interface (GUI), **text-file handling** for persistent data storage, and **Object-Oriented Programming (OOP)** principles for organizing the system into reusable classes and components.

---

## Table of Contents

1. [Project Overview](#1-project-overview)
2. [Project Objectives](#2-project-objectives)
3. [Team Members and Work Contributions](#3-team-members-and-work-contributions)
4. [User Roles and Access](#4-user-roles-and-access)
5. [Technology and Development Tools](#5-technology-and-development-tools)
6. [System Architecture and Design](#6-system-architecture-and-design)
7. [Project Directory Structure](#7-project-directory-structure)
8. [Detailed Module Documentation](#8-detailed-module-documentation)
   - [8.1 User Authentication](#81-user-authentication)
   - [8.2 Manager / Administrator](#82-manager--administrator)
   - [8.3 Counter Staff](#83-counter-staff)
   - [8.4 Technician](#84-technician)
   - [8.5 Customer](#85-customer)
   - [8.6 Email Service](#86-email-service--lim-jun-wei)
   - [8.7 Notification Service](#87-notification-service--ng-kin-shum)
9. [Object-Oriented Programming Concepts](#9-object-oriented-programming-concepts)
10. [Data Storage and File Handling](#10-data-storage-and-file-handling)
11. [Main System Workflows](#11-main-system-workflows)
12. [Installation and Setup](#12-installation-and-setup)
13. [Running the Application](#13-running-the-application)
14. [Testing and Verification](#14-testing-and-verification)
15. [Known Limitations and Future Enhancements](#15-known-limitations-and-future-enhancements)
16. [Security and Configuration Notes](#16-security-and-configuration-notes)
17. [Assignment Documentation Reference](#17-assignment-documentation-reference)

---

## 1. Project Overview

The **APU Automotive Service Centre (APU-ASC)** system is a desktop-based service management application intended to digitalise and simplify the operations of an automotive service centre.

Instead of depending entirely on manual records and communication, the system provides a central application through which different users can perform tasks according to their responsibilities.

The system supports four main user roles:

| Role | Description |
|---|---|
| **Customer** | Registers an account, books appointments, makes payments, checks appointment and payment history, and submits comments. |
| **Counter Staff** | Manages appointments, assigns technicians, manages customer records and processes payments. |
| **Technician** | Views assigned appointments, updates appointment progress, records completed work and provides customer feedback. |
| **Manager** | Manages staff accounts and services, reviews feedback and comments, and generates business reports. |

### 1.1 Main Features

- User login with role selection and role validation.
- Customer registration and email verification.
- Password recovery through email verification.
- Password visibility controls on relevant authentication forms.
- Role-based dashboard navigation.
- Customer appointment booking and appointment history.
- Counter Staff appointment management and technician assignment.
- Customer account status management.
- Payment processing and receipt generation.
- Technician appointment tracking and completion updates.
- Technician feedback and customer comments.
- Manager user management and service management.
- Feedback and comment monitoring.
- Revenue, customer analytics and payment status reports.
- CSV report export.
- Email verification and password reset email support.
- Role-based notification delivery.
- Notification history, filtering, read status and deletion.
- Text-file-based data persistence.

### 1.2 Application Scope

This repository contains the Java source code, NetBeans project configuration, required JavaMail library files and sample text-file data used by the application. The accompanying assignment report documents the use case diagram, class diagram, role-specific functionalities, OOP concepts, additional email and notification features, and the team's workload distribution.

---

## 2. Project Objectives

The main objectives of APU-ASC are:

1. **Digitalise service-centre operations** by providing a desktop application for appointment, customer, technician, payment and service management.
2. **Support different user responsibilities** through role-based login and separate interfaces for Customers, Counter Staff, Technicians and Managers.
3. **Improve appointment coordination** by allowing appointments to be created, assigned to technicians and updated as work progresses.
4. **Support payment administration** by recording payment information and generating transaction receipts.
5. **Improve communication** through email verification, password recovery and system notifications.
6. **Provide management information** through feedback review, customer analytics, revenue reporting and payment status reporting.
7. **Apply OOP principles** such as abstraction, encapsulation, inheritance, interfaces and polymorphism to improve modularity and code reuse.

---

## 3. Team Members and Work Contributions

The following contribution breakdown follows the **Workload Matrix** in the submitted GROUP 2 OODJ assignment report. It distinguishes each member's main functional module from their additional technical contribution.

| Team member | TP number | Main assigned contribution | Additional contribution |
|---|---|---|---|
| **LIM JUN WEI** (Group Leader) | TP076760 | User Authentication and Manager / Administrator module | Email Service, Use Case Diagram, Class Diagram, Abstraction and Inheritance |
| **CALISE CHEW HUAN QING** | TP079120 | Technician module | Encapsulation |
| **CHAN JIA BAO** | TP077752 | Customer module | Polymorphism and assignment video editing |
| **NG KIN SHUM** | TP079344 | Counter Staff module | Notification Service, Interfaces, Introduction and Conclusion |

### 3.1 LIM JUN WEI – Group Leader, Manager / Administrator and Email Service

**Main source-code areas:**
- `src/User/`
- `src/manager/`

**Design and documentation contributions:**
- Use Case Diagram.
- Class Diagram.
- Abstraction.
- Inheritance.
- Email System documentation and implementation.

**Functional contribution:**

LIM JUN WEI was responsible for the shared user authentication functions and the Manager module. The authentication work provides the common entry point for the different user roles, while the Manager module provides administrative functions for managing system users, services and operational information.

The Manager module includes:

- Manager main page and navigation.
- User management for Manager, Counter Staff and Technician accounts.
- Add, edit and delete user records.
- Service management, including adding, editing and deleting services.
- Manager personal profile editing.
- Feedback and comment management.
- Revenue report generation.
- Customer analytics report generation.
- Payment status report generation.
- Report display and CSV export.

The additional **Email Service** contribution provides the reusable email infrastructure used by account registration, email verification and password recovery. It includes SMTP configuration, email content generation, session creation, message delivery, verification-code generation and verification-code validation.

The Use Case Diagram and Class Diagram describe the system actors, functional requirements, classes, attributes, methods and relationships. The abstraction and inheritance contributions are demonstrated through reusable report and data-management structures.

### 3.2 CALISE CHEW HUAN QING – Technician Module

**Main source-code area:** `src/technician/`

**Additional OOP contribution:** Encapsulation.

The Technician module provides the functions needed by technicians to manage assigned service appointments and communicate work outcomes.

Main contributions include:

- Technician home page.
- Technician profile display and editing.
- Viewing appointments assigned to the logged-in technician.
- Updating appointment status.
- Viewing completed appointments.
- Viewing customer comments.
- Providing feedback after an appointment is completed.

The technician workflow connects appointment status updates with the Notification Service. When an appointment is updated or completed, the system can generate a notification for the relevant user.

The Encapsulation contribution demonstrates how class data is protected through private attributes and controlled access using methods. It is also reflected in the system's use of methods to retrieve, validate and update appointment and user information.

### 3.3 CHAN JIA BAO – Customer Module

**Main source-code area:** `src/customer/`

**Additional OOP contribution:** Polymorphism and assignment video editing.

The Customer module provides the customer-facing functions of APU-ASC.

Main contributions include:

- Customer home page and navigation.
- Customer profile display and editing.
- Appointment booking.
- Payment interface and payment record access.
- Appointment and payment history.
- Viewing technician feedback.
- Submitting comments about appointments.
- Returning to the Customer home page from relevant screens.

The Customer module interacts with other system components. For example, appointment booking can trigger notifications, payment records are processed through the payment workflow, and customer comments can be viewed by the Technician and Manager modules.

The Polymorphism contribution is demonstrated through the `NotificationListener` interface. `CustomerHomePage` implements `onNotificationUpdated()` so that the same interface callback can trigger customer-specific notification-count refresh behaviour.

### 3.4 NG KIN SHUM – Counter Staff Module and Notification Service

**Main source-code areas:**
- `src/counter/`
- `src/Notification/`

**Additional contributions:**
- Notification Service.
- NotificationListener and NotificationSender interfaces.
- Introduction and Conclusion sections of the assignment report.

The Counter Staff module provides operational functions for handling customer appointments, technician assignments and payments.

Main contributions include:

- Counter Staff home page.
- Counter Staff profile editing.
- Appointment creation and management.
- Technician assignment and reassignment.
- Appointment status monitoring.
- Customer record management.
- Activating and deactivating customer accounts.
- Payment processing.
- Receipt generation.

The additional **Notification Service** contribution provides a reusable notification mechanism shared by the Customer, Counter Staff and Technician modules. It supports notification creation, personal and role-based delivery, persistent storage, recipient filtering, notification status updates and deletion.

The two notification interfaces establish common contracts for sending notifications and refreshing notification indicators across different home pages.

> **Contribution interpretation:** The names and task allocations above reproduce the assignment Workload Matrix. The detailed component descriptions are based on the submitted Java source code and assignment documentation. Shared integration points are identified separately because a feature may be called by more than one member's module.

---

## 4. User Roles and Access

The application provides a role-selection mechanism on the login screen. The selected role is checked against the account information stored in the user text file. A user should enter the correct role associated with their account.

### 4.1 Customer

Customers can:
- Register a new account.
- Verify their email address.
- Log in to the system.
- Recover a forgotten password.
- Book service appointments.
- View appointment history.
- Make payments.
- View payment history.
- View technician feedback.
- Submit appointment comments.
- Manage their personal profile.
- View and manage notifications.

### 4.2 Counter Staff

Counter Staff can:
- Log in to the Counter Staff interface.
- View the Counter Staff home page.
- Manage appointments.
- Create appointments for customers.
- Assign or reassign technicians.
- Monitor appointment status.
- View and manage customer records.
- Change customer account status between Active and Inactive.
- Process payments.
- Generate payment receipts.
- Manage their personal profile.
- View notifications.

### 4.3 Technician

Technicians can:
- Log in to the Technician interface.
- View their assigned appointments.
- Update appointment status.
- View completed appointments.
- Provide feedback to customers.
- View comments submitted by customers.
- Manage their personal profile.
- View notifications.

### 4.4 Manager

Managers can:
- Log in to the Manager interface.
- Manage Manager, Counter Staff and Technician accounts.
- Add, edit and delete staff user records.
- Manage service records.
- Add, edit and delete services.
- Edit their personal profile.
- View customer feedback and comments.
- Generate revenue reports.
- Generate customer analytics reports.
- Generate payment status reports.
- Export reports to CSV.

---

## 5. Technology and Development Tools

| Technology / Tool | Purpose |
|---|---|
| **Java** | Main programming language used to implement application logic, classes and file handling. |
| **Java Swing** | Desktop GUI framework used to create windows, forms, tables, buttons, dialogs and navigation. |
| **Apache Ant** | Build automation tool used by the NetBeans project configuration. |
| **NetBeans IDE** | Project environment for managing Java source files, GUI forms, libraries, building and running the application. |
| **JavaMail API (`javax.mail`)** | Provides SMTP email composition and delivery. |
| **Activation Framework (`activation`)** | Required supporting library for the JavaMail dependency included in the project. |
| **Text files (`.txt`)** | Persistent storage for users, appointments, services, payments, feedback, comments, verification codes and notifications. |
| **Java Swing `JTable`** | Displays records such as users, services, appointments, reports and notifications. |
| **CSV** | Export format for generated management reports. |

### 5.1 Java Version

The supplied NetBeans project configuration specifies:

- Java source level: **23**
- Java target level: **23**
- Main class: `User.TestLogIn`
- Build system: NetBeans / Apache Ant

Use a JDK compatible with Java 23 to build and run the project as configured.

### 5.2 Included Libraries

The repository includes the following library files:

| Library file | Purpose |
|---|---|
| `lib/javax.mail-1.6.2.jar` | JavaMail API for SMTP email functionality. |
| `lib/activation-1.1.1.jar` | Supporting Activation Framework dependency. |

These dependencies are referenced through the NetBeans project configuration in `nbproject/project.properties`.

---

## 6. System Architecture and Design

APU-ASC is organized into Java packages according to the responsibilities of the system. The application uses a desktop GUI approach in which Swing forms handle user interaction, Java classes implement business operations, and service/helper classes provide reusable functionality.

### 6.1 High-Level Architecture

```text
+------------------------------------------------------+
|                  APU-ASC Desktop App                 |
+------------------------------------------------------+
|                  Java Swing GUI                      |
|                                                      |
| Login / Registration / Customer / Counter /         |
| Technician / Manager / Email Dialog / Notifications  |
+---------------------------+--------------------------+
                            |
                            v
+------------------------------------------------------+
|                Application Logic                     |
|                                                      |
| Authentication | Appointment | Payment | User       |
| Service Mgmt   | Reports     | Feedback | Comments  |
+---------------------------+--------------------------+
                            |
             +--------------+---------------+
             |                              |
             v                              v
+---------------------------+  +-----------------------+
| Reusable Services         |  | OOP Models / Helpers  |
|                           |  |                       |
| EmailService              |  | Notification          |
| NotificationService       |  | Report subclasses     |
| EmailVerification         |  | Data managers         |
+-------------+-------------+  +-----------------------+
              |
              v
+------------------------------------------------------+
|              Local Text-File Storage                 |
|                                                      |
| users.txt | appointments.txt | services.txt         |
| payments.txt | notifications.txt | comments.txt     |
| appointment_feedback.txt | verification_codes.txt   |
+------------------------------------------------------+
```

### 6.2 GUI Layer

The GUI layer is implemented using Java Swing.

It contains:
- `JFrame` windows for the main application screens.
- `JPanel` components for grouping interface sections.
- `JButton` controls for user actions.
- `JTextField` and `JPasswordField` for data entry.
- `JTable` and `DefaultTableModel` for displaying records.
- `JOptionPane` dialogs for confirmation, warning and error messages.
- Event listeners for handling button clicks and other user interactions.

### 6.3 Business Logic Layer

The business logic is implemented through the methods inside the role-specific classes and reusable service/helper classes.

Examples:
- `authenticateUsers()` validates user credentials and role.
- Appointment-management methods create and update appointment records.
- Payment-management methods process payments and generate receipts.
- `NotificationService` creates, saves, retrieves and updates notifications.
- `EmailService` generates verification codes and sends email messages.
- Report classes calculate and prepare report data for display or export.

### 6.4 Data Storage Layer

The application uses local text files rather than a database management system.

The Java file-handling APIs, including `FileReader`, `BufferedReader`, `FileWriter` and `BufferedWriter`, are used to read and write records.

The notification module uses a dedicated `Notification` model to convert records between Java objects and a delimited text-file representation.

---

## 7. Project Directory Structure

The following structure reflects the main files in the supplied repository. NetBeans-generated build files and GUI form files are included in the project but are grouped here by purpose.

```text
Object-Oriented-Development-with-Java-main/
│
└── APU Automotive  Service Centre/
    │
    ├── src/
    │   │
    │   ├── User/
    │   │   ├── TestLogIn.java
    │   │   ├── TestLogIn.form
    │   │   ├── RegisterCustomer.java
    │   │   ├── RegisterCustomer.form
    │   │   ├── ForgetPassword.java
    │   │   ├── ForgetPassword.form
    │   │   ├── EmailService.java
    │   │   ├── EmailVerification.java
    │   │   └── EmailVerificationDialog.java
    │   │
    │   ├── manager/
    │   │   ├── ManagerMainPage.java
    │   │   ├── ManagerMainPage.form
    │   │   ├── UserManagement.java
    │   │   ├── ServiceManagement.java
    │   │   ├── EditPersonal.java
    │   │   ├── FeedbackCommentManagement.java
    │   │   └── ReportsAnalytics.java
    │   │
    │   ├── counter/
    │   │   ├── CounterHomePage.java
    │   │   ├── CounterHomePage.form
    │   │   ├── CounterProfile.java
    │   │   ├── CounterProfile.form
    │   │   ├── AppointmentManagement.java
    │   │   ├── AppointmentManagement.form
    │   │   ├── ManageCustomer.java
    │   │   ├── ManageCustomer.form
    │   │   ├── PaymentManagement.java
    │   │   └── PaymentManagement.form
    │   │
    │   ├── technician/
    │   │   ├── TechnicianHomePage.java
    │   │   ├── TechnicianHomePage.form
    │   │   ├── TechnicianProfile.java
    │   │   ├── TechnicianProfile.form
    │   │   ├── TechnicianAppointments.java
    │   │   ├── TechnicianAppointments.form
    │   │   ├── TechnicianCompletedAppointments.java
    │   │   ├── TechnicianCompletedAppointments.form
    │   │   ├── TechnicianViewComments.java
    │   │   └── TechnicianViewComments.form
    │   │
    │   ├── customer/
    │   │   ├── CustomerHomePage.java
    │   │   ├── CustomerHomePage.form
    │   │   ├── CustomerProfile.java
    │   │   ├── CustomerProfile.form
    │   │   ├── CustomerBookAppointment.java
    │   │   ├── CustomerBookAppointment.form
    │   │   ├── CustomerPayment.java
    │   │   ├── CustomerPayment.form
    │   │   ├── CustomerHistory.java
    │   │   ├── CustomerHistory.form
    │   │   ├── CustomerFeedback.java
    │   │   ├── CustomerFeedback.form
    │   │   ├── CustomerComment.java
    │   │   └── CustomerComment.form
    │   │
    │   ├── Notification/
    │   │   ├── Notification.java
    │   │   ├── NotificationService.java
    │   │   ├── NotificationSender.java
    │   │   ├── NotificationListener.java
    │   │   └── NotificationFrame.java
    │   │
    │   ├── TextFiles/
    │   │   ├── users.txt
    │   │   ├── appointments.txt
    │   │   ├── services.txt
    │   │   ├── payments.txt
    │   │   ├── notifications.txt
    │   │   ├── customer_comment.txt
    │   │   ├── appointment_feedback.txt
    │   │   └── verification_codes.txt
    │   │
    │   └── Receipts/
    │       ├── R001.txt
    │       └── R002.txt
    │
    ├── lib/
    │   ├── javax.mail-1.6.2.jar
    │   └── activation-1.1.1.jar
    │
    ├── nbproject/
    │   ├── project.properties
    │   ├── project.xml
    │   └── build-impl.xml
    │
    ├── build.xml
    ├── manifest.mf
    └── applet.policy
```

### 7.1 Package Responsibilities

| Package / Folder | Responsibility |
|---|---|
| `User/` | Shared authentication, registration, password recovery, email service and email verification. |
| `manager/` | Manager dashboard, user management, service management, feedback/comment management and reports. |
| `counter/` | Appointment operations, customer management, payment processing and Counter Staff profile. |
| `technician/` | Assigned appointments, completed appointments, customer comments and Technician profile. |
| `customer/` | Customer dashboard, booking, payment, history, feedback, comments and profile. |
| `Notification/` | Notification model, service, interfaces and notification window. |
| `TextFiles/` | Local persistent data files. |
| `Receipts/` | Text-based receipt output files. |
| `lib/` | External JavaMail and Activation libraries. |
| `nbproject/` | NetBeans project and build configuration. |

### 7.2 Java Source Files and NetBeans Form Files

Many GUI components have both a `.java` file and a `.form` file.

- The `.java` file contains the Java class, event handlers and application logic.
- The `.form` file stores the NetBeans GUI Builder form definition for the corresponding Swing interface.

Keep both files together when editing or moving a GUI form in NetBeans.

---

## 8. Detailed Module Documentation

### 8.1 User Authentication

**Package:** `User/`

The User package contains the shared account-access functionality used by the different system roles.

#### 8.1.1 `TestLogIn.java` – Login Interface

`TestLogIn` is the main entry point of the application and the login interface for all four roles.

Main responsibilities:
- Accepts an email address and password.
- Provides role-selection radio buttons for Manager, Customer, Counter Staff and Technician.
- Validates that required fields are not empty.
- Checks whether the email exists.
- Checks whether the entered password matches.
- Checks whether the selected role matches the stored account role.
- Checks account activation/verification status.
- Displays appropriate login success or error messages.
- Opens the correct role-specific dashboard after successful authentication.
- Provides navigation to customer registration and forgotten-password functions.
- Provides a Show/Hide password interaction.

The login validation process uses a status-based result so that different conditions can be handled separately, such as successful login, missing email, wrong password, inactive account, incorrect role and empty fields.

#### 8.1.2 `RegisterCustomer.java` – Customer Registration

This class provides the registration form for new customers.

Main responsibilities:
- Collects customer information such as full name, username, email, password and phone number.
- Validates required input fields.
- Validates password requirements.
- Checks whether the email address already exists.
- Generates the next customer/user ID.
- Saves the new customer record to `users.txt`.
- Generates a verification code.
- Stores the verification information.
- Sends a verification email through `EmailService`.
- Opens the email verification dialog.
- Handles registration success, failure and cancellation.

A newly registered account follows the email-verification process before it becomes an active account.

#### 8.1.3 `ForgetPassword.java` – Password Recovery

This class allows a user to recover access to an account when the password is forgotten.

Main responsibilities:
- Accepts the registered email address.
- Checks whether the email exists.
- Generates and sends a verification code.
- Opens the verification process.
- Enables password-entry fields after successful verification.
- Validates the new password.
- Updates the password in the user text file.
- Provides Show/Hide password controls.
- Displays success and error messages.

#### 8.1.4 Authentication Flow

```text
                Application Launch
                       |
                       v
                  Login Screen
                       |
          Enter email, password, role
                       |
                       v
               Validate Input
                       |
              +--------+--------+
              |                 |
           Invalid            Valid
              |                 |
       Display Message          v
                        Check User Record
                                |
                   +------------+------------+
                   |            |            |
                Not Found   Wrong Role    Wrong Password
                   |            |            |
                   +------------+------------+
                                |
                         Display Error
                                |
                         Correct Details
                                |
                                v
                      Check Account Status
                                |
                   +------------+------------+
                   |                         |
                Inactive                   Active
                   |                         |
            Verify Email                    v
                   |                  Open Dashboard
                   v
            Activate Account
                   |
                   v
               Login Again
```

### 8.2 Manager / Administrator

**Package:** `manager/`

The Manager module provides administrative and management functions for the service centre. In this assignment, the Manager is the administrative role responsible for managing staff accounts, service information, feedback and business reports.

#### 8.2.1 `ManagerMainPage.java` – Manager Dashboard

The main interface displayed after a Manager successfully logs in.

Responsibilities:
- Provides navigation to the management sections.
- Provides access to user management.
- Provides access to service management.
- Provides access to feedback and comment management.
- Provides access to reports and analytics.
- Provides access to personal profile editing.
- Provides logout/navigation behaviour.

#### 8.2.2 `UserManagement.java` – Staff User Management

Allows the Manager to manage staff accounts.

The class organizes user records by role, including:
- Manager.
- Technician.
- Counter Staff.

Main operations:
- Loads user records from the user text file.
- Displays records in role-specific tables.
- Searches and retrieves user information.
- Opens an Add User dialog.
- Validates user input.
- Checks duplicate email addresses.
- Generates the next user ID.
- Adds a new user record.
- Edits an existing user record.
- Deletes a selected user record.

#### 8.2.3 `ServiceManagement.java` – Service Management

Allows the Manager to maintain the services offered by the automotive service centre.

Main operations:
- Loads service records.
- Displays service information in a table.
- Searches services by keyword.
- Adds a new service.
- Edits an existing service.
- Deletes a service.
- Generates the next service ID.
- Validates service name, duration and price.
- Updates the service text file.

Service records include information such as service ID, service name, service type, duration, price and status.

#### 8.2.4 `EditPersonal.java` – Manager Profile

Provides the Manager with a profile-editing interface.

It supports updating personal information associated with the Manager's account and provides a way to return to the Manager's main interface.

#### 8.2.5 `FeedbackCommentManagement.java` – Feedback and Comment Management

Provides a common interface for Managers to review feedback and comments submitted through the system.

The implementation uses reusable data-management and display structures to support different record types.

Responsibilities:
- Loads feedback records.
- Loads customer comment records.
- Displays the relevant records in tables.
- Provides search functionality.
- Separates data retrieval from table presentation.
- Allows the Manager to review customer feedback and comments.

The class includes the abstract `DataManager` and `DataDisplayPanel` structures described in the OOP section.

#### 8.2.6 `ReportsAnalytics.java` – Reports and Analytics

Provides the report generation and display interface for management.

The report module includes three main report types:

| Report | Purpose |
|---|---|
| `RevenueReport` | Summarises payment/revenue information for management review. |
| `CustomerAnalyticsReport` | Analyses customer-related activity and feedback information. |
| `PaymentStatusReport` | Summarises payment status information, including completed and pending payment counts. |

Main responsibilities:
- Loads payment records.
- Loads feedback records.
- Loads customer comment records.
- Prepares report data.
- Displays reports using a tabbed interface.
- Calculates report metrics.
- Exports an individual report to CSV.
- Exports all reports to CSV.

The abstract `Report` parent class provides shared report information and CSV export functionality, while the report subclasses implement their own data-generation and table methods.

### 8.3 Counter Staff

**Package:** `counter/`

The Counter Staff module supports the daily operational work at the service centre counter.

#### 8.3.1 `CounterHomePage.java` – Counter Staff Dashboard

The main interface displayed after Counter Staff login.

Responsibilities:
- Provides navigation to appointment management.
- Provides navigation to customer management.
- Provides navigation to payment management.
- Provides access to the Counter Staff profile.
- Displays or refreshes the notification indicator.
- Implements `NotificationListener` so the notification count can be refreshed when notification information changes.

#### 8.3.2 `AppointmentManagement.java` – Appointment Management

This component handles appointment operations performed by Counter Staff.

Main responsibilities:
- Displays appointment records.
- Creates appointments for customers.
- Retrieves appointment details.
- Assigns technicians to appointments.
- Supports technician reassignment.
- Updates appointment information and status.
- Coordinates notification creation for relevant appointment events.

The appointment management workflow connects customer, technician and notification functions.

#### 8.3.3 `ManageCustomer.java` – Customer Management

Allows Counter Staff to view and manage customer records.

Main responsibilities:
- Loads customer records.
- Displays customer information.
- Searches or selects customer records.
- Updates customer account status.
- Changes a customer's status to Active or Inactive.
- Saves the updated record.

#### 8.3.4 `PaymentManagement.java` – Payment Processing

Allows Counter Staff to process customer payments.

Main responsibilities:
- Displays payment-related information.
- Retrieves the relevant appointment/customer information.
- Processes payment records.
- Updates payment status.
- Generates a receipt after successful processing.
- Triggers payment-related notifications where applicable.

Receipt output is stored in the `Receipts/` directory as text files.

#### 8.3.5 `CounterProfile.java` – Counter Staff Profile

Provides the Counter Staff profile interface for viewing and editing personal information.

### 8.4 Technician

**Package:** `technician/`

The Technician module supports appointment execution and service feedback.

#### 8.4.1 `TechnicianHomePage.java` – Technician Dashboard

The main Technician interface.

Responsibilities:
- Provides access to assigned appointments.
- Provides access to completed appointments.
- Provides access to customer comments.
- Provides access to the Technician profile.
- Displays or refreshes the notification indicator.
- Implements `NotificationListener` for notification-count updates.

#### 8.4.2 `TechnicianAppointments.java` – Assigned Appointments

Allows a Technician to view appointments assigned to their account.

Main responsibilities:
- Retrieves the technician identity.
- Loads appointments assigned to that technician.
- Displays appointment details.
- Allows the technician to update appointment status.
- Collects technician feedback when the appointment is completed.
- Saves appointment updates and feedback.
- Sends relevant notifications through `NotificationService`.

#### 8.4.3 `TechnicianCompletedAppointments.java` – Completed Appointments

Displays appointments that have been marked as completed.

This allows Technicians to review previously completed work and its associated appointment information.

#### 8.4.4 `TechnicianViewComments.java` – Customer Comments

Allows Technicians to view comments submitted by customers.

The page retrieves the relevant comment information and displays it for the technician to review.

#### 8.4.5 `TechnicianProfile.java` – Technician Profile

Provides the Technician profile interface for viewing and updating personal information.

### 8.5 Customer

**Package:** `customer/`

The Customer module provides the customer-facing appointment and payment functions.

#### 8.5.1 `CustomerHomePage.java` – Customer Dashboard

The main interface displayed after a Customer logs in.

Responsibilities:
- Provides navigation to appointment booking.
- Provides navigation to payment functions.
- Provides access to appointment and payment history.
- Provides access to feedback and comments.
- Provides access to profile management.
- Displays or refreshes the notification indicator.
- Implements `NotificationListener` for notification-count updates.

#### 8.5.2 `CustomerProfile.java` – Customer Profile

Allows customers to view and edit their personal account information.

#### 8.5.3 `CustomerBookAppointment.java` – Appointment Booking

Allows customers to book an appointment with the automotive service centre.

Main responsibilities:
- Displays available service information.
- Collects appointment information.
- Validates the booking input.
- Creates the appointment record.
- Saves appointment information.
- Triggers a role-based notification to Counter Staff when a booking is made.

#### 8.5.4 `CustomerPayment.java` – Customer Payment Interface

Provides the customer-facing payment interface.

It displays payment-related information and supports the customer's interaction with the payment process. Payment processing and administrative completion are handled through the payment workflow, including the Counter Staff payment management component.

#### 8.5.5 `CustomerHistory.java` – Appointment and Payment History

Allows customers to review their previous appointment and payment records.

#### 8.5.6 `CustomerFeedback.java` – Technician Feedback

Allows customers to view feedback provided by Technicians after service completion.

#### 8.5.7 `CustomerComment.java` – Customer Comments

Allows customers to submit comments related to their appointments.

The comment information is stored for relevant staff and management modules to review.

---

### 8.6 Email Service – LIM JUN WEI

**Package:** `User/`  
**Main files:**
- `EmailService.java`
- `EmailVerification.java`
- `EmailVerificationDialog.java`

The Email Service is an additional feature designed to support account verification and password recovery. It centralizes email configuration, content generation, SMTP session creation, email delivery and verification-code generation.

#### 8.6.1 `EmailService.java` – Central Email Coordinator

`EmailService` is the public entry point used by the rest of the application to perform email-related operations.

Main public methods:

| Method | Responsibility |
|---|---|
| `sendVerificationEmail(toEmail, username, verificationCode)` | Generates the verification email content and sends it to the specified recipient. |
| `generateVerificationCode()` | Generates and returns a verification code. |

The class uses a static shared instance to preserve a common public interface for the existing registration and password recovery code. Internally, it delegates different responsibilities to helper components.

#### 8.6.2 `EmailConfig` – SMTP Configuration

`EmailConfig` stores the email server configuration.

It contains:
- SMTP host.
- SMTP port.
- Sender email address.
- Sender authentication credential.

The `defaultGmailConfig()` method creates a Gmail SMTP configuration using the Gmail SMTP host and TLS submission port.

Separating configuration from email delivery makes the email implementation easier to configure and maintain.

#### 8.6.3 `EmailContentGenerator` – HTML Email Content

Responsible for creating the HTML body of the verification email.

The generated message contains:
- A header identifying APU Automotive Service Centre.
- A personalized greeting using the recipient's username.
- An explanation of the email-verification purpose.
- A visually highlighted verification code.
- Expiry information.
- A footer.

This component separates email presentation/content from SMTP delivery.

#### 8.6.4 `EmailSessionFactory` – JavaMail Session Creation

Responsible for creating the JavaMail `Session` using the supplied email configuration.

It configures:
- SMTP authentication.
- STARTTLS support.
- SMTP host.
- SMTP port.
- SMTP trust configuration.
- Sender authentication through `Authenticator` and `PasswordAuthentication`.

The resulting session is used by the email sender to construct and deliver a message.

#### 8.6.5 `EmailSender` – Actual Email Delivery

Responsible for sending the email message.

The sending process:
1. Creates a JavaMail session through `EmailSessionFactory`.
2. Creates a `MimeMessage`.
3. Sets the sender address.
4. Sets the recipient address.
5. Sets the subject.
6. Sets the HTML email body and character encoding.
7. Sends the message through `Transport.send()`.
8. Returns `true` when sending succeeds or `false` when a `MessagingException` occurs.

#### 8.6.6 `VerificationCodeGenerator` – Verification Code Generation

Generates a code using a UUID-based value and returns the first eight characters in uppercase format.

The generated code is used by the registration and verification process.

#### 8.6.7 `EmailVerification.java` – Verification Record Management

This class manages the storage and validation of verification codes.

Main methods:

| Method | Responsibility |
|---|---|
| `storeVerificationCode(email, verificationCode)` | Stores a verification record with creation/expiry information and pending status. |
| `verifyAccount(email, verificationCode)` | Checks whether the submitted code matches the stored record and is still valid. |
| `activateUserAccount(email)` | Changes the relevant user account from Inactive to Active after successful verification. |
| `isValidVerificationCode(email, code)` | Checks the email, code, expiry and pending verification conditions. |

The verification record includes information such as the email address, code, creation time, expiry time and status. The implementation uses a 24-hour verification validity period as described in the assignment documentation.

#### 8.6.8 `EmailVerificationDialog.java` – Verification User Interface

Provides the Swing dialog through which a user enters a verification code.

Main actions:
- **Verify:** Validates the entered code and activates the account when verification succeeds.
- **Resend Code:** Generates a new code, stores the new verification information and sends a new verification email.
- **Cancel:** Closes or cancels the verification interaction.

The `isVerified()` method allows the calling registration flow to determine whether verification was successful.

#### 8.6.9 Email Verification Workflow

```text
             Customer Registration
                      |
                      v
             Validate Registration
                      |
                      v
              Save User as Inactive
                      |
                      v
       EmailService.generateVerificationCode()
                      |
                      v
       EmailVerification.storeVerificationCode()
                      |
                      v
       EmailService.sendVerificationEmail()
                      |
                      v
             User Receives Email
                      |
                      v
           EmailVerificationDialog
                      |
              Enter Verification Code
                      |
                      v
          EmailVerification.verifyAccount()
                      |
              +-------+-------+
              |               |
            Invalid          Valid
              |               |
       Display Error          v
       / Resend Code   activateUserAccount()
                              |
                              v
                     Account Becomes Active
```

#### 8.6.10 Password Recovery Integration

The same email infrastructure is reused by `ForgetPassword.java`.

The password recovery flow:
1. User enters the registered email address.
2. The system checks whether the account exists.
3. A verification code is generated.
4. The code is sent by email.
5. The user enters the code.
6. The code is validated.
7. The user is allowed to enter a new password after successful verification.
8. The updated password is saved to the user data file.

This reuse avoids implementing a separate SMTP sender for password recovery.

---

### 8.7 Notification Service – NG KIN SHUM

**Package:** `Notification/`  
**Main files:**
- `Notification.java`
- `NotificationService.java`
- `NotificationSender.java`
- `NotificationListener.java`
- `NotificationFrame.java`

The Notification Service is an additional feature that improves communication between Customers, Counter Staff and Technicians. It centralizes notification creation, storage, retrieval, filtering and status management so that different modules can use the same notification mechanism.

#### 8.7.1 `Notification.java` – Notification Data Model

The `Notification` class represents an individual notification record.

Its private attributes are:

| Attribute | Purpose |
|---|---|
| `notificationId` | Unique identifier for the notification. |
| `receiverEmail` | Email address of the individual recipient. A `null` value represents a role-based broadcast. |
| `receiverRole` | Role associated with the recipient or broadcast target. |
| `appointmentId` | Related appointment identifier, where applicable. |
| `message` | Notification message displayed to the user. |
| `status` | Notification status, such as `Unread` or `Read`. |
| `dateTime` | Date and time when the notification was created. |
| `type` | Notification category/type. |

The class provides:
- A default constructor.
- A parameterized constructor.
- Getter methods for notification fields.
- A setter for notification status.
- `toFileString()` to convert an object into a delimited text-file record.
- `fromFileString()` to reconstruct an object from a stored line.

The file representation uses the pipe (`|`) character as a delimiter. This allows the service to store and retrieve notification records without requiring a database.

#### 8.7.2 `NotificationSender.java` – Notification Sending Interface

`NotificationSender` defines the standard methods that a notification-sending class must implement.

| Method | Responsibility |
|---|---|
| `sendToRole(role, message)` | Creates a broadcast notification for users with the specified role. |
| `sendToUser(email, role, message, type)` | Creates a personal notification for a specific user. |

`NotificationService` implements this interface and provides the actual notification creation and storage logic.

This interface allows other modules to call notification operations without depending on the internal file-handling implementation.

#### 8.7.3 `NotificationListener.java` – Notification Update Interface

Defines a callback method:

```java
void onNotificationUpdated();
```

The interface is implemented by:
- `CustomerHomePage`
- `CounterHomePage`
- `TechnicianHomePage`

When notification information changes inside `NotificationFrame`, the frame invokes the listener callback. Each home page then performs its own notification-count refresh.

This provides a common update mechanism while allowing each home page to implement its own response.

#### 8.7.4 `NotificationService.java` – Core Notification Logic

`NotificationService` implements `NotificationSender` and contains the main business logic for notification processing.

**A. Notification Creation**

`createNotification()` creates a new notification object.

It assigns:
- A generated notification ID.
- Recipient email, if the notification is personal.
- Recipient role.
- Appointment ID, where supplied.
- Message.
- Initial status of `Unread`.
- Current date and time.
- Notification type.

**B. Notification ID Generation**

`generateNotificationId()` loads existing notifications, identifies the highest numeric ID and generates the next ID using the format:

```text
N001
N002
N003
...
```

**C. Personal Notification**

`sendToUser()` creates a notification for a specific email address and role.

It is used when a notification should be delivered to one particular user, such as a customer or technician.

**D. Role-Based Broadcast Notification**

`sendToRole()` creates a notification with a null recipient email and the selected recipient role.

This is used when a message should be available to users belonging to a particular role, such as Counter Staff.

**E. Save Notification**

`saveNotification()` appends the notification record to:

```text
src/TextFiles/notifications.txt
```

**F. Load Notifications**

`loadNotifications()` reads the notification file line by line and converts valid records into `Notification` objects using `fromFileString()`.

**G. Recipient Filtering**

`getNotifications(email, role)` retrieves all records and filters them according to the current user.

The filtering rules are:

1. If `receiverEmail` is not null and matches the logged-in user's email, the notification is included as a personal notification.
2. If `receiverEmail` is null and `receiverRole` matches the logged-in user's role, the notification is included as a role-based broadcast.

This ensures that users do not simply see every notification stored in the file.

**H. Mark as Read**

`markAsRead(id)`:
1. Loads the notification records.
2. Finds the selected notification ID.
3. Changes its status to `Read`.
4. Rewrites the notification file with the updated records.

**I. Delete Notification**

`deleteNotification(id)`:
1. Loads all notification records.
2. Excludes the selected notification ID.
3. Rewrites the file using the remaining records.

**J. Rewrite File**

`rewriteFile()` writes the supplied notification list back to `notifications.txt`. It is used by the read-status and deletion operations.

#### 8.7.5 `NotificationFrame.java` – Notification User Interface

`NotificationFrame` is the Swing window used to display and manage notifications.

The constructor receives:
- The logged-in user's email.
- The logged-in user's role.
- A `NotificationListener` object.

It initializes `NotificationService`, creates the interface and loads the relevant notification records.

The notification table displays:

| Column | Displayed information |
|---|---|
| ID | Notification identifier. |
| Message | Notification content. |
| Type | Notification category. |
| Status | Read or Unread status. |
| Date | Notification date and time. |

The table is configured as non-editable so users manage records through the provided actions rather than directly editing table cells.

Available actions:

- **Mark as Read:** Updates the selected notification status.
- **Delete:** Removes the selected notification.
- **Refresh:** Reloads notification records.
- **Back:** Returns to the previous interface and triggers the notification listener update callback.

The interface also checks whether a row is selected before performing actions and displays a message if the user has not selected a notification.

#### 8.7.6 Notification Integration with Other Modules

The Notification Service is shared by multiple role modules.

| Triggering component | Notification use |
|---|---|
| `CustomerBookAppointment.java` | Sends a role-based notification to Counter Staff after a customer books an appointment. |
| `AppointmentManagement.java` | Sends personal notifications related to appointment management and technician assignment. |
| `PaymentManagement.java` | Sends payment-related notifications to the relevant user. |
| `TechnicianAppointments.java` | Sends notifications when the technician updates appointment status or completes work. |
| `CustomerComment.java` | Sends a notification related to customer comment submission. |
| `CustomerHomePage.java` | Displays and refreshes the customer's notification count. |
| `CounterHomePage.java` | Displays and refreshes the Counter Staff notification count. |
| `TechnicianHomePage.java` | Displays and refreshes the Technician notification count. |

#### 8.7.7 Notification Workflow

```text
       Appointment / Payment / Comment Event
                         |
                         v
                 NotificationService
                         |
                         v
                Create Notification
                         |
                         v
                Generate Notification ID
                         |
                         v
                 Set Status = Unread
                         |
                         v
              Save to notifications.txt
                         |
                         v
               User Opens Notification
                         |
                         v
              getNotifications(email, role)
                         |
                         v
                Filter Relevant Records
                         |
                         v
                Display in NotificationFrame
                         |
              +----------+----------+
              |                     |
          Mark as Read            Delete
              |                     |
              v                     v
        Update Status          Remove Record
              |                     |
              +----------+----------+
                         |
                         v
                  Rewrite File
                         |
                         v
              Notify Home Page Listener
                         |
                         v
               Refresh Notification Count
```

#### 8.7.8 Why the Notification Service is Reusable

The notification implementation separates the notification model, service logic, sending contract, listener callback and user interface.

This separation provides several advantages:

- The same service can be called from multiple application modules.
- Notification creation logic is not duplicated in every page.
- Personal and broadcast notifications follow consistent rules.
- Notification storage and retrieval are centralized.
- The interface-based listener reduces direct dependencies between the notification window and individual home pages.
- The notification feature can be extended without rewriting every module that uses it.

---

## 9. Object-Oriented Programming Concepts

The assignment applies the main OOP concepts to improve modularity, reuse and maintainability.

### 9.1 Abstraction

**Main contribution:** LIM JUN WEI  
**Implemented in:** Manager feedback/comment management and reporting structures.

Abstraction hides implementation details and exposes the common operations that other classes need to use.

#### A. `DataManager`

`DataManager` is an abstract parent class used for managing different types of data.

It defines common operations such as:
- `loadData()`
- `getHeaders()`

The child classes provide the specific implementation for loading feedback or comment records.

- `FeedbackManager` loads feedback records.
- `CommentManager` loads customer comment records.

The abstract structure allows both managers to follow a common contract while handling different data formats.

#### B. `DataDisplayPanel`

`DataDisplayPanel` is an abstract parent class for reusable data display components.

It provides common table and search-related behaviour, including:
- Table initialization.
- Search panel initialization.
- Data loading.

The child display panels specialize the data presentation for feedback and comments.

This avoids repeating the same table and search implementation in separate panels.

### 9.2 Interfaces

**Main contribution:** NG KIN SHUM  
**Implemented in:** `Notification/`

Two interfaces are used in the notification module.

#### A. `NotificationSender`

Defines the common methods for sending notifications.

`NotificationService` implements the interface and provides the actual sending and storage logic.

#### B. `NotificationListener`

Defines the callback method `onNotificationUpdated()`.

The following classes implement it:
- `CustomerHomePage`
- `CounterHomePage`
- `TechnicianHomePage`

`NotificationFrame` calls the listener after notification changes so that the relevant home page can refresh its notification count.

### 9.3 Inheritance

**Main contribution:** LIM JUN WEI  
**Implemented in:** Manager reporting classes.

The abstract `Report` class acts as the parent class for the report types.

Child classes include:
- `RevenueReport`
- `CustomerAnalyticsReport`
- `PaymentStatusReport`

The parent class provides shared report information and common CSV export functionality. Each child class implements report-specific operations such as generating data, defining column names and preparing table data.

This reduces code duplication because shared functionality is maintained in the parent class.

### 9.4 Encapsulation

**Main contribution:** CALISE CHEW HUAN QING  
**Demonstrated across:** Technician, Customer, Counter Staff and Notification components.

Encapsulation protects class data by restricting direct access and providing controlled methods for retrieving or modifying information.

The `Notification` class provides a clear example:

- Notification attributes are declared `private`.
- Getter methods provide controlled access to notification information.
- `setStatus()` changes the notification status.
- `toFileString()` and `fromFileString()` control conversion between objects and stored records.

Other modules also use methods to retrieve, validate and update information rather than exposing internal data directly.

Examples include appointment status update methods and profile/input validation methods.

### 9.5 Polymorphism

**Main contribution:** CHAN JIA BAO  
**Demonstrated in:** `NotificationListener`.

Polymorphism allows the same method call to produce different behaviour depending on the implementing object.

`CustomerHomePage`, `CounterHomePage` and `TechnicianHomePage` all implement `NotificationListener`.

Each class provides its own implementation of:

```java
onNotificationUpdated()
```

When `NotificationFrame` calls the listener method, the actual implementation belonging to the relevant home page is executed. Each page can therefore refresh its own notification count using the same callback contract.

### 9.6 OOP Contribution Summary

| OOP concept | Main contributor | Main implementation |
|---|---|---|
| Abstraction | LIM JUN WEI | `DataManager`, `DataDisplayPanel`, report abstraction |
| Interfaces | NG KIN SHUM | `NotificationSender`, `NotificationListener` |
| Inheritance | LIM JUN WEI | `Report` and its report subclasses |
| Encapsulation | CALISE CHEW HUAN QING | Private fields, getters/setters and controlled update methods |
| Polymorphism | CHAN JIA BAO | Different `onNotificationUpdated()` implementations |

---

## 10. Data Storage and File Handling

APU-ASC uses text files for local data persistence. Each file stores records for a particular system entity or function.

| File | Purpose |
|---|---|
| `users.txt` | Stores user account information, including role and account status. |
| `appointments.txt` | Stores appointment records and related assignment/status information. |
| `services.txt` | Stores the services offered by the service centre. |
| `payments.txt` | Stores payment transaction records. |
| `notifications.txt` | Stores personal and role-based notification records. |
| `customer_comment.txt` | Stores comments submitted by customers. |
| `appointment_feedback.txt` | Stores feedback associated with completed appointments. |
| `verification_codes.txt` | Stores email verification information and code status. |
| `Receipts/R001.txt`, `R002.txt` | Example generated receipt files. |

### 10.1 File Reading

The application uses Java file-reading classes such as:
- `FileReader`
- `BufferedReader`

Records are read line by line and processed by the relevant module.

### 10.2 File Writing

The application uses:
- `FileWriter`
- `BufferedWriter`

Depending on the operation, records can be appended to a file or the file can be rewritten with updated information.

### 10.3 Notification File Format

Notification records are converted to a pipe-delimited string:

```text
notificationId|receiverEmail|receiverRole|appointmentId|message|status|dateTime|type
```

Example structure:

```text
N001|customer@example.com|CUSTOMER|A001|Your appointment has been updated|Unread|2026-05-20T10:30|APPOINTMENT
```

The `toFileString()` method creates this representation, while `fromFileString()` reconstructs a `Notification` object from a stored line.

### 10.4 Receipt Storage

After successful payment processing, the system generates receipt output in the `Receipts/` directory.

The supplied repository includes example receipt files:
- `R001.txt`
- `R002.txt`

---

## 11. Main System Workflows

### 11.1 Customer Registration and Email Verification

1. Customer opens the registration form.
2. Customer enters personal and account information.
3. The system validates the input.
4. The system checks whether the email already exists.
5. The new account record is saved with an inactive status.
6. A verification code is generated.
7. Verification information is saved.
8. An email containing the verification code is sent.
9. Customer enters the code in the verification dialog.
10. The system validates the code and its expiry.
11. The account is activated after successful verification.

### 11.2 Appointment Booking and Technician Assignment

1. Customer selects the appointment-booking function.
2. Customer enters the required appointment information.
3. The system validates and saves the appointment.
4. Counter Staff receives a role-based notification.
5. Counter Staff reviews the appointment.
6. Counter Staff assigns a suitable technician.
7. The assigned technician receives a notification.
8. Technician views the assigned appointment.
9. Technician updates the appointment status.
10. Relevant users receive appointment-related notifications.

### 11.3 Appointment Completion and Feedback

1. Technician opens the assigned appointment.
2. Technician performs the service.
3. Technician updates the appointment status to Completed.
4. Technician enters feedback.
5. The system stores the appointment feedback.
6. The customer can view the feedback.
7. The system can notify the customer about the relevant update.

### 11.4 Payment Processing

1. Customer accesses the payment interface.
2. Payment-related information is displayed.
3. Counter Staff processes the payment.
4. The payment record is saved.
5. A receipt is generated after successful processing.
6. A payment-related notification is sent to the relevant user.
7. Payment information can be reviewed through the history/reporting functions.

### 11.5 Notification Management

1. A system event occurs, such as booking, assignment, payment or appointment status update.
2. The relevant module calls `NotificationService`.
3. The service creates a notification record.
4. The record is saved to `notifications.txt`.
5. The recipient opens the notification window.
6. The service filters records using the recipient email and role.
7. The notification table displays the relevant records.
8. The user can mark a notification as read or delete it.
9. The service updates the text file.
10. The home page notification count is refreshed through `NotificationListener`.

### 11.6 Manager Report Generation

1. Manager opens Reports & Analytics.
2. The system loads payment, feedback and comment records.
3. The report module prepares the relevant data.
4. The selected report calculates its report-specific metrics.
5. The report is displayed in the management interface.
6. Manager can export an individual report or all reports to CSV.

---

## 12. Installation and Setup

### 12.1 Prerequisites

Before running the project, install:

- **JDK 23** or a compatible JDK capable of compiling Java source/target level 23.
- **Apache NetBeans IDE** with Java and Ant project support.
- A desktop operating system capable of running Java Swing applications.

The JavaMail and Activation JAR files required by the project are included in the repository under `lib/`.

### 12.2 Download or Clone the Repository

If using Git:

```bash
git clone <repository-url>
```

Replace `<repository-url>` with the actual repository URL.

Alternatively, download and extract the supplied ZIP archive.

### 12.3 Open the NetBeans Project

1. Start Apache NetBeans.
2. Select **File → Open Project**.
3. Browse to the extracted repository.
4. Open the `APU Automotive  Service Centre` folder (the project folder containing `build.xml` and `nbproject/`).
5. Wait for NetBeans to load the Ant project.
6. Confirm that the project libraries are available.

### 12.4 Verify the JDK

The supplied project configuration uses Java source and target level 23.

In NetBeans:
1. Right-click the project.
2. Select **Properties**.
3. Open the **Libraries** or **Sources** section as appropriate.
4. Confirm that the selected Java platform supports Java 23.
5. Confirm that the project references the included JavaMail and Activation JAR files.

### 12.5 Verify the Included Libraries

The project configuration references:

```text
lib/javax.mail-1.6.2.jar
lib/activation-1.1.1.jar
```

If NetBeans reports missing libraries, re-add the JAR files from the project's `lib/` folder through the project Libraries settings.

### 12.6 Verify the Data Files

Ensure that the `src/TextFiles/` directory and its required text files are present.

The application uses relative file paths, including:

```text
src/TextFiles/notifications.txt
```

Run the application with the project directory as the working directory so that these relative paths resolve as intended.

---

## 13. Running the Application

### 13.1 Run Through NetBeans

The configured main class is:

```text
User.TestLogIn
```

To run:
1. Open the project in NetBeans.
2. Ensure the correct JDK and libraries are configured.
3. Right-click the project.
4. Select **Clean and Build**.
5. After a successful build, select **Run Project**.

The application should open the login interface.

### 13.2 Build Using Apache Ant

From the project directory containing `build.xml`, run:

```bash
ant clean
ant jar
```

The exact output location is determined by the supplied Ant/NetBeans build configuration.

### 13.3 Run the Main Class

The configured main class is `User.TestLogIn`. When running outside NetBeans, ensure that the compiled classes and both external JAR dependencies are included in the Java classpath.

### 13.4 Email Configuration Before Running

The email feature requires valid SMTP credentials and an internet connection.

Before testing registration or password recovery:
- Configure a valid sender email account.
- Configure the corresponding SMTP authentication credential securely.
- Confirm that the sender account permits SMTP access.
- Confirm that the network allows outbound SMTP submission.

See [Security and Configuration Notes](#16-security-and-configuration-notes) before using or publishing the project.

---

## 14. Testing and Verification

The assignment report documents functional test scenarios and screenshots for the major system modules.

### 14.1 Authentication Testing

The login test scenarios documented include:
- Empty email/password fields.
- Show and Hide password.
- Wrong role selection.
- Email address not found.
- Incorrect password.
- Inactive/unverified account.
- Successful email verification and login.

Registration and password recovery are also documented through their corresponding functional demonstrations.

### 14.2 Manager Testing

Manager functionality documented in the report includes:
- Manager main page navigation.
- User management.
- Adding, editing and deleting staff records.
- Service management.
- Editing personal profile.
- Viewing feedback and comments.
- Generating management reports.
- Exporting report data.

### 14.3 Counter Staff Testing

Counter Staff functionality documented includes:
- Counter Staff home page.
- Profile management.
- Appointment management.
- Technician assignment.
- Customer management.
- Customer account status updates.
- Payment processing.
- Receipt generation.

### 14.4 Technician Testing

Technician functionality documented includes:
- Technician home page.
- Editing Technician profile.
- Viewing assigned appointments.
- Updating appointment status.
- Viewing completed appointments.
- Viewing customer comments.
- Providing feedback.

### 14.5 Customer Testing

Customer functionality documented includes:
- Customer home page.
- Editing Customer profile.
- Booking appointments.
- Payment interaction.
- Appointment and payment history.
- Viewing technician feedback.
- Submitting customer comments.

### 14.6 Email Service Testing

The assignment report demonstrates:
- SMTP configuration.
- HTML email content generation.
- JavaMail session creation.
- Email sending.
- Verification-code generation.
- Verification-code storage.
- Code validation and expiry checking.
- Account activation.
- Verification dialog actions.
- Resending verification codes.

### 14.7 Notification Service Testing

The assignment report demonstrates:
- Notification data model.
- Notification serialization and reconstruction.
- Personal notification creation.
- Role-based broadcast creation.
- Notification file storage.
- Recipient filtering.
- Notification table display.
- Mark-as-read operation.
- Notification deletion.
- Notification-count refresh through listener callbacks.
- Integration with appointment and payment events.

> The assignment report contains functional demonstrations and screenshots. This README does not claim that an independent automated test suite has been executed. Build and runtime results depend on the local JDK, NetBeans configuration, email credentials and data-file environment.

---

## 15. Known Limitations and Future Enhancements

The following limitations are identified in the assignment report.

### 15.1 Current Limitations

1. **Local text-file storage:** The application stores records in text files instead of a database. This limits scalability, concurrent access and data management capabilities.
2. **Desktop-only application:** The current system is a Java Swing desktop application and is not directly accessible as a web or mobile application.
3. **Manual payment processing:** The payment module does not integrate with an online banking or payment gateway for automatic transaction verification.
4. **Receipt accessibility:** Generated receipts are stored as text files and the customer interface does not provide a dedicated receipt-viewing module.
5. **Configuration and credential management:** Email delivery requires external SMTP configuration and credentials.
6. **Local environment dependency:** Relative file paths mean that the application should be launched from the expected project working directory.

### 15.2 Recommended Future Enhancements

- Replace text-file storage with a relational database such as MySQL.
- Introduce a web-based version to improve accessibility.
- Add a dedicated customer receipt viewing and download page.
- Integrate an online payment gateway with automated payment verification.
- Improve data security and access control.
- Introduce more comprehensive automated testing.
- Add real-time technician scheduling and availability management.
- Improve notification delivery and user communication.

---

## 16. Security and Configuration Notes

**Important:** Review the configuration before sharing this repository publicly or deploying the application.

1. **Email credentials:** The current `EmailService.java` source contains SMTP sender credentials in its initialization code. Do not publish those credentials. Remove the exposed credential from the source, rotate/revoke the corresponding email app password, and move secrets into environment variables or another secure configuration mechanism before sharing the repository.
2. **Account passwords:** The current application uses text-file-based user records. This is an academic implementation and should not be treated as production-grade credential storage. A production system should use secure password hashing and appropriate access controls.
3. **Personal information:** The text files may contain email addresses, phone numbers and other user information. Use dummy records in public repositories and demonstrations.
4. **Verification codes:** Verification records should be protected and should not be exposed in a public repository.
5. **SMTP access:** Use a dedicated sender account and credentials with only the required permissions.
6. **File access:** Ensure that only the application and authorized users can access or modify the local data files.
7. **Input validation:** Continue validating user input before saving records or processing account, appointment and payment operations.

---

## 17. Assignment Documentation Reference

The detailed academic report is titled **GROUP 2 – OODJ Assignment** for CT038-3-2-OODJ.

The report documents the following sections:

| Report section | Content |
|---|---|
| Introduction | Purpose and scope of the APU Automotive Service Centre system. |
| 1.0 Use Case Diagram | Actors and their interactions with the system. |
| 2.0 Class Diagram | Classes, attributes, methods and relationships. |
| 3.1 User | Login, customer registration and forgotten password. |
| 3.2 Manager | Dashboard, user management, service management, profile, feedback/comments and reports. |
| 3.3 Counter Staff | Dashboard, profile, appointment management, customer management and payment management. |
| 3.4 Technician | Dashboard, profile, assigned appointments, completed appointments and customer comments. |
| 3.5 Customer | Dashboard, profile, appointment booking, payment, history, feedback and comments. |
| 4.0 OOP Concepts | Abstraction, interfaces, inheritance, encapsulation and polymorphism. |
| 5.1 Email System | Email configuration, content generation, SMTP sending, verification-code generation and account verification. |
| 5.2 Notification | Notification data model, sending, filtering, UI, status management and integration. |
| Conclusion | Project outcomes, limitations and future recommendations. |
| Workload Matrix | Individual member contributions. |

### 17.1 Team Workload Matrix

| Member | Work documented in the assignment |
|---|---|
| LIM JUN WEI | Use Case Diagram; Class Diagram; User; Manager; Abstraction; Inheritance; Email System |
| CALISE CHEW HUAN QING | Technician; Encapsulation |
| CHAN JIA BAO | Video Editing; Customer; Polymorphism |
| NG KIN SHUM | Introduction; Counter Staff; Interfaces; Notification; Conclusion |

---

## Project Summary

APU Automotive Service Centre is a Java Swing desktop application that brings together the main operational activities of an automotive service centre. It supports four user roles—Customer, Counter Staff, Technician and Manager—with functions for authentication, appointment booking and assignment, payment processing, customer management, technician feedback, reporting and notifications.

The project demonstrates the application of Object-Oriented Development through abstraction, interfaces, inheritance, encapsulation and polymorphism. It also includes two reusable supporting features: the **Email Service**, contributed by LIM JUN WEI, and the **Notification Service**, contributed by NG KIN SHUM. Together, these components improve account verification, password recovery and communication between the different user roles.

**Developed as a group assignment for CT038-3-2-OODJ – Object-Oriented Development with Java, Asia Pacific University of Technology & Innovation, 2026.**
