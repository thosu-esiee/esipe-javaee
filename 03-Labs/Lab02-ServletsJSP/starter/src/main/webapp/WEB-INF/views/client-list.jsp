<%-- © Copyright 2025-2026 Olivier Planson. All rights reserved. Reproduction prohibited. Made with IBM Bob. --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${appName} - Clients</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>Client Management</h1>
            <p class="subtitle">${appName}</p>
        </header>

        <!-- TODO: Add success message display -->
        <!-- Hint: Use c:if to check if param.message exists -->
        <!-- Display different messages based on param.message value (created, updated, deleted) -->
        <c:if test="${not empty param.message}">
            <div class="success-message">
                <c:choose>
                    <c:when test="${param.message == 'created'}">
                        <p>Client created successfully.</p>
                    </c:when>
                    <c:when test="${param.message == 'updated'}">
                        <p>Client updated successfully.</p>
                    </c:when>
                    <c:when test="${param.message == 'deleted'}">
                        <p>Client deleted successfully.</p>
                    </c:when>
                    <c:otherwise>
                        <p>Operation completed successfully.</p>
                    </c:otherwise>
                </c:choose>
            </div>
        </c:if>

        <!-- TODO: Add search form (optional) -->
        <!-- <form method="get" action="{pageContext.request.contextPath}/clients" class="search-form">
            <input type="text" name="search" placeholder="Search by name..." />
            <button type="submit">Search</button>
        </form> -->

        <!-- Client Table -->
        <table class="table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Accounts</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <!-- TODO: Loop through clients using c:forEach -->
                <!-- Hint: c:forEach var="client" items="{clients}"> -->
                
                <!-- TODO: For each client, create a table row with: -->
                <!-- - client.id -->
                <!-- - client.name (use c:out for safety) -->
                <!-- - client.email -->
                <!-- - client.accounts.size() -->
                <!-- - Action links: View, Edit, Delete -->
                
                <!-- Example structure:-->
                 <c:forEach var="client" items="${clients}">
                    <tr>
                        <td><c:out value="${client.id}" /></td>
                        <td><c:out value="${client.name}" /></td>
                        <td><c:out value="${client.email}" /></td>
                        <td><c:out value="${client.accounts.size()}" /></td>
                        <td>
                            <a href="${pageContext.request.contextPath}/client?id=${client.id}&action=view">View</a>
                            <a href="${pageContext.request.contextPath}/client?id=${client.id}&action=edit">Edit</a>
                            <c:if test="${deletionEnabled}">
                                <a href="${pageContext.request.contextPath}/client?id=${client.id}&action=delete">Delete</a>
                            </c:if>
                        </td>
                    </tr>
                
                <!-- TODO: Close c:forEach -->
                 </c:forEach>
                
                <!-- TODO: Add empty state if no clients -->
                <!-- Hint: Use c:if with empty condition -->
                <c:if test="${empty clients}">
                    <tr>
                        <td colspan="5">No clients found.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>

        <!-- Actions -->
        <div class="actions">
            <!-- TODO: Add "New Client" button -->
            <!-- Link to: {pageContext.request.contextPath}/client?action=new -->
            <a href="${pageContext.request.contextPath}/client?action=new" class="btn btn-primary">New Client</a>
        </div>

        <footer>
            <p>
                Total Clients: ${clients.size()}
                <!-- TODO: Add more info if needed. No -->
            </p>
        </footer>
    </div>
</body>
</html>