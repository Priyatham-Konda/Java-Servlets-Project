<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Movie</title>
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
    </style>
</head>
<body>
    <div class="container">
        <h1>Add New Movie</h1>
        
        <c:if test="${not empty error}">
            <div class="error">
                <c:out value="${error}"/>
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/movies/add" method="post">
            <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
            
            <div class="form-group">
                <label for="title">Title*:</label>
                <input type="text" id="title" name="title" required>
            </div>            <div class="form-group">
                <label for="language">Language*:</label>
                <select id="language" name="language" required class="form-control">
                    <option value="">Select a language</option>
                    <option value="Telugu">Telugu</option>
                    <option value="Hindi">Hindi</option>
                    <option value="English">English</option>
                    <option value="Tamil">Tamil</option>
                    <option value="Malayalam">Malayalam</option>
                    <option value="Kannada">Kannada</option>
                    <option value="Bengali">Bengali</option>
                    <option value="Marathi">Marathi</option>
                    <option value="Spanish">Spanish</option>
                    <option value="Korean">Korean</option>
                </select>
            </div>

            <div class="form-group">
                <label for="genre">Genre*:</label>
                <input type="text" id="genre" name="genre" required>
            </div>

            <div class="form-group">
                <label for="releaseYear">Release Year*:</label>
                <input type="number" id="releaseYear" name="releaseYear" min="1900" max="2099" required>
            </div>

            <div class="form-group">
                <label for="dateWatched">Date Watched:</label>
                <input type="date" id="dateWatched" name="dateWatched">
            </div>

            <div class="form-group">
                <label for="rating">Rating (1-10):</label>
                <input type="number" id="rating" name="rating" min="1" max="10">
            </div>

            <div class="form-actions">
                <button type="submit">Add Movie</button>
                <a href="${pageContext.request.contextPath}/movies" class="button">Back to List</a>
            </div>
        </form>
    </div>
</body>
</html>
