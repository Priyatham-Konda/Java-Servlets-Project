<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Movie</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/styles.css">
    <style>
        .container {
            max-width: 600px;
            margin: 0 auto;
            padding: 20px;
        }
        .form-group {
            margin-bottom: 15px;
        }
        .form-group label {
            display: block;
            margin-bottom: 5px;
        }        .form-group input,
        .form-group select {
            width: 100%;
            padding: 8px;
            border: 1px solid #ddd;
            border-radius: 4px;
        }
        .error {
            color: red;
            margin-bottom: 15px;
        }
        .form-actions {
            margin-top: 20px;
        }
        .form-actions button {
            padding: 10px 20px;
            background-color: #4CAF50;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .form-actions .button {
            display: inline-block;
            padding: 10px 20px;
            background-color: #666;
            color: white;
            text-decoration: none;
            border-radius: 4px;
            margin-left: 10px;
        }
        .delete-button {
            background-color: #dc3545;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Edit Movie</h1>
        
        <c:if test="${not empty error}">
            <div class="error">
                <c:out value="${error}"/>
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/movies/edit" method="post" id="editForm">
            <input type="hidden" name="id" value="${fn:escapeXml(movie.id)}">
            <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
            
            <div class="form-group">
                <label for="title">Title*:</label>
                <input type="text" id="title" name="title" value="${fn:escapeXml(movie.title)}" required>
            </div>            <div class="form-group">
                <label for="language">Language*:</label>
                <select id="language" name="language" required class="form-control">
                    <option value="">Select a language</option>
                    <option value="Telugu" ${movie.language == 'Telugu' ? 'selected' : ''}>Telugu</option>
                    <option value="Hindi" ${movie.language == 'Hindi' ? 'selected' : ''}>Hindi</option>
                    <option value="English" ${movie.language == 'English' ? 'selected' : ''}>English</option>
                    <option value="Tamil" ${movie.language == 'Tamil' ? 'selected' : ''}>Tamil</option>
                    <option value="Malayalam" ${movie.language == 'Malayalam' ? 'selected' : ''}>Malayalam</option>
                    <option value="Kannada" ${movie.language == 'Kannada' ? 'selected' : ''}>Kannada</option>
                    <option value="Bengali" ${movie.language == 'Bengali' ? 'selected' : ''}>Bengali</option>
                    <option value="Marathi" ${movie.language == 'Marathi' ? 'selected' : ''}>Marathi</option>
                    <option value="Spanish" ${movie.language == 'Spanish' ? 'selected' : ''}>Spanish</option>
                    <option value="Korean" ${movie.language == 'Korean' ? 'selected' : ''}>Korean</option>
                </select>
            </div>

            <div class="form-group">
                <label for="genre">Genre*:</label>
                <input type="text" id="genre" name="genre" value="${fn:escapeXml(movie.genre)}" required>
            </div>

            <div class="form-group">
                <label for="releaseYear">Release Year*:</label>
                <input type="number" id="releaseYear" name="releaseYear" value="${fn:escapeXml(movie.releaseYear)}" min="1900" max="2099" required>
            </div>

            <div class="form-group">
                <label for="dateWatched">Date Watched:</label>
                <input type="date" id="dateWatched" name="dateWatched" value="${fn:escapeXml(movie.dateWatched)}">
            </div>

            <div class="form-group">
                <label for="rating">Rating (1-10):</label>
                <input type="number" id="rating" name="rating" value="${fn:escapeXml(movie.rating)}" min="1" max="10">
            </div>

            <div class="form-actions">
                <button type="submit">Save Changes</button>
                <a href="${pageContext.request.contextPath}/movies" class="button">Cancel</a>
                <button type="button" class="button delete-button" onclick="confirmDelete()">Delete Movie</button>
            </div>
        </form>

        <form id="deleteForm" action="${pageContext.request.contextPath}/movies/delete" method="post" style="display:none;">
            <input type="hidden" name="id" value="${fn:escapeXml(movie.id)}">
            <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
        </form>
    </div>

    <script>
        function confirmDelete() {
            if (confirm('Are you sure you want to delete this movie?')) {
                document.getElementById('deleteForm').submit();
            }
        }
    </script>
</body>
</html>
