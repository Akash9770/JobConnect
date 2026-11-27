# JobConnect – Online Job Portal

## 📌 Project Overview

**JobConnect** is a role-based online job portal developed using **HTML, CSS, Java Servlets, JDBC, Oracle Database, and Apache Tomcat**.

The application connects three types of users:

- **Job Seeker**
- **Recruiter**
- **Administrator**

Job seekers can search and apply for jobs, recruiters can post jobs and manage applicants, and administrators can manage users, jobs, and applications.

---

## 🎯 Objectives

The main objectives of JobConnect are:

- Provide an online platform for job searching.
- Allow job seekers to apply for jobs online.
- Allow users to track their applications.
- Allow recruiters to post job vacancies.
- Allow recruiters to view and manage applicants.
- Allow administrators to manage users.
- Allow administrators to manage jobs.
- Allow administrators to manage applications.
- Provide role-based access to different modules.
- Store application data securely in an Oracle database.

---

## 👥 User Roles

### 👨‍💻 Job Seeker

A Job Seeker can:

- Register an account
- Login
- View available jobs
- Search jobs by keyword
- Search jobs by location
- Search jobs by experience
- View job details
- Apply for jobs
- Prevent duplicate applications
- View submitted applications
- Track application status
- Logout

### 🏢 Recruiter

A Recruiter can:

- Login
- View recruiter dashboard
- Post new jobs
- Manage posted jobs
- View applicants
- Review applications
- Update applicant status
- Logout

### 👨‍💼 Administrator

An Administrator can:

- Login
- View admin dashboard
- Manage users
- Activate/deactivate users
- Manage jobs
- Activate/close jobs
- Manage applications
- Update application status
- Monitor the complete system

---

## 🛠️ Technology Stack

| Technology | Usage |
|---|---|
| HTML5 | Frontend structure |
| CSS3 | Frontend styling |
| Java | Backend programming |
| Java Servlets | Server-side processing |
| JDBC | Database connectivity |
| Oracle Database | Data storage |
| Apache Tomcat 10.1 | Web server |
| Eclipse IDE | Development environment |
| Oracle JDBC Driver | Oracle connectivity |

---

## 🏗️ System Architecture

```text
                    JOBCONNECT
                        |
                        v
                +----------------+
                |    Browser     |
                |   HTML + CSS   |
                +-------+--------+
                        |
                        v
                +----------------+
                | Apache Tomcat  |
                | Java Servlets  |
                +-------+--------+
                        |
                        v
                +----------------+
                |      JDBC      |
                +-------+--------+
                        |
                        v
                +----------------+
                | Oracle Database|
                +----------------+
```

---

## 📂 Project Structure

```text
JobConnect1
│
├── src
│   └── main
│       ├── java
│       │   └── com
│       │       └── jobconnect
│       │           │
│       │           ├── DBConnection.java
│       │           │
│       │           └── servlet
│       │               ├── RegisterServlet.java
│       │               ├── LoginServlet.java
│       │               ├── LogoutServlet.java
│       │               ├── AuthenticationFilter.java
│       │               ├── JobServlet.java
│       │               ├── ApplyJobServlet.java
│       │               ├── ApplicationServlet.java
│       │               ├── JobSeekerDashboardServlet.java
│       │               ├── RecruiterDashboardServlet.java
│       │               ├── PostJobServlet.java
│       │               ├── ManageJobsServlet.java
│       │               ├── ApplicantsServlet.java
│       │               ├── UpdateApplicationServlet.java
│       │               ├── AdminDashboardServlet.java
│       │               ├── ManageUsersServlet.java
│       │               ├── UpdateUserStatusServlet.java
│       │               ├── AdminJobsServlet.java
│       │               ├── UpdateJobStatusServlet.java
│       │               ├── ManageApplicationsServlet.java
│       │               └── UpdateApplicationStatusAdminServlet.java
│       │
│       └── webapp
│           ├── index.html
│           ├── register.html
│           ├── login.html
│           ├── jobs.html
│           ├── job-details.html
│           ├── dashboard.html
│           ├── applications.html
│           ├── recruiter-dashboard.html
│           ├── post-job.html
│           ├── manage-jobs.html
│           ├── applicants.html
│           ├── admin-dashboard.html
│           ├── manage-users.html
│           ├── admin-jobs.html
│           ├── manage-applications.html
│           │
│           └── WEB-INF
│               └── lib
│                   └── ojdbc11.jar
│
├── README.md
└── .gitignore
```

---

## 🗄️ Database Design

JobConnect uses **Oracle Database** for storing users, jobs, and applications.

### USERS Table

```text
USERS
--------------------------------
USER_ID
FIRST_NAME
LAST_NAME
EMAIL
PHONE
PASSWORD
ACCOUNT_TYPE
STATUS
```

Account types:

```text
Job Seeker
Recruiter
Admin
```

---

### JOBS1 Table

```text
JOBS1
--------------------------------
JOB_ID
JOB_TITLE
COMPANY_NAME
LOCATION
SALARY
EXPERIENCE
SKILLS
DESCRIPTION
RECRUITER_ID
STATUS
POSTED_DATE
```

Job status:

```text
Active
Closed
```

---

### APPLICATIONS Table

```text
APPLICATIONS
--------------------------------
APPLICATION_ID
USER_ID
JOB_ID
APPLIED_DATE
STATUS
```

Application status:

```text
Applied
Under Review
Shortlisted
Selected
Rejected
```

---

## 🔗 Database Relationships

```text
              USERS
                |
                | USER_ID
                v
          APPLICATIONS
                |
                | JOB_ID
                v
              JOBS1
```

Relationships:

- `APPLICATIONS.USER_ID` references `USERS.USER_ID`.
- `APPLICATIONS.JOB_ID` references `JOBS1.JOB_ID`.
- One user can submit multiple applications.
- One job can receive multiple applications.
- A user cannot apply for the same job more than once.

---

## 🔐 Authentication & Security

JobConnect uses **session-based authentication**.

### Login Flow

```text
User Login
     |
     v
Validate Email & Password
     |
     v
Check Account Status
     |
     v
Create Session
     |
     v
Identify Account Type
     |
     v
Redirect to Dashboard
```

Dashboard routing:

```text
Job Seeker
     |
     v
JobSeekerDashboardServlet


Recruiter
     |
     v
RecruiterDashboardServlet


Admin
     |
     v
AdminDashboardServlet
```

### Authentication Filter

Protected servlet URLs are checked using `AuthenticationFilter`.

```text
Protected Page
      |
      v
Check Session
      |
      +---- Session exists ----> Continue
      |
      +---- No Session --------> Redirect to index.html
```

---

## 🔎 Job Search

Job seekers can search jobs using:

- Keyword
- Location
- Experience

Example:

```text
Keyword    : Java
Location   : Pune
Experience : Fresher
```

The application retrieves matching jobs from the Oracle database.

---

## 📝 Job Application Workflow

```text
Job Seeker
     |
     v
View Jobs
     |
     v
Select Job
     |
     v
Apply Now
     |
     v
Check Login Session
     |
     v
Check Duplicate Application
     |
     v
Save Application
     |
     v
Status = Applied
```

The system prevents duplicate applications for the same user and job.

---

## 👔 Recruiter Workflow

```text
Recruiter Login
       |
       v
Recruiter Dashboard
       |
       v
Post New Job
       |
       v
Store Job in JOBS1
       |
       v
View Applicants
       |
       v
Review Application
       |
       v
Update Application Status
```

Recruiters can update application status to:

```text
Applied
Under Review
Shortlisted
Selected
Rejected
```

---

## 👨‍💼 Admin Workflow

```text
Admin Login
     |
     v
Admin Dashboard
     |
     +----------------------+
     |          |           |
     v          v           v
 Manage      Manage      Manage
 Users        Jobs     Applications
     |          |           |
     v          v           v
Activate/    Active/     Update
Deactivate    Closed     Status
```

---

## 📊 Main Modules

### Authentication Module

- User Registration
- User Login
- Logout
- Session Management
- Authentication Filter

### Job Seeker Module

- Job Seeker Dashboard
- Job Search
- Job Details
- Job Application
- My Applications
- Application Status Tracking

### Recruiter Module

- Recruiter Dashboard
- Post Job
- Manage Jobs
- View Applicants
- Update Application Status

### Admin Module

- Admin Dashboard
- Manage Users
- Update User Status
- Manage Jobs
- Update Job Status
- Manage Applications
- Update Application Status

---

## 🧪 Testing

### Job Seeker Testing

The following functions were tested:

- Registration
- Login
- Dashboard
- Job listing
- Keyword search
- Location search
- Experience search
- Combined search
- Job application
- Duplicate application prevention
- My Applications
- Application status
- Logout
- Protected page access

### Recruiter Testing

- Recruiter login
- Recruiter dashboard
- Post job
- Manage jobs
- View applicants
- Update applicant status
- Logout

### Admin Testing

- Admin login
- Admin dashboard
- Manage users
- Activate/deactivate users
- Manage jobs
- Activate/close jobs
- Manage applications
- Update application status
- Logout

---

## ⚙️ Installation & Setup

### 1. Install Required Software

Install the following:

- JDK
- Eclipse IDE
- Apache Tomcat 10.1
- Oracle Database
- Oracle SQL Developer

### 2. Create Dynamic Web Project

Create a Dynamic Web Project:

```text
Project Name: JobConnect1
Server: Apache Tomcat 10.1
```

### 3. Configure Oracle Database

Create the required tables:

```text
USERS
JOBS1
APPLICATIONS
```

Also create the required:

- Sequences
- Triggers
- Primary keys
- Foreign keys
- Unique constraints

### 4. Add Oracle JDBC Driver

Add:

```text
ojdbc11.jar
```

inside:

```text
WEB-INF/lib
```

### 5. Configure Database Connection

Update `DBConnection.java` with your own Oracle credentials.

Example:

```java
private static final String URL =
    "jdbc:oracle:thin:@localhost:1521:xe";

private static final String USERNAME = "SYSTEM";

private static final String PASSWORD =
    "YOUR_ORACLE_PASSWORD";
```

**Do not commit your real database password to GitHub.**

### 6. Start Tomcat

Run the application using:

```text
Apache Tomcat 10.1
```

Then open JobConnect in your browser.

---

## 🚀 How to Run

1. Open `JobConnect1` in Eclipse.
2. Make sure Oracle Database is running.
3. Verify the Oracle JDBC driver.
4. Verify the database connection.
5. Configure Apache Tomcat 10.1.
6. Clean and build the project.
7. Start Tomcat.
8. Open the JobConnect application.
9. Register or login.
10. Use the appropriate dashboard according to the account type.

---

## 🔄 Complete Application Workflow

```text
                       JOBCONNECT
                           |
                           v
                    Login / Register
                           |
          +----------------+----------------+
          |                |                |
          v                v                v
      Job Seeker       Recruiter          Admin
          |                |                |
          v                v                v
      Search Jobs       Post Jobs       Manage Users
          |                |                |
          v                v                v
        Apply          Applicants       Manage Jobs
          |                |                |
          v                v                v
   Applications       Update Status    Applications
          |                |                |
          +----------------+----------------+
                           |
                           v
                    Oracle Database
```

---

## 🔮 Future Enhancements

Future versions of JobConnect can include:

- Password hashing
- Email notifications
- Resume upload
- Forgot password functionality
- Advanced job filtering
- Pagination
- Job recommendation system
- Application analytics
- Recruiter company profiles
- REST API integration
- Responsive mobile interface
- Cloud deployment
- AI-based job recommendations

---

## 🎓 Learning Outcomes

This project provided practical experience with:

- HTML
- CSS
- Java
- Java Servlets
- JDBC
- Oracle SQL
- Database design
- CRUD operations
- SQL joins
- Prepared statements
- Session management
- Authentication
- Role-based access control
- Apache Tomcat
- Eclipse Dynamic Web Projects
- Full-stack web application development

---

## 👨‍💻 Project Information

**Project Name:** JobConnect – Online Job Portal

**Project Type:** Web Application

**Frontend:** HTML5, CSS3

**Backend:** Java Servlets

**Database:** Oracle Database

**Database Connectivity:** JDBC

**Server:** Apache Tomcat 10.1

**IDE:** Eclipse

---

## 📄 License

This project is developed for educational and academic purposes.