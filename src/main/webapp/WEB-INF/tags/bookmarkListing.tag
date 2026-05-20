<%@ tag pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ attribute name="adListing" required="true" rtexprvalue="true" type="java.util.AbstractCollection" %>

<div style="border: 1px solid #cccccc; padding: 10px; margin-bottom: 20px;">
    <h2>Закладки</h2>
    <c:choose>
        <c:when test="${adListing!=null}">
            <ul>
                <c:forEach items="${adListing}" var="ad">
                    <li>
                        <a href="<c:url value="/viewAd.jsp"><c:param name="id" value="${ad.id}" /></c:url>">
                            <c:out value="${ad.subject}" />
                        </a>
                    </li>
                </c:forEach>
            </ul>
        </c:when>
        <c:otherwise>
            <div>У вас пока нет закладок.</div>
        </c:otherwise>
    </c:choose>
</div>
