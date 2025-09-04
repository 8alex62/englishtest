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
    <title>EnglishTest</title>
</head>
<body>
<div class="container">

    <c:set var="joueur" value="${sessionScope.joueur}" />
    <c:set var="partie" value="${sessionScope.partie}" />
    <c:set var="verbe" value="${sessionScope.verbeActuel}" />
    <c:set var="peutFaireUnePause" value="${sessionScope.felicitation}" />

    <h1>EnglishTest ${joueur.prenom}</h1>
    <h2>Trouve les formes du verbe irrégulier : ${verbe.traduction}</h2>

    <main>
    <div class="score-box">
        <p>Score : ${partie.score}</p>
    </div>

    <h3 class="verbe-a-trouver">${verbe.baseVerbale}</h3>

    <form action="jeu" method="post">
        <fieldset>
            <div class="inline-fields">
        <div class="input-group">
            <label for="participePasse">Participe Passé :</label>
            <input type="text" id="participePasse" name="participePasse" required>
        </div>
        <div class="input-group">
            <label for="preterit">Prétérit :</label>
            <input type="text" id="preterit" name="preterit" required>
        </div>
            </div>
            <input type="submit" value="Valider" />
            </fieldset>
    </form>

    <c:if test="${peutFaireUnePause}">
        <div class="pause-message">
            <p>Félicitations ! Vous avez eu 5 bonne réponse d'affilé !</p>
        </div>
        <c:remove var="felicitation" scope="session"/>
    </c:if>

    </main>
</div>


</body>
</html>
