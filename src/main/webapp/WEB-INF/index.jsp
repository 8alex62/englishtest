<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>

<head>
  <title>Bienvenue sur English Test !</title>
    <meta charset="UTF-8">
    <link href="<c:url value='/Style/style.css'/>" rel="stylesheet" type="text/css"/>
</head>
<body>
<fieldset>
        <form method="post">
            <legend class="legend">Connexion</legend>
            <table>
                <tr>
                    <td>Email</td>
                    <td><input type="email" id ="email" name="email"
                               value="${email}" /></td>
                    <td>*</td>
                </tr>
                <tr>
                    <td>Mot de passe</td>
                    <td><input id="password" type="password" name="password"
                               value="" /></td>
                    <td>*</td>
                </tr>
                <tr>
                <td></td>
                    <div class="form-actions">
                    <td><input type="submit" value="Connexion" /></td>
                    <td>
                        <p class="inscription">
                            <a href="/inscription">Inscription</a>
                        </p>
                    </td>
                    </div>
                </tr>
            </table>
            <c:if test="${ not empty erreurs }" >
                <p class="erreur"><c:out value="${erreurs}"/></p>
            </c:if>
        </form>
        <h2 class="hallOfFame">🏆 Hall of Fame 🏆</h2>
        <table>
            <thead>
            <tr>
                <th>Classement</th>
                <th>Nom du Joueur</th>
                <th>Score</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="partie" items="${hallOfFame}" varStatus="status">
                <tr>
                    <td>${status.index + 1}</td>
                    <td>${partie.joueur.nom} ${partie.joueur.prenom}</td>
                    <td>${partie.score}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>

    <p class="blog"><c:out value="Blog réalisé par Matteo Marinho et Alexis Godard"/></p>
</fieldset>
</body>
</html>