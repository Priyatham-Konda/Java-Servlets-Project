<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 20px;
            background-color: #f8f9fa;
        }
        .error-container {
            max-width: 600px;
            margin: 40px auto;
            padding: 20px;
            background-color: white;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }
        .error-title {
            color: #dc3545;
            margin-bottom: 1rem;
        }
        .error-message {
            color: #666;
            margin-bottom: 1.5rem;
        }
        .back-button {
            display: inline-block;
            padding: 10px 20px;
            background-color: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 4px;
            transition: background-color 0.2s;
        }
        .back-button:hover {
            background-color: #0056b3;
        }
        .error-code {
            font-size: 0.9em;
            color: #999;
            margin-top: 1rem;
        }
    </style>
</head>
<body>
    <div class="error-container">
        <h1 class="error-title">Error</h1>
        <div class="error-message">
            <c:choose>
                <c:when test="${not empty requestScope['error']}">
                    <c:out value="${requestScope['error']}" />
                </c:when>
                <c:when test="${not empty pageContext.exception}">
                    <c:out value="${pageContext.exception.message}" />
                </c:when>
                <c:otherwise>
                    An unexpected error occurred. Please try again later.
                </c:otherwise>
            </c:choose>
        </div>
        <a href="${pageContext.request.contextPath}/movies" class="back-button">Back to Movie List</a>
        <div class="error-code">
            Error Code: ${pageContext.errorData.statusCode}
        </div>
    </div>
</body>
</html>
