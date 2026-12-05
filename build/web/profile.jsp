<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>My Profile</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <nav class="navbar">
        <a href="index.html">Add Profile</a>
        <a href="ProfileServlet">View Profiles</a>
    </nav>

    <main class="card">
        <c:choose>

            
            <c:when test="${not empty error}">
                <h1>Could not save profile</h1>
                <div class="alert alert-error"><c:out value="${error}"/></div>
                <a class="btn" href="index.html">&larr; Back to Form</a>
            </c:when>

            
            <c:otherwise>
                <h1><c:out value="${profile.name}"/></h1>
                <div class="alert alert-success">Profile saved successfully.</div>

                <dl class="details">
                    <dt>Student ID</dt>
                    <dd><c:out value="${profile.studentID}"/></dd>

                    <dt>Programme</dt>
                    <dd><c:out value="${profile.programme}"/></dd>

                    <dt>Email</dt>
                    <dd><c:out value="${profile.email}"/></dd>

                    <dt>Hobbies</dt>
                    <dd><c:out value="${empty profile.hobbies ? '-' : profile.hobbies}"/></dd>

                    <dt>Self-Introduction</dt>
                    <dd class="intro"><c:out value="${empty profile.introduction ? '-' : profile.introduction}"/></dd>
                </dl>

                <div class="actions">
                    <a class="btn" href="index.html">Add Another</a>
                    <a class="btn btn-secondary" href="ProfileServlet">View All Profiles</a>
                </div>
            </c:otherwise>

        </c:choose>
    </main>
</body>
</html>