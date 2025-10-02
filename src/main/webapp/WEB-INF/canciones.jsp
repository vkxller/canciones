<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Lista de Canciones</title>
    <link rel="stylesheet" href="/css/estilos.css">
</head>
<body>
    <h1 class="titulo-principal">Lista de Canciones</h1>
    
    <table class="tabla-canciones">
        <thead>
            <tr>
                <th>TItulo</th>
                <th>Artista</th>
                <th>Detalle</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="cancion" items="${canciones}">
                <tr>
                    <td>${cancion.titulo}</td>
                    <td>${cancion.artista}</td>
                    <td>
                        <a href="/canciones/detalle/${cancion.id}" class="detalle-link">
                            Detalle
                        </a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>