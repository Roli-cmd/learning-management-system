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

<h2 align="center">UI Design Screenshots</h2>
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




<div align="center">
## Input Class Link (Admin)

<div align="center">
  <img src="User%20Interface/input%20class%20link.png" alt="Input Class Link" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      I am now going to demonstrate the <b>'View Class Link'</b> functionality. As an Admin, I need to be able to retrieve course links without being formally enrolled in the class, unlike a student. When I click the button, it triggers an action listener that calls <code>JoinClasses.openClassLinkAsAdmin()</code>. Continuing from the Admin Dashboard, I have entered the Course ID <b>'C101'</b>. The system has successfully queried the database and is now displaying the <b>Course Details</b> dialog.
    </td>
  </tr>
</table>
 <br>
  <img src="User%20Interface/Admin%20Class%20Link.png" alt="Admin Class Link Details" width="500">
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

## Teacher Portal Workflow

<div align="center">
  <img src="User%20Interface/teacher%20portal.png" alt="teacher portal.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Next, let's demonstrate the <b>Teacher Portal</b> workflow. Starting from the shared LMS User Login GUI, I enter the faculty credentials using <code>smith@univ.edu</code> and click <b>Login</b>. Behind the scenes, our authentication controller validates the credentials and returns a generic <code>User</code> reference. Because of Inheritance and Polymorphism, the application identifies the runtime type as a <code>Teacher</code> subclass and dynamically routes the session to the Teacher Portal rather than the Admin or Student view.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/input%20join%20class.png" alt="input join class.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Screen recording showing the <b>"LMS - Teacher Portal (Dr. Smith)"</b>. The user clicks the orange <b>"Join Class"</b> button, which triggers the input dialog shown in the image. The mouse hovers over the input field. Here we see the result of the Teacher clicking the <b>'Join Class'</b> button. Dr. Smith entered the Course ID <b>'C101'</b>. The system has processed this request and is now displaying the <b>Course Details</b> dialog.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/joined%20class.png" alt="joined class.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      You might notice this dialog looks identical to the one we saw in the Admin dashboard, and that is by design. This highlights a core Object-Oriented principle: <b>Code Reusability</b>. Instead of hardcoding a new popup window for Teachers, we reused the exact same <code>Course.showClassLinkDialog()</code> method. The UI remains consistent across roles, which improves user experience, while the heavy lifting is handled by the backend.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/link%20copy.png" alt="link copy.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      To make the user experience as seamless as possible, we provided a <b>'Copy Link'</b> button. Let's click it now. As soon as the button is clicked, you can see a secondary popup confirming that the <b>'Link copied to clipboard!'</b>. Notice that this entire interaction is handled within the shared <code>Course.showClassLinkDialog()</code> method. Because this method is completely self-contained, we don't have to write custom clipboard logic in the Teacher, Student, and Admin classes. This separation of concerns keeps the codebase clean, maintainable, and adheres to the <b>DRY—Don't Repeat Yourself—</b>principle.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/edit%20class%20link.png" alt="edit class link.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Moving down the Teacher Portal, we have the <b>'Edit Class Link'</b> feature. This is essential for instructors, as it allows them to update a Zoom, Teams, or Google Meet link if the original URL expires or changes. I'll click the button, which prompts me to enter the Course ID or Course Code. Let's enter <code>'c101'</code>. From a Software Design perspective, this slide highlights <b>Access Control and Authorization</b>. In a multi-teacher system, it's critical that Dr. Smith cannot edit the class link for a course owned by a different instructor.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/input%20link.png" alt="input link.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      After entering the Course ID on the previous screen, the system verified that Dr. Smith is the assigned instructor. Now, we are presented with this input dialog. Notice that the title dynamically updates to show the specific course we are editing: <b>'Object-Oriented Programming [C101]'</b>. This highlights <b>OOSD Principles &amp; User Experience (Dynamic Pre-filling)</b>. From a design perspective, look at the text field. It is <b>pre-filled</b> with the current class link that was just pulled directly from the MySQL database. This is a deliberate User Experience choice. Instead of forcing the instructor to type out the entire URL from scratch, they can simply edit or append to the existing link. This dynamic data population ensures the UI reflects the exact state of the database at all times.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/teacher%20main%20portal.png" alt="teacher main portal.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      As you can see, clicking <b>'Cancel'</b> immediately dismisses the popup and safely returns us to the main Teacher Portal. From an Object-Oriented Design perspective, this demonstrates robust <b>State Management</b>. When the user clicks Cancel, the <code>JOptionPane</code> returns a <code>null</code> value. Our code uses a conditional check—<code>if (newLink != null)</code>—to intercept this. Because the value is <code>null</code>, the system completely skips the <code>updateLink</code> database transaction. This ensures that no accidental data overwrites occur and maintains <b>data integrity</b>.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/Upload%20Material.png" alt="Upload Material.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Next, let's look at the <b>'Upload Course Material'</b> feature. Instructors need a way to distribute syllabi, lecture slides, and reading materials to their students. When I click the button, an input dialog prompts me for the Course ID. I'll enter <code>'c101'</code>. From an Object-Oriented Design perspective, this step highlights <b>Code Reusability</b> and the <b>Separation of Concerns</b>. When I hit <b>OK</b>, the system verifies the course exists and then launches a separate window called the <code>ManageMaterialsFrame</code>. We designed this frame to be completely decoupled from the main Teacher Portal. In fact, we reuse this exact same <code>ManageMaterialsFrame</code> in the Admin dashboard as well. This means we only had to write the material management UI and database logic once, adhering to the <b>DRY principle</b>.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/upload%20material%20UI.png" alt="upload material UI.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      After entering the Course ID from the Teacher Portal, we are now presented with the <b>Manage Course Materials</b> window for <b>'Object-Oriented Programming'</b>. From an Object-Oriented Design perspective, this window demonstrates the <b>Model-View-Controller (MVC) pattern</b>. The <code>DefaultTableModel</code> acts as our model, holding the data, while the <code>JTable</code> acts as the view. Notice that the <code>DefaultTableModel</code> is specifically configured so that <code>isCellEditable</code> returns <code>false</code>. This encapsulates our data integrity—users can't accidentally click a cell and modify the text on the screen; any changes must go through the proper database channels.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/input%20material.png" alt="input material.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Let's demonstrate the file upload workflow. From the Manage Materials window, I will click <b>'Upload New Material'</b>. Immediately, the system initiates a step-by-step data collection process, starting with this prompt for the Material Title. From a Software Design perspective, notice the text inside the dialog: <b>'Course: Object-Oriented Programming [C101]'</b>. This is <b>Dynamic Context</b>. The <code>ManageMaterialsFrame</code> passed the specific <code>courseId</code> and <code>courseName</code> into the <code>UploadMaterial</code> class. By displaying this, we ensure the instructor knows exactly which course they are uploading to, preventing accidental uploads to the wrong class. This is a crucial User Experience consideration.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/select%20material.png" alt="select material.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      After entering the material title in the previous step, the system advances to the next part of the workflow: selecting the <b>Material Type</b>. As you can see, instead of a free-text input field, the system provides a dropdown menu containing specific, pre-defined file formats like PDF, DOCX, and PPTX. From a Software Design perspective, this dropdown is a deliberate choice to enforce <b>Data Integrity</b>. If we allowed the user to type anything they wanted, we could end up with inconsistent database entries—like someone typing 'PowerPoint' instead of 'PPTX'. By passing a predefined array of Strings into the <code>JOptionPane.showInputDialog</code> method, we encapsulate the valid inputs. The user is restricted to selecting only the correct formats, which maintains a clean and standardized database.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/enter%20material.png" alt="enter material.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Continuing our sequential upload workflow, after providing the Title and selecting the Material Type, the system now prompts the instructor to enter an optional <b>Description</b>. I'll type in <code>'OOP Part 1'</code> to give students a brief overview of what this material covers. From an Object-Oriented Design and software engineering perspective, this dialog is a great example of <b>Defensive Programming</b>. Notice the prompt explicitly says the description is <b>optional</b>.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/selected%20material.png" alt="selected material.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Finally, we reach the last step of our upload workflow: the <b>File Selection</b> dialog. As you can see, the system has launched a <code>JFileChooser</code>. I will navigate to my Downloads folder and select <code>'OOP 1.pptx'</code>, then click <b>'Open'</b>. From a Software Design perspective, notice the <b>'Files of Type'</b> dropdown at the bottom. It says <code>'PowerPoint (*.pptx)'</code>. Remember in the previous step when we selected <code>'PPTX'</code> from the dropdown? The code dynamically used that choice to apply a <code>FileNameExtensionFilter</code> to this file chooser. This is brilliant UX because it hides all irrelevant files, preventing the user from accidentally selecting a PDF or an image.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/view%20material.png" alt="view material.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Let's demonstrate the <b>'View / Download File'</b> functionality. I'll select the latest <code>'OOP Part 1'</code> presentation and click the button. Once the bytes are retrieved, Java cannot open them directly from memory. So, the code creates a temporary file on the local hard drive using <code>File.createTempFile()</code>. It sanitizes the title so it's safe for a filename, and writes the byte array to this temp file using <code>Files.write()</code>.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/cretae%20assignment.png" alt="cretae assignment.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      In this module, we are managing the <b>Assignment Blueprints</b> for Dr. Smith. The <code>JTable</code> displays all existing assignments linked to her Teacher ID, showing the Due Date, Course, and whether a reference file is attached. Let's create a new one by clicking the <b>'Add Assignment'</b> button.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/ass%20details.png" alt="ass_details.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      After clicking <b>'Add Assignment'</b> from the previous table, the system launches this custom form instead of a simple text prompt. We created this custom <code>JDialog</code> to allow instructors to input multiple data points simultaneously, providing a much cleaner user experience than four sequential pop-ups. From a Software Design perspective, notice that certain fields are pre-filled. The <b>Course ID</b> is already set to <code>'C101'</code>, because the system inherits the context of the course we were just managing. The <b>Assignment ID</b> is auto-generated—in this case, <code>'ASG11'</code>. This is a deliberate OOSD design choice to prevent primary key collisions in the database. By generating the ID programmatically based on the current system state, we guarantee uniqueness and take the burden off the user.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/ass%20ID.png" alt="ass ID.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Here we are back in the <b>Create Assignment Blueprint</b> form. I have now completely filled out all the necessary details for a new assignment. Let's quickly review the data I've entered before I hit <b>OK</b>. Notice the <b>Assignment ID</b> has been auto-generated as <code>'ASG47'</code>. This is a design choice to ensure primary key uniqueness in our database. The <b>Course ID</b> is automatically pre-filled with <code>'C101'</code> because this form inherits the context of the course we were just managing in the background. The <b>Title</b> is set to <code>'OOP 1'</code>, and I've added a specific description. Encapsulating all these inputs within this custom <code>JDialog</code> ensures the data remains secure until we are ready to send it to the database.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/ass%20success.png" alt="ass success.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      After clicking <b>OK</b> on the assignment creation form, we are immediately presented with this <b>Success Confirmation</b> dialog. This is a critical User Experience feature. Instead of leaving the user guessing if the form submission worked, the system provides immediate, visual feedback. This also highlights the <b>Event-Driven Architecture</b> of Java Swing. Once the database confirms the insert, the <code>UploadAssignment</code> class fires off this <code>JOptionPane</code>. When I click <b>'OK'</b> to dismiss this message, it triggers a crucial follow-up action in the background. The system automatically calls the <code>loadData()</code> method on the main <code>JTable</code>.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/back%20menu%20teacher.png" alt="back menu teacher.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      The final feature in the Teacher Portal is the <b>'Grade Student Submission'</b> module. I'll click the button, and the system immediately launches this custom grading dashboard.
    </td>
  </tr>
</table>


<div align="center">
  <img src="User%20Interface/grade%20submission%20UI.png" alt="grade submission UI.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Here we are in the <b>Grading Dashboard</b>. The table dynamically lists all student enrollments. I will select this student, <code>ST01</code>, who currently has an <code>89.00</code> in Course <code>C102</code>. To modify this, I'll click <b>'Grade Selected Student'</b>.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/grade%20submit%20details.png" alt="grade submit details.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      When the grading form opens, notice a key User Experience and Data Integrity feature: the <b>Student ID</b> and <b>Course ID</b> fields are pre-filled and set to <code>setEditable(false)</code>. This is a deliberate Object-Oriented Design choice. It prevents the instructor from accidentally changing the student ID and saving a grade to the wrong person. The form automatically finds the current row, pre-filling the existing grade (<code>89.00</code>) and feedback, allowing for seamless edits.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/success%20confirmation.png" alt="success confirmation.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      After clicking <b>OK</b> on the grade editing form, the system instantly validates the input, executes the database transaction, and presents this <b>Success Confirmation</b> dialog. It dynamically pulls the student's ID and the formatted score to provide immediate, clear feedback to the instructor.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/student%20portal.png" alt="student portal.png" width="650">
</div>
<table align="center" width="650">
  <tr>
    <td align="justify">
      Welcome to the <b>Student Portal</b>. Everything begins here at the <b>LMS - User Login</b> screen. To access the system, a student enters their institutional email and password. I'll click the customized orange <b>'Login'</b> button to authenticate. From a Software Design perspective, this window demonstrates two core OOSD principles. First, <b>Inheritance</b>. The <code>LoginFrame</code> class extends our abstract <code>BaseFrame</code> class. This means it automatically inherits standard window behaviors, sizes, and layout configurations, reducing code duplication. Second, <b>Encapsulation</b>. Notice the password field masks the characters with dots. We use Java Swing's <code>JPasswordField</code> component, and the <code>getPassword()</code> method retrieves the characters as a secure array, rather than a plain text string, enhancing security.
    </td>
  </tr>
</table>


<div align="center">
  <img src="User%20Interface/student%20login.png" alt="student login.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      After clicking the <b>'Login'</b> button, the system queries the database and successfully verifies the credentials. As you can see, this <b>Success</b> dialog confirms the authentication. Notice how it dynamically greets the user by name—<b>'Welcome, Jane Doe.'</b>—which we retrieved directly from the <code>user</code> table in the database. From an Object-Oriented Design perspective, this popup is generated using the <code>showMessage()</code> helper method that we defined in our abstract <code>BaseFrame</code> class. This adheres to the <b>Single Responsibility Principle</b>. The <code>LoginFrame</code> doesn't need to contain boilerplate code for creating message dialogs; it simply inherits that capability. This makes our code cleaner and highly reusable across the entire application.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/student%20join%20class.png" alt="student join class.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Here we are in the <b>Student Portal</b>, logged in as Jane Doe. At the top, we dynamically display her details pulled from the database. To enroll in a new course, Jane will click the <b>'Join Class'</b> button. I'll enter the Course ID <code>'c101'</code> and click <b>OK</b>.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/input%20student%20class%20link.png" alt="input student class link.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Let's look at what happens if a student tries to enroll in a course they are already taking. I'll click <b>'Join Class'</b> again and enter <code>'c101'</code>. But this time, instead of a standard success message, the system presents this specific dialog. This is a prime example of <b>Defensive Programming</b>. If we hadn't implemented this check, trying to insert a duplicate record would trigger a primary key constraint violation in our MySQL database, resulting in an ugly error or an application crash. Instead, the <code>Course.enrollStudent()</code> method executes a preliminary <code>SELECT</code> query against the <code>course_enrollments</code> table. When it detects that Jane Doe's <code>student_id</code> already exists for <code>course_id</code> <code>C101</code>, it executes an early return, safely halting the process.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/student%20copy%20link.png" alt="student copy link.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Let's look at the interactive features within this dialog. Even though Jane is already enrolled, she still needs access to her class link. If I click the <b>'Copy Link'</b> button, you'll see a secondary popup appear confirming that the link was copied. From a Software Design perspective, this highlights the <b>DRY (Don't Repeat Yourself) principle</b>. We created this <code>showClassLinkDialog</code> method as a shared utility. Whether it's a Student enrolling for the first time, a Student who is already enrolled, a Teacher, or an Admin—the UI component is completely reused. The clipboard logic is written exactly once, making the codebase highly maintainable.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/view%20course%20material.png" alt="view course material.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      From the Student Dashboard, Jane can click <b>'View Course Materials'</b>. This opens a comprehensive window displaying all materials available to her. Notice that this table combines materials from multiple courses she is enrolled in, such as <code>C101</code> and <code>C102</code>. If Jane accidentally selects the <code>'No File'</code> row and clicks <b>'Download Selected Material'</b>, the system doesn't crash. Our code utilizes <b>Defensive Programming</b>. It first checks if the byte array retrieved from the database's <code>BLOB</code> column is <code>null</code> or empty. If it is, the system gracefully intercepts the action and displays a polite message saying, <b>'No file was uploaded for this material,'</b> preventing a <code>NullPointerException</code>.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/student%20back%20ok.png" alt="student back ok.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Once Jane is finished viewing or downloading her course materials, she can click the <b>'OK'</b> button at the bottom of this window. As you can see, this action gracefully closes the secondary window and returns her directly to the main Student Portal dashboard. From an Object-Oriented Design perspective, this demonstrates <b>Window Hierarchy</b> and <b>Encapsulation</b>. The material window is a <code>JDialog</code> (or a secondary <code>JFrame</code>) that was instantiated by the <code>StudentGUI</code>. By using the <code>dispose()</code> method when the user clicks <b>OK</b>, we explicitly tell Java's <b>Garbage Collector</b> that this window is no longer needed, freeing up system memory. The main <code>StudentGUI</code> remains entirely unaffected because it is a separate, self-contained object.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/view%20ass%20student.png" alt="view ass student.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Next, let's look at the <b>'View Assignments'</b> module. When Jane clicks this button, the system queries the database and populates this table with all the assignment blueprints created by her teachers. If Jane wants to view the lab instructions, she can select a row and click <b>'Download Selected Assignment File'</b>.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/download%20selected%20ass.png" alt="download selected ass.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      After selecting an assignment from the list and clicking <b>'Download Selected Assignment File'</b>, the system launches this native <b>Save File</b> dialog. This is a <code>JFileChooser</code> component configured specifically in <code>SAVE_DIALOG</code> mode. This highlights <b>OOSD Principles: Dynamic File Naming &amp; UX</b>. From a Software Design perspective, notice that the <b>File Name</b> field is automatically pre-filled with <code>'Lab_2_XX.txt'</code>. This is a deliberate UX choice. Behind the scenes, the system took the Assignment Title (<code>'Lab 2 XX'</code>), replaced the spaces with underscores to ensure it's a valid file name across all operating systems, and appended the correct file extension. This saves the user from having to type out a name manually.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/dpwnloaded%20ass.png" alt="dpwnloaded ass.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      From a technical standpoint, this popup confirms that Java's <code>Files.write()</code> method successfully executed without throwing an <code>IOException</code>. Notice that the dialog dynamically displays the <b>Absolute File Path</b>—<code>C:\Users\Roli\Downloads\Lab_2_XX.txt</code>. We captured this path directly from the <code>JFileChooser</code> object and passed it into the success message. If the user's hard drive had been full, or if they had selected a restricted system folder, the <code>try-catch</code> block would have intercepted the error and displayed a red failure message instead.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/submit%20ass%20UI.png" alt="submit ass UI.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      This slide demonstrates how our <b>Submit Assignment</b> functionality is securely anchored to the user's authentication session. On the left, the user logs in using the email <code>jante.row@univ.edu</code>. In the database table below, you can see her specific record: User ID <code>U005</code>, Student ID <code>ST05</code>, and notice the email is exactly <code>jante.row</code>.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/submited%20ass%20student.png" alt="submited ass student.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      Here we are again in Janet's portal. Notice her email is still listed as the dynamically bound <code>jante.row@univ.edu</code> from our database. This time, instead of uploading a physical file, Janet is submitting a cloud link. She clicks <b>'Submit Assignment'</b> and enters a OneDrive URL: <code>www.onedrive.com</code>.
    </td>
  </tr>
</table>
<div align="center">
  <img src="User%20Interface/database%20ass.png" alt="database ass.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      In the previous slide, we saw Janet Row successfully submit a OneDrive link for her assignment. I am now in <b>phpMyAdmin</b> to show you the backend proof. This is the <code>submission</code> table in our <code>lms_java</code> database, and you can see the exact data we just submitted.
    </td>
  </tr>
</table>

<div align="center">
  <img src="User%20Interface/last%20OOSD.png" alt="last OOSD.png" width="650">
</div>

<br>

<table align="center" width="650">
  <tr>
    <td align="justify">
      This demonstrates <b>OOSD Principles: MVC &amp; Read-Only State</b>. From an Object-Oriented Design perspective, this window follows the <b>MVC pattern</b>. The <code>DefaultTableModel</code> binds the SQL <code>ResultSet</code> to the <code>JTable</code> view. Notice that the table is strictly <b>Read-Only</b>—we disabled cell editing in the code. Students cannot simply click on the table and change their <code>'95'</code> to a <code>'100'</code>. Modifying grades is a privileged action restricted to the Teacher module, which demonstrates our strict <b>Role-Based Access Control (RBAC)</b>.
    </td>
  </tr>
</table>
<h2 align="center">Technologies Used</h2>

The Learning Management System (LMS) was developed as a Java desktop application using the following technologies, frameworks, libraries, databases, APIs, and tools:

### 1. Programming Language and Core Technology
* **Java (JDK – Java Development Kit):** The primary programming language and runtime environment used to develop, compile, and execute the application. The system implements Object-Oriented Programming (OOP) principles, including encapsulation, abstraction (e.g., `BaseFrame`), and inheritance (e.g., `User` → `Student`, `Teacher`).

### 2. Framework
* **Java Swing / Abstract Window Toolkit (AWT):** The standard Java desktop GUI framework used to build the entire graphical user interface, including login forms, role-based dashboards, data tables, modal dialogs, and file selection windows. No external third-party frameworks (such as Spring Boot or Hibernate) were used.

### 3. Libraries and APIs
* **Java Swing (`javax.swing.*`, `javax.swing.table.*`, `javax.swing.filechooser.*`):** Used for GUI components such as `JFrame`, `JPanel`, `JButton`, `JLabel`, `JTable`, `JDialog`, `JOptionPane`, `JFileChooser`, `FileNameExtensionFilter`, and `DefaultTableModel`.
* **Java AWT (`java.awt.*`, `java.awt.event.*`):** Used for layout managers (`BorderLayout`, `GridLayout`, `GridBagLayout`, `FlowLayout`), styling (`Color`, `Font`, `Cursor`, `Dimension`, `Insets`), and event handling (`ActionListener`, `MouseAdapter`, `MouseEvent`).
* **Java Database Connectivity API (`java.sql.*`):** Used for all database operations, including establishing connections (`DriverManager`, `Connection`), executing parameterized SQL queries (`PreparedStatement`), processing query results (`ResultSet`), and handling timestamps and data types (`Timestamp`, `Types`, `SQLException`).
* **Java I/O and NIO (`java.io.*`, `java.nio.file.*`):** Used for reading uploaded assignment and course material files (`File`, `Files.readAllBytes`) and writing downloaded files to disk (`FileOutputStream`).
* **Desktop and URI APIs (`java.awt.Desktop`, `java.net.URI`):** Used to launch external web browsers directly to course class links.
* **Clipboard API (`java.awt.datatransfer.*`, `java.awt.Toolkit`):** Used to copy course class links to the system clipboard (`StringSelection`).

### 4. Database
* **MariaDB / MySQL Server (Version 10.4.32-MariaDB):** The relational database management system used to store all application data.
* **Database Name:** `lms_java`
* **Storage Engine:** InnoDB
* **Character Set / Collation:** `utf8mb4` / `utf8mb4_general_ci`
* **Tables (11):** `admin`, `assignment`, `course`, `course_enrollments`, `grade`, `lm_system`, `material`, `student`, `submission`, `teacher`, and `user`.
* **Data Types:** `VARCHAR`, `DATETIME`, `TIMESTAMP`, `TEXT`, numeric types for grades, and `LONGBLOB` for storing binary file attachments (assignments and materials).

### 5. Database Driver
* **MySQL JDBC Driver (Connector/J):** Included as an external `.jar` dependency and loaded via `Class.forName("com.mysql.cj.jdbc.Driver")` to enable communication between the Java application and the MariaDB/MySQL server.
* **Connection Configuration (`DatabaseConnection.java`):** Centralized database utility connecting to `jdbc:mysql://localhost:3306/lms_java` using local XAMPP default credentials (`root` with an empty password).

### 6. Development Tools and Environment
* **Visual Studio Code:** The Integrated Development Environment (IDE) used to write, edit, and manage the Java source files, configured with the **Java Extension Pack**.
* **XAMPP:** The local server environment providing the MariaDB/MySQL database service and PHP 8.2.12 runtime during development and testing.
* **phpMyAdmin (Version 5.2.1):** The web-based database administration tool bundled with XAMPP, used to create, structure, and manage the `lms_java` database, its 11 tables, and SQL import/export operations.

### Summary Table

| Category | Technology / Tool Used |
| :--- | :--- |
| **Programming Language** | Java (JDK) |
| **GUI Framework** | Java Swing / AWT |
| **Libraries & APIs** | Swing, AWT, JDBC API, Java I/O & NIO, Desktop/URI, Clipboard API |
| **Database** | MariaDB 10.4.32-MariaDB (`lms_java`, InnoDB, `utf8mb4`, 11 tables) |
| **Database Driver** | MySQL JDBC Driver (Connector/J) |
| **IDE** | Visual Studio Code (with Java Extension Pack) |
| **Local Server Environment** | XAMPP (MariaDB, PHP 8.2.12) |
| **Database Management Tool** | phpMyAdmin 5.2.1 |
<h2 align="center">Software Design</h2>

The Learning Management System (LMS) was designed using an **Object-Oriented Design (OOD)** approach and implemented as a standalone Java desktop application using **Java Swing/AWT** for the user interface and **JDBC** for database connectivity.

### 1. System Architecture
The system follows a **desktop client–server (two-tier logical / three-tier conceptual) architecture**:
- **Client Tier (Presentation):** Java Swing windows and dialogs (`LoginFrame`, `AdminFrame`, `TeacherGUI`, `StudentGUI`, and shared modal dialogs) that capture user input and display data.
- **Application Logic Tier (Business/Workflow):** Role-based domain classes (`User`, `Student`, `Teacher`, `Admin`, `Course`) and workflow helper classes (`JoinClasses`, `TeacherJoinClass`, `CreateAssignment`, `GradeSubmission`, `SubmitAssignment`, `UploadMaterial`, `EditClassLink`).
- **Data Tier (Persistence):** A local **MariaDB/MySQL** database (`lms_java`) accessed directly through JDBC via a centralized `DatabaseConnection` utility class.

All database communication is local (`localhost:3306`) and executed through parameterized SQL queries.

### 2. Layered Architecture & MVC Pattern
The codebase is organized into logical layers with clear separation of concerns:

| Layer | Responsibility | Example Classes |
|---|---|---|
| **Presentation (View)** | Renders frames, tables, forms, and dialogs; captures user events | `BaseFrame`, `LoginFrame`, `AdminFrame`, `TeacherGUI`, `StudentGUI`, `ManageMaterialsFrame` |
| **Controller / Workflow** | Handles button events, validates input, coordinates workflows, and triggers UI dialogs | `JoinClasses`, `TeacherJoinClass`, `CreateAssignment`, `GradeSubmission`, `SubmitAssignment`, `EditClassLink`, `UploadMaterial` |
| **Domain / Model** | Represents core institutional entities and session identity | `User`, `Student`, `Teacher`, `Admin`, `Course` |
| **Data Access / Persistence** | Establishes JDBC connections and executes CRUD queries | `DatabaseConnection` + inline `PreparedStatement` / `ResultSet` logic |

A lightweight **MVC (Model–View–Controller)** pattern is applied in Swing:
- **Model:** Domain classes (`User`, `Course`) and `DefaultTableModel` instances populated from `ResultSet` data.
- **View:** `JFrame`, `JDialog`, `JTable`, `JTextField`, and `JOptionPane` components.
- **Controller:** `ActionListener` and `MouseAdapter` handlers that invoke workflow/helper classes and refresh views.

Read-only tables (`isCellEditable` returning `false`) and non-editable key fields (`setEditable(false)` for Student ID and Course ID) enforce view-level data integrity.

### 3. Design Patterns Used
- **Template Method / Abstract Base Pattern:** `BaseFrame` is an abstract class extending `JFrame` that standardizes window title, size, centering, close operation, layout, and provides a reusable `showMessage()` helper.
- **Factory / Connection Utility Pattern:** `DatabaseConnection.getConnection()` centralizes driver loading (`com.mysql.cj.jdbc.Driver`) and connection creation.
- **Facade / Controller Pattern:** Classes such as `JoinClasses`, `TeacherJoinClass`, `SubmitAssignment`, and `Course` encapsulate multi-step database lookups, validations, and dialog interactions behind simple static method calls.
- **Observer Pattern (Event-Driven):** Swing listeners (`ActionListener`, `MouseAdapter`) decouple UI events (button clicks, table cell clicks) from backend workflows.
- **Polymorphic Role Routing (Factory-like dispatch):** `LoginFrame` authenticates against the `user` table (joined with `teacher`, `student`, and `admin`) and dispatches to the appropriate role dashboard at runtime.
- **Shared Component Reuse:** `Course.showClassLinkDialog()` is reused across Student, Teacher, and Admin flows; `ManageMaterialsFrame` is shared by Teacher and Admin portals.

### 4. Class Design
- **GUI Inheritance Hierarchy:**  
  `JFrame` → `BaseFrame` (abstract) → `LoginFrame`, `AdminFrame`, `TeacherGUI`, `StudentGUI`
- **Domain Hierarchy:**  
  - `User` (base class: `id`, `name`, `email`, `role`) → `Student` (`studentId`), `Teacher` (`teacherId`)  
  - `Admin` is implemented as a dedicated role class (`id`, `name`, `email`, `adminId`) paired with `AdminFrame`.
  - `Course` models course details (`id`, `name`, `code`, `description`) and provides static enrollment (`enrollStudent`) and class-link lookup/display (`showClassLink`, `showClassLinkDialog`) methods.
- **Workflow / Dialog Classes:**  
  `CreateAssignment`, `GradeSubmission`, `SubmitAssignment`, `UploadMaterial`, `EditClassLink`, `JoinClasses`, `TeacherJoinClass`, and `ManageMaterialsFrame` handle specific administrative, teaching, and student operations.
- **Persistence Class:**  
  `DatabaseConnection` provides the single entry point for JDBC connections.

### 5. Object-Oriented Principles Applied
- **Encapsulation:** Entity attributes in `User`, `Student`, `Teacher`, `Admin`, and `Course` are declared `private` and accessed through public getters. `JPasswordField` is used for credential input, and UI tables/forms prevent unauthorized cell edits.
- **Abstraction:** `BaseFrame` abstracts common window setup and dialog messaging; workflow classes expose simple static methods that hide complex JDBC and validation steps.
- **Inheritance:** `Student` and `Teacher` inherit common identity attributes from `User`; all major frames inherit window behavior from `BaseFrame`.
- **Polymorphism:** A single login flow resolves the authenticated user’s role and dynamically launches the appropriate role-specific dashboard and functionality.
- **Code Reusability / DRY Principle:** Shared dialogs (`showClassLinkDialog`), shared material management (`ManageMaterialsFrame`), and shared connection logic (`DatabaseConnection`) avoid duplicate code across roles.
- **Defensive Programming & Data Integrity:** `PreparedStatement` is used throughout to prevent SQL injection; checks prevent duplicate enrollments, invalid grade ranges (0–100), null class links, missing files, and accidental overwrites; try-with-resources ensures connections and statements are closed automatically.


<h2 align="center">Installation and Setup Instructions</h2>

The following instructions provide a step-by-step guide for setting up the environment, configuring the database, and running the Learning Management System (LMS) on a local machine.

### Prerequisites
Before proceeding, ensure the following software is installed:
- **Java Development Kit (JDK)** (JDK 8 or higher)
- **Visual Studio Code** with the **Java Extension Pack** (or any Java-supported IDE such as IntelliJ IDEA or Eclipse)
- **XAMPP** (providing MariaDB/MySQL and phpMyAdmin)
- **MySQL JDBC Driver (Connector/J)** `.jar` file
- **Git** (for cloning the repository)

---

### 1. Clone the Repository
1. Open a terminal or command prompt.
2. Clone the project repository using Git:
   ```bash
   git clone https://github.com/your-username/lms_java.git
   ```
3. Navigate to the project root directory:
   ```bash
   cd lms_java
   ```
4. Open the project folder in **Visual Studio Code** (or your preferred Java IDE).

---

### 2. Configure the Database
1. Launch the **XAMPP Control Panel** and start the **MySQL** (and **Apache**, if accessing phpMyAdmin via browser) modules.
2. Open **phpMyAdmin** by navigating to:
   ```text
   http://localhost/phpmyadmin/
   ```
3. Create a new database named:
   ```text
   lms_java
   ```
   Set the collation to `utf8mb4_general_ci` (or `utf8mb4_unicode_ci`).
4. Select the `lms_java` database, go to the **Import** tab, choose the provided SQL file (`lms_java.sql`), and click **Go / Import**.
5. Verify that all **11 tables** are created:
   `admin`, `assignment`, `course`, `course_enrollments`, `grade`, `lm_system`, `material`, `student`, `submission`, `teacher`, and `user`.
6. Verify the connection settings in `DatabaseConnection.java`:
   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/lms_java";
   private static final String USER = "root";
   private static final String PASSWORD = "";
   ```
   > **Note:** If your local XAMPP MySQL server runs on port `3307` instead of `3306`, update the port number in the `URL` accordingly. Also update `USER` and `PASSWORD` if you have set a MySQL root password.

---

### 3. Install Required Dependencies
1. Ensure the JDK is properly configured by verifying in the terminal:
   ```bash
   java -version
   javac -version
   ```
2. Download or locate the **MySQL JDBC Driver (Connector/J)** `.jar` file (e.g., `mysql-connector-j-8.x.x.jar`).
3. Add the `.jar` file to the project’s classpath:
   - Place the `.jar` inside a `lib/` folder in the project directory.
   - In **Visual Studio Code**, open the **Java Projects** sidebar, expand **Referenced Libraries**, and add the Connector/J `.jar`.
4. Ensure the **Java Extension Pack** is installed in Visual Studio Code to support compilation and execution.
5. Verify that the driver class is loaded in `DatabaseConnection.java`:
   ```java
   Class.forName("com.mysql.cj.jdbc.Driver");
   ```

---

### 4. Run the Application
1. In Visual Studio Code, open `Main.java` located in the source directory.
2. Click the **Run** button (or execute via terminal: `java Main`).
3. The **LMS – User Login** window (`LoginFrame`) will appear.
4. Log in using valid credentials stored in the `user` table of the `lms_java` database (e.g., Teacher account: `smith@univ.edu` with its corresponding password).
5. Upon successful authentication, the system automatically routes the session to the appropriate dashboard:
   - **Admin Dashboard** (`AdminFrame`)
   - **Teacher Portal** (`TeacherGUI`)
   - **Student Portal** (`StudentGUI`)

---

### Troubleshooting Notes
- **Driver Not Found Error:** Ensure the MySQL Connector/J `.jar` is correctly added to the referenced libraries/classpath.
- **Database Connection Error:** Confirm that the XAMPP MySQL service is running and that the port number in `DatabaseConnection.java` matches the active MySQL port.
- **Access Denied Error:** Confirm that the `USER` and `PASSWORD` constants in `DatabaseConnection.java` match your local MySQL configuration.

<h2 align="center">Known Limitations</h2>

- **No Delete on Upload Course Material (Teacher Portal):** The *Manage Course Materials* window allows uploading, viewing, and downloading files, but lacks a **Delete** button to remove uploaded materials.
- **No Delete Command in Create Assignment (Teacher Portal):** The *Manage Assignment Blueprints* module allows adding, editing, and refreshing assignments, but does not provide a **Delete** button to remove assignments.
- **No Dedicated Edit/Delete in Grade Student Submission:** The grading dashboard displays student grades but does not provide direct **Edit** or **Delete** buttons in the main toolbar; scores must be overwritten via the existing grade dialog.
- **Local Database Assumption:** Assumes a local XAMPP MariaDB/MySQL server (`localhost:3306`) with default credentials (`root`, empty password).
- **Plain-Text Credentials:** Passwords are stored and compared in plain text in the `user` table.
- **LONGBLOB Storage:** Uploaded files are stored directly inside the database, which may affect performance and storage size as data grows.
- **No Course Unenroll:** Students can join a class but cannot drop/unenroll from a course.

<h2 align="center">Future Improvements</h2>

- **Add Delete/Update Actions for Materials and Assignments:** Implement confirmation prompts and `DELETE` queries for materials and assignment blueprints.
- **Explicit Grading Controls:** Add **Edit**, **Delete/Clear**, and **View Submission Link** buttons to the grading dashboard.
- **Teacher-Scoped Grading View:** Restrict the grading list to courses owned by the logged-in teacher.
- **Password Encryption:** Hash passwords using BCrypt or SHA-256.
- **External File Storage:** Store files on disk or cloud storage and keep only file paths in the database.
- **Admin User & Course Management:** Allow admins to create, edit, and deactivate users, courses, and enrollments.
- **Grade Export:** Add CSV/PDF export for grade reports and class lists.
- <h2 align="center">Video Demonstration</h2>

A full walkthrough of the Learning Management System (LMS) is available on YouTube:

<h2 align="center">Video Demonstration & Project Resources</h2>

* **YouTube Demo:** [Java Desktop Learning Management System](https://www.youtube.com/watch?v=VFnmydxSGrk)
* **Google Drive Folder:** [Project Files, Documentation, UML Diagrams, SQL & Presentation](https://drive.google.com/drive/folders/1jwiKKiUnnBt4jV8ZizyJR9En0--Xo_Gf)

### Video Preview
[![Java Desktop Learning Management System](https://img.youtube.com/vi/VFnmydxSGrk/0.jpg)](https://www.youtube.com/watch?v=VFnmydxSGrk)
