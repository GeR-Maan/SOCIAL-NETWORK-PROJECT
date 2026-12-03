<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="/WEB-IN/views/common/header.jsp" />
<jsp:include page="/WEB-IN/views/common/navbar.jsp" />

        <div class="container d-flex justify-content-center align-items-center min-vh-100">
            <div class="card bg-white shadow-sm p-4" style="max-width: 420px; width: 100%;">
                <h4 class="text-center mb-4">Регистрация</h4>

                <c:if test = "${not empty errorMessage}">
                    <div class = "alert theme-danger" role = "alert">
                        ${errorMessage}
                    </div>
                </c:if>

                 <form action="/reg" method="post">
                    <div class="mb-3">
                        <label for="login" class="form-label">Логин</label>
                        <input
                        type="text"
                        class="form-control"
                        name="login"
                        id="login"
                        value = "${not empty invalidUser ? invalidUser.login : ''}" >
                    </div>

                    <div class="mb-3">
                        <label for="password" class="form-label">Пароль</label>
                        <input
                        type="password"
                        class="form-control"
                        id="password"
                        name="password"
                        value = "${not empty invalidUser ? invalidUser.password : ''}">
                        </div>

                    <div class="mb-3">
                        <label for="firstName" class="form-label">Имя</label>
                        <input
                        type="text"
                        class="form-control"
                        id="firstName"
                        name="firstName"
                        value = "${not empty invalidUser ? invalidUser.firstName : ''}">
                    </div>

                    <div class="mb-3">
                        <label for="lastName" class="form-label">Фамилия</label>
                        <input
                        type="text"
                        class="form-control"
                        id="lastName"
                        name="lastName"
                        value = "${not empty invalidUser ? invalidUser.lastName : ''}">
                    </div>

                    <div class="mb-3">
                        <label for="birthDate" class="form-label">Дата рождения</label>
                        <input
                        type="date"
                        class="form-control"
                        id="birthDate"
                        name="birthDate"
                        value = "${not empty invalidUser ? invalidUser.birthDate : ''}">
                    </div>

                    <button type="submit" class="btn btn-primary w-100">Создать аккаунт</button>
                </form>

                <a href="${pageContext.request.contextPath}/login">Уже есть аккаунт? Войти</a>
            </div>
        </div>

<jsp:include page="/WEB-IN/views/common/footer.jsp" />
