# CSC584 Individual Assignment 2 - Student Profile Management System

- **Student Name:** Muhammad Danial Hakimi
- **Student ID:** 2026138509

## Project Description
This is a Profile Management System that stores and manages student profile information
in a database. Users can add a profile through an HTML form, view all saved profiles,
search profiles, edit them and delete them.

The system follows the MVC (Model-View-Controller) concept:

| Component | Role |
|---|---|
| Model | `ProfileBean.java` (with `ProfileDAO.java` for JDBC) |
| View | `index.html`, `profile.jsp`, `viewProfiles.jsp`, `editProfile.jsp` |
| Controller | `ProfileServlet.java` |

## Implemented Features
- Add a new profile (HTML form -> Servlet using POST -> JDBC insert)
- Display the saved profile (`profile.jsp`)
- View all profiles in a table (`viewProfiles.jsp`)
- **Search Profile** by Student ID or Name (Option A)
- **Edit Profile** (Option B)
- **Delete Profile** with confirmation (Option C)
- Check for duplicate Student ID and required fields
- Character counter for the Self-Introduction field (JavaScript)
- Responsive layout using CSS

## Technologies Used
- HTML5, CSS3 and JavaScript
- Java Servlet, JSP and JSTL
- JavaBean
- JDBC
- Java DB 
- NetBeans IDE
- GlassFish Server 4.1.1

## How to Run

### Required Software
- JDK 8
- NetBeans IDE
- GlassFish Server 4.1.1 
- Java DB 

### Steps
1. Clone or download this repository.
2. Open NetBeans, go to **File > Open Project** and select the project folder.
3. Create the database in NetBeans:
   - Go to **Services > Databases > Java DB**, right-click and choose **Create Database**.
   - Database Name: `StudentProfilesDB`, User Name: `app`, Password: `app`.
4. Right-click the new connection and choose **Connect**.
5. Right-click the connection again, choose **Execute Command**, paste the content of
   `database.sql` and run it. This creates the `Profile` table.
6. Make sure the **Java DB Driver** library is listed under the project's **Libraries**.
7. Right-click the project and choose **Run**.
8. If the browser does not open, go to
   `http://localhost:8080/StudentProfileSystem/`

## Screenshots

### Add Profile
![Add Profile](screenshots/add-profile.png)

### Profile Saved
![Profile Saved](screenshots/saved-profile.png)

### View All Profiles
![View Profiles](screenshots/view-profiles.png)

### Search Profile
![Search](screenshots/search-profile-id.png)
![Search](screenshots/search-profile-name.png)

### Edit Profile
![Edit Profile](screenshots/edit-profile.png)
![Edit Profile](screenshots/updated-profile.png)

### Delete Profile
![Edit Profile](screenshots/delete-profile.png)
![Edit Profile](screenshots/updated-deleted-profile.png)