<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>


<form action="${pageContext.request.contextPath}/product" method="post">
    <input type="text" hidden="" name="id" value="${product.id}">
    <label for="Libelle">Libelle</label>
    <input type="text" name="libelle" value ="${product.libelle}" />
    <label for="">Prix</label>
    <input type="number" name="prix" value ="${product.prix}" />

    <label for="type">Type</label>
    <select name="typeProduit.id">
        <c:forEach var="t" items="${types}">
            <option value="${t.id}" ${product.typeProduit.id == t.id ? 'selected' : ''}>${t.libelle}</option>
        </c:forEach>
    </select>

    <button type="submit">Enregistrer</button>
</form>