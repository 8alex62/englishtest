<%@ page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>English Test Inscription</title>
    <meta charset="UTF-8">
    <link href="<c:url value='/Style/style.css'/>" rel="stylesheet" type="text/css"/>
</head>
<body>
    <fieldset>
    <form action="inscription" method="post">
        <legend><h1>Inscription</h1></legend>

        <div class="input-group">
            <label for="nom">Nom :</label>
            <input type="text" id="nom" value="${joueur.nom}" name="nom">
        </div>

        <div class="input-group">
            <label for="prenom">Prénom :</label>
            <input type="text" id="prenom" value="${joueur.prenom}" name="prenom">
        </div>

        <div class="input-group">
            <label for="email">Email :</label>
            <input type="email" id="email" value="${joueur.email}" name="email">
        </div>

        <div class="input-group">
            <label for="motDePasse">Mot de passe :</label>
            <input type="password" id="motDePasse" name="motDePasse">
        </div>

        <div class="input-group">
            <label for="ville">Ville :</label>
            <select id="ville" name="villeId">
                <option value="">Sélectionnez une ville</option>
                <c:forEach var="ville" items="${villes}">
                    <option value="${ville.id}">${ville.nom}</option>
                </c:forEach>
            </select>
        </div>

        <input type="submit" value="S'inscrire">

        <c:forEach var="erreur" items="${erreurs}">
            <p class="erreur"><c:out value="${erreur}"/></p>
        </c:forEach>
    </form>
    </fieldset>
</body>
</html>