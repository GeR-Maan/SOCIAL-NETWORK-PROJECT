<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="/WEB-IN/views/common/header.jsp" />
<jsp:include page="/WEB-IN/views/common/navbar.jsp" />

<main class="container">
    <div class="row">
        <div class="col-md-8">
            <h1>Лента подписок</h1>

            <c:choose>
                <c:when test="${empty feed}">
                    <div class="alert alert-info">
                        Здесь появятся публикации авторов, на которых вы подписаны.
                        <a class="alert-link" href="${pageContext.request.contextPath}/home">Перейти в общую ленту</a>
                    </div>
                </c:when>
                <c:otherwise>
                    <c:forEach var="post" items="${feed}">
                        <c:set var="card" value="${post}" scope="request" />
                        <jsp:include page="/WEB-INF/views/fragments/postCard.jsp" />
                    </c:forEach>
                    <c:remove var="card" scope="request" />
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</main>

<jsp:include page="/WEB-IN/views/common/footer.jsp" />
