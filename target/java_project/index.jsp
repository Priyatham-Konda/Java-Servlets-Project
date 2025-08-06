<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Movie Tracker</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            background-color: #f0f2f5;
        }
        .welcome-container {
            text-align: center;
            padding: 2rem;
            background-color: white;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }
        h1 {
            color: #1a73e8;
            margin-bottom: 1rem;
        }
        .welcome-button {
            display: inline-block;
            padding: 12px 24px;
            background-color: #1a73e8;
            color: white;
            text-decoration: none;
            border-radius: 4px;
            font-weight: bold;
            transition: background-color 0.2s;
        }
        .welcome-button:hover {
            background-color: #1557b0;
        }
    </style>
</head>
<body>
    <div class="welcome-container">
        <h1>Welcome to Movie Tracker</h1>
        <p>Keep track of movies you want to watch and rate the ones you've seen.</p>
        <a href="${pageContext.request.contextPath}/movies" class="welcome-button">View Movie Lists</a>
    </div>
</body>
</html>
