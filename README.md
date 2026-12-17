# Learning Management System (LMS)

## Project Description
The Learning Management System (LMS) is a web-based application designed to streamline educational workflows. It addresses the challenges of disorganized course materials, manual grading systems, and fragmented communication between educators and students. 

## Target Users/Stakeholders
* **Administrators:** Manage system configurations, user accounts, and institutional data.
* **Teachers/Instructors:** Create courses, publish learning materials, manage assignments, and grade submissions.
* **Students:** Enroll in courses, access educational content, submit assignments, and track academic progress.

## Objectives
* Provide a centralized digital hub for comprehensive course administration.
* Automate grading operations and assessment tracking to reduce manual workloads.
* Enhance teacher-student collaboration through structured communication modules.

## Key Features
* **User Authentication & Role Management:** Secure login access tailored for Admins, Teachers, and Students.
* **Course & Content Management:** Tools for uploading lectures, syllabi, and multi-media learning resources.
* **Assignment & Evaluation Module:** Digital submission portals equipped with automated or manual grading criteria.

## Technology Stack
* **Language:** Java
* **Architecture:** Object-Oriented Design (OOD)

## Project Structure
```text
├── diagrams/
│   ├── Activity Diagram LMS.drawio.png
│   ├── Admin Sequence Diagram.png
│   ├── Class Diagram LMS.jpg
│   ├── Student Sequence Diagram.png
│   ├── Teacher Sequence Diagram.png
│   └── Use Case LMS.png
├── docs/
├── lms/
├── src/
└── README.md
```

## Setup/Execution Instructions
1. Clone the repository: `git clone https://github.com`
2. Navigate to the project root folder.
3. Open the project files using a Java-supported Integrated Development Environment (IDE) such as IntelliJ IDEA or Eclipse.

## UML Diagrams

### Use Case Diagram
![Use Case Diagram](diagrams/Use%20Case%20LMS.png)

### Class Diagram
![Class Diagram](diagrams/Class%20Diagram%20LMS.jpg)

### Sequence Diagrams
#### Admin Workflow
![Admin Sequence Diagram](diagrams/Admin%20Sequence%20Diagram.png)

#### Teacher Workflow
![Teacher Sequence Diagram](diagrams/Teacher%20Sequence%20Diagram.png)

#### Student Workflow
![Student Sequence Diagram](diagrams/Student%20Sequence%20Diagram.png)

### Activity Diagram
![Activity Diagram](diagrams/Activity%20Diagram%20LMS.drawio.png)

<h2 align="center">User Interface</h2>
<h3 align="center">Admin Portal</h3>

<p align="center">
  <img src="User%20Interface/Admin%20Portal.png" alt="Admin Portal" width="500" />
</p>
### System Demonstration
**Discussion:** Let's move into the system demonstration. I will begin by showing the login and authentication process, specifically for the Admin role. Here you can see the Java GUI I built for the LMS User Login. In the background, this connects directly to our Object-Oriented design.
## User Interface


<h3 align="center">Admin Dashboard</h3>
<p align="center">
  <img src="User%20Interface/Admin%20Dashboard.png" alt="Admin Dashboard" width="500" />
</p>

Now that we are successfully authenticated, the system routes us to the Admin Dashboard. As you can see at the top, it dynamically displays the user's data: 'Welcome, Admin: Admin Alex (A3001)’. This is a perfect example of Inheritance and Polymorphism in action. The system took the generic User object that logged in, recognized that its specific type is an Admin (a subclass of User), and dynamically generated this specific administrative view. If a Student had logged in, they would see a completely different dashboard, even though the login process is the same. Furthermore, the name 'Admin Alex' and the ID 'A3001' are being retrieved using Encapsulation. The dashboard accesses these private variables through secure getter methods from the User class, ensuring the data remains protected.

<p align="center">
  <img src="User%20Interface/welcome%20Admin%20Alex.png" alt="Welcome Admin Alex" width="500" />
</p>


<div align="center">
  <img src="User%20Interface/Admin%20Dashboard.png" alt="Admin Class Link Prompt" width="650">
  <br><br>
  <img src="User%20Interface/Admin%20Class%20Link.png" alt="Admin Class Link Details" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Let's look at the interactive features provided to the Admin. First, the <b>'Copy Link'</b> button. When clicked, it triggers an event listener that utilizes Java’s <code>Toolkit</code> and <code>Clipboard</code> classes to copy the class link to the system clipboard. Next is the <b>'Open Link'</b> button. This uses Java's <code>Desktop</code> class to interact with the host operating system and launch the link in the default web browser.
    </td>
  </tr>
</table>
</p>




