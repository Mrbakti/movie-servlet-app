<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Фильмы</title>
</head>
<body>
    <h1>Поиск фильмов</h1>

    <!-- GET - Форма поиска -->
    <form method="GET">
        <input type="text" name="search" placeholder="Название фильма">
        <button>Искать</button>
    </form>

    <hr>

    <!-- Результаты -->
    <h2>Все фильмы:</h2>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Название</th>
            <th>Жанр</th>
            <th>Год</th>
            <th>Действие</th>
        </tr>
        <c:forEach var="movie" items="${movies}">
            <tr>
                <td>${movie.id}</td>
                <td>${movie.title}</td>
                <td>${movie.genre}</td>
                <td>${movie.year}</td>
                <td>
                    <!-- POST - Добавить в избранное -->
                    <form method="POST" style="display:inline">
                        <input type="hidden" name="action" value="add">
                        <input type="hidden" name="movieId" value="${movie.id}">
                        <button>❤️ В избранное</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

    <hr>

    <!-- Избранное -->
    <h2>Мое избранное:</h2>
    <c:if test="${empty favorites}">
        <p>Пока пусто</p>
    </c:if>

    <table border="1">
        <c:forEach var="fav" items="${favorites}">
            <tr>
                <td>${fav.title}</td>
                <td>${fav.genre}</td>
                <td>
                    <!-- POST - Удалить из избранного -->
                    <form method="POST" style="display:inline">
                        <input type="hidden" name="action" value="remove">
                        <input type="hidden" name="movieId" value="${fav.id}">
                        <button>🗑️ Удалить</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

</body>
</html>