<%--
  Created by IntelliJ IDEA.
  User: alexi
  Date: 03/09/2025
  Time: 11:15
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <link href="<c:url value='/Style/style.css'/>" rel="stylesheet" type="text/css"/>
    <title>
        English Test ${joueur.prenom}

    </title>
</head>
<body>
<div class="container">
<c:choose>
    <c:when test="${partieGagnee}">
        <h1 class="victory">Félicitations, tu as gagné !</h1>
        <p>Tu as répondu à toutes les questions correctement et dans les temps !</p>
    </c:when>
    <c:otherwise>
        <h1 class="defeat">Dommage, tu as perdu .</h1>
        <p>Le temps a été écoulé ou tu as donné une mauvaise réponse.</p>
    </c:otherwise>
</c:choose>

<p class="score">Ton score est de : ${partie.score}</p>

<p>Veux-tu rejouer ?</p>
<a href="jeu" class="button">Nouvelle partie</a>

<p><a href="index">Retour à l'accueil</a></p>
    </div>
</body>
</html>
