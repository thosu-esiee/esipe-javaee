<%-- © Copyright 2025-2026 Olivier Planson. All rights reserved. Reproduction prohibited. Made with IBM Bob. --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${appName} - Client Details</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>Client Details</h1>
        </header>

        <!-- Client Information -->
        <div class="client-info card">
            <h2>Personal Information</h2>
            
            <!-- TODO: Display client ID -->
            <p><strong>ID:</strong> ${client.id}</p>
            
            <!-- TODO: Display client name -->
            <!-- Hint: Use c:out for safety -->
            <p><strong>Name:</strong><c:out value=" ${client.name}" /></p>

            <!-- TODO: Display client email -->
            <p><strong>Name:</strong><c:out value=" ${client.email}" /></p>
        </div>

        <!-- Accounts Section -->
        <div class="accounts-section card">
            <h2>Accounts</h2>
            
            <!-- TODO: Check if client has accounts -->
            <!-- Use c:choose with c:when and c:otherwise -->
            <c:choose>
                <c:when test="${empty client.accounts}">
                 <p>This client has no accounts</p>
                </c:when>
                <c:otherwise>
                    <table class="table">
                        <thead>
                            <tr>
                                <th>Account Number</th>
                                <th>Type</th>
                                <th>Balance</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="account" items="${client.accounts}">
                                <tr>
                                    <td><c:out value=" ${account.number}" /></td>
                                    <td><c:out value=" ${account.type}" /></td>
                                    <td>
                                        <fmt:formatNumber value="${account.balance}"
                                                                                    type="currency"
                                                                                    currencySymbol="€"
                                                                                    maxFractionDigits="2"
                                                                                    minFractionDigits="2" />
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:otherwise>
            </c:choose>
            
            <!-- If no accounts: -->
            <!-- <p class="no-data">No accounts found for this client.</p> -->
            
            <!-- If accounts exist: -->
            <!-- Create a table with columns: Account Number, Type, Balance -->
            <!-- Loop through client.accounts using c:forEach -->
            <!-- Format balance using fmt:formatNumber with type="currency" -->
            
            <!-- Example structure:
            <table class="table">
                <thead>
                    <tr>
                        <th>Account Number</th>
                        <th>Type</th>
                        <th>Balance</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="account" items="${client.accounts}">
                        <tr>
                            <td>TODO: account number</td>
                            <td>TODO: account type</td>
                            <td>TODO: formatted balance</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            -->
            
        </div>

        <!-- Actions -->
        <div class="actions">
            <!-- TODO: Add Edit button -->
            <!-- Link to: ${pageContext.request.contextPath}/client?action=edit&id=${client.id} -->
            <a href="${pageContext.request.contextPath}/client?action=edit&id=${client.id}" class="btn btn-primary">Edit</a>

            <!-- TODO: Add Delete button (only if deletionEnabled) -->
            <!-- Use c:if to check deletionEnabled -->
            <!-- Use form with POST method and action="delete" -->
            <!-- Add confirmation with onclick="return confirm('Are you sure?')" -->
            <c:if test="${deletionEnabled}">
                <form method="post"
                      action="${pageContext.request.contextPath}/client"
                      style="display:inline;" >
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="${client.id}">
                    <button type="submit" class="btn btn-danger" onclick="return confirm('Are you sure?')">
                        Delete
                    </button>
                </form>
            </c:if>

            <!-- TODO: Add Back to List button -->
            <!-- Link to: ${pageContext.request.contextPath}/clients -->
            <a href="${pageContext.request.contextPath}/client" class="btn btn-primary">Back</a>
        </div>
    </div>
</body>
</html>