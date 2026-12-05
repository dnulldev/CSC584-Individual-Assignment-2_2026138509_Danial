<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Edit Profile</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <nav class="navbar">
        <a href="index.html">Add Profile</a>
        <a href="ProfileServlet">View Profiles</a>
    </nav>

    <main class="card">
        <h1>Edit Profile</h1>
        <p class="subtitle">Update the details below. Student ID cannot be changed.</p>

        <c:if test="${not empty error}">
            <div class="alert alert-error"><c:out value="${error}"/></div>
        </c:if>

        <form action="ProfileServlet" method="post">
            <input type="hidden" name="action" value="update">

            <label for="studentID">Student ID</label>
            <input type="text" id="studentID" name="studentID"
                   value="<c:out value='${profile.studentID}'/>" readonly>

            <label for="name">Name</label>
            <input type="text" id="name" name="name" maxlength="100"
                   value="<c:out value='${profile.name}'/>" required>

            <label for="programme">Programme</label>
            <input type="text" id="programme" name="programme" maxlength="100"
                   value="<c:out value='${profile.programme}'/>" required>

            <label for="email">Email</label>
            <input type="email" id="email" name="email" maxlength="100"
                   value="<c:out value='${profile.email}'/>" required>

            <label for="hobbies">Hobbies</label>
            <input type="text" id="hobbies" name="hobbies" maxlength="255"
                   value="<c:out value='${profile.hobbies}'/>">

            <label for="introduction">Short Self-Introduction</label>
            <textarea rows="5" id="introduction" name="introduction" maxlength="500"><c:out value="${profile.introduction}"/></textarea>
            <small id="charCount" class="char-count">0 / 500 characters</small>

            <div class="actions">
                <button type="submit" class="btn">Update Profile</button>
                <a class="btn btn-secondary" href="ProfileServlet">Cancel</a>
            </div>
        </form>
    </main>

    <script>
        const intro = document.getElementById("introduction");
        const counter = document.getElementById("charCount");
        const MAX_CHARS = 500;

        function updateCount() {
            const count = intro.value.length;
            counter.textContent = count + " / " + MAX_CHARS + " characters";
            counter.style.color = count >= MAX_CHARS ? "#dc2626" : "#6b7280";
        }

        intro.addEventListener("input", updateCount);
        updateCount();   
    </script>
</body>
</html>