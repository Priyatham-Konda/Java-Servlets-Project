<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Movie Lists</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/styles.css">
    <style>
        .movie-lists {
            display: flex;
            gap: 2rem;
            padding: 1rem;
        }
        .list-section {
            flex: 1;
        }
        table {
            width: 100%;
            border-collapse: collapse;
        }
        th, td {
            padding: 8px;
            text-align: left;
            
        }
        td {
            border: none; /* Remove unnecessary white lines */
        }
        th {
            background-color: #f2f2f2;
        }
        .actions {
            display: flex;
            gap: 5px;
            justify-content: center;
        }        .edit-btn, .delete-btn {
            padding: 5px 10px;
            border-radius: 4px;
            text-decoration: none;
            color: white;
            cursor: pointer;
            border: none;
            font-size: 14px;
        }
        .edit-btn {
            background-color: #007bff;
        }
        .delete-btn {
            background-color: #dc3545;
        }
        .add-button {
            display: inline-block;
            padding: 10px 20px;
            background-color: #4CAF50;
            color: white;
            text-decoration: none;
            border-radius: 4px;
            margin-bottom: 1rem;
        }
        .delete-all-btn {
            display: inline-block;
            padding: 8px 16px;
            background-color: var(--danger-color);
            color: white;
            text-decoration: none;
            border-radius: 4px;
            border: none;
            cursor: pointer;
            margin-bottom: 1rem;
        }
        .delete-all-btn:hover {
            background-color: #c82333;
        }
        @media (max-width: 768px) {
            .movie-lists {
                flex-direction: column;
            }
        }
    </style>
    <script>
        function confirmDelete(movieId) {
            if (confirm('Are you sure you want to delete this movie?')) {
                const form = document.createElement('form');
                form.method = 'POST';
                form.action = '${pageContext.request.contextPath}/movies/delete';
                
                const idInput = document.createElement('input');
                idInput.type = 'hidden';
                idInput.name = 'id';
                idInput.value = movieId;

                const csrfInput = document.createElement('input');
                csrfInput.type = 'hidden';
                csrfInput.name = 'csrfToken';
                csrfInput.value = '${sessionScope.csrfToken}';
                
                form.appendChild(idInput);
                form.appendChild(csrfInput);
                document.body.appendChild(form);
                form.submit();
            }
        }

        function confirmDeleteAllWatched() {
            if (confirm('Are you sure you want to delete all watched movies? This action cannot be undone.')) {
                const form = document.createElement('form');
                form.method = 'POST';
                form.action = '${pageContext.request.contextPath}/movies/delete-watched';
                
                const csrfInput = document.createElement('input');
                csrfInput.type = 'hidden';
                csrfInput.name = 'csrfToken';
                csrfInput.value = '${sessionScope.csrfToken}';
                
                form.appendChild(csrfInput);
                document.body.appendChild(form);
                form.submit();
            }
        }
    </script>
</head>
<body>
    <div class="container">
        <h1>Movie Lists</h1>
        <a href="${pageContext.request.contextPath}/movies/add" class="add-button">Add New Movie</a>
        
        <div class="movie-lists">
            <div class="list-section">
                <h2>Watchlist</h2>
                <table>
                    <thead>
                        <tr>
                            <th>Title</th>
                            <th>Language</th>
                            <th>Genre</th>
                            <th>Release Year</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="movie" items="${watchlist}">
                            <tr>
                                <td data-label="Title"><c:out value="${movie.title}"/></td>
                                <td data-label="Language"><c:out value="${movie.language}"/></td>
                                <td data-label="Genre"><c:out value="${movie.genre}"/></td>
                                <td data-label="Release Year"><c:out value="${movie.releaseYear}"/></td>
                                <td class="actions">
                                    <a href="${pageContext.request.contextPath}/movies/edit?id=${fn:escapeXml(movie.id)}" class="edit-btn">Edit</a>
                                    <button onclick="confirmDelete('${fn:escapeXml(movie.id)}')" class="delete-btn">Delete</button>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>

            <div class="list-section">
                <h2>Watched Movies</h2>
                <c:if test="${not empty watchedMovies}">
                    <button onclick="confirmDeleteAllWatched()" class="delete-all-btn">Delete All Watched</button>
                </c:if>
                <table>
                    <thead>
                        <tr>
                            <th>Title</th>
                            <th>Language</th>
                            <th>Genre</th>
                            <th>Release Year</th>
                            <th>Rating</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="movie" items="${watchedMovies}">
                            <tr>
                                <td data-label="Title"><c:out value="${movie.title}"/></td>
                                <td data-label="Language"><c:out value="${movie.language}"/></td>
                                <td data-label="Genre"><c:out value="${movie.genre}"/></td>
                                <td data-label="Release Year"><c:out value="${movie.releaseYear}"/></td>
                                <td data-label="Rating"><c:out value="${movie.rating}"/>/10</td>
                                <td class="actions">
                                    <a href="${pageContext.request.contextPath}/movies/edit?id=${fn:escapeXml(movie.id)}" class="edit-btn">Edit</a>
                                    <button onclick="confirmDelete('${fn:escapeXml(movie.id)}')" class="delete-btn">Delete</button>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</body>
</html>
