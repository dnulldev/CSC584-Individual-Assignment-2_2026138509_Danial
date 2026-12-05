<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>View Profiles</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <nav class="navbar">
        <a href="index.html">Add Profile</a>
        <a href="ProfileServlet">View Profiles</a>
    </nav>

    <main class="card wide">
        <h1>Student Profiles</h1>

        
        <c:if test="${param.msg == 'updated'}">
            <div class="alert alert-success">Profile updated successfully.</div>
        </c:if>
        <c:if test="${param.msg == 'deleted'}">
            <div class="alert alert-success">Profile deleted successfully.</div>
        </c:if>
        <c:if test="${param.msg == 'notfound'}">
            <div class="alert alert-error">Profile not found.</div>
        </c:if>

       
        <c:if test="${not empty error}">
            <div class="alert alert-error"><c:out value="${error}"/></div>
        </c:if>

        
        <form action="ProfileServlet" method="get" class="search-bar">
            <input type="text" name="keyword" value="<c:out value='${keyword}'/>"
                   placeholder="Search by Student ID or Name">
            <button type="submit" class="btn">Search</button>
            <c:if test="${not empty keyword}">
                <a class="btn btn-secondary" href="ProfileServlet">Clear</a>
            </c:if>
        </form>

        <p class="subtitle">
            <c:out value="${profiles.size()}"/> profile(s) found
            <c:if test="${not empty keyword}"> for "<c:out value="${keyword}"/>"</c:if>
        </p>

        <c:choose>
            <c:when test="${empty profiles}">
                <p class="empty">No profiles to display.</p>
            </c:when>
            <c:otherwise>
                <div class="table-wrap">
                    <table>
                        <thead>
                            <tr>
                                <th>Student ID</th>
                                <th>Name</th>
                                <th>Programme</th>
                                <th>Email</th>
                                <th>Hobbies</th>
                                <th>Introduction</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="p" items="${profiles}">
                                <tr>
                                    <td><c:out value="${p.studentID}"/></td>
                                    <td><c:out value="${p.name}"/></td>
                                    <td><c:out value="${p.programme}"/></td>
                                    <td><c:out value="${p.email}"/></td>
                                    <td><c:out value="${p.hobbies}"/></td>
                                    <td><c:out value="${p.introduction}"/></td>
                                    <td class="row-actions">
                                        <c:url var="editUrl" value="ProfileServlet">
                                            <c:param name="action" value="edit"/>
                                            <c:param name="studentID" value="${p.studentID}"/>
                                        </c:url>
                                        <a class="btn btn-small" href="${editUrl}">Edit</a>

                                        <form action="ProfileServlet" method="post" class="inline"
                                              onsubmit="return confirm('Delete this profile?');">
                                            <input type="hidden" name="action" value="delete">
                                            <input type="hidden" name="studentID" value="<c:out value='${p.studentID}'/>">
                                            <button type="submit" class="btn btn-small btn-danger">Delete</button>
                                        </form>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    </main>
</body>
</html>