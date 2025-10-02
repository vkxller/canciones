<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Detalle de Cancion</title>
    <link rel="stylesheet" href="/css/estilos.css">
</head>
<body>
    <div class="detalle-container">
        <h1 class="titulo-principal">Detalle de Cancion</h1>
        
        <c:if test="${not empty cancion}">
            <div class="campo">
                <span class="etiqueta">ID:</span>
                <span class="valor">${cancion.id}</span>
            </div>
            <div class="campo">
                <span class="etiqueta">Titulo:</span>
                <span class="valor">${cancion.titulo}</span>
            </div>
            <div class="campo">
                <span class="etiqueta">Artista:</span>
                <span class="valor">${cancion.artista}</span>
            </div>
            <div class="campo">
                <span class="etiqueta">Album:</span>
                <span class="valor">${cancion.album}</span>
            </div>
            <div class="campo">
                <span class="etiqueta">Genero:</span>
                <span class="valor">${cancion.genero}</span>
            </div>
            <div class="campo">
                <span class="etiqueta">Idioma:</span>
                <span class="valor">${cancion.idioma}</span>
            </div>
            <div class="campo">
                <span class="etiqueta">Fecha Creacion:</span>
                <span class="valor">
                    <fmt:formatDate value="${cancion.fechaCreacion}" pattern="dd/MM/yyyy HH:mm:ss" />
                </span>
            </div>
            <div class="campo">
                <span class="etiqueta">Fecha Actualizacion:</span>
                <span class="valor">
                    <fmt:formatDate value="${cancion.fechaActualizacion}" pattern="dd/MM/yyyy HH:mm:ss" />
                </span>
            </div>
        </c:if>
        
        <a href="/canciones" class="volver-link">Volver a lista de canciones</a>
    </div>
</body>
</html>