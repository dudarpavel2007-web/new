<%@ tag pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ attribute name="ad" required="true" rtexprvalue="true" type="bsu.rfe.java.teacher.entity.Ad" %>

<c:if test="${sessionScope.authUser!=null && ad!=null}">
    <div style="margin: 10px 0; padding: 5px 0px; border: 1px solid black; background-color: #ccc; width: 200px; text-align: center">
        <c:choose>
            <c:when test="${sessionScope.authUser.bookmarkIds.contains(ad.id)}">
                <a href="<c:url value="/doUpdateBookmark.jsp"><c:param name="id" value="${ad.id}" /><c:param name="action" value="remove" /></c:url>">Удалить из закладок</a>
            </c:when>
            <c:otherwise>
                <a href="<c:url value="/doUpdateBookmark.jsp"><c:param name="id" value="${ad.id}" /><c:param name="action" value="add" /></c:url>">Добавить в закладки</a>
            </c:otherwise>
        </c:choose>
    </div>
</c:if>
