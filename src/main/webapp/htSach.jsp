<%@page import="Model.Bean.LoaiBean"%>
<%@page import="Model.Bean.SachBean"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body>
	
	<c:import url="Menu.jsp"></c:import>
	
	<jsp:include page="popupThongBao.jsp" />
	
	<div class="container">
		<div class="row">
			<div class="col-3">
				
				<c:set var="dsloai" value="${requestScope.lstLoai}" />
				<c:forEach var="l" items="${dsloai }">
				<div class="px-1" style="max-width: 80%;">
					<a href='SachServelet?ml=${l.getMaloai() }'
						class="btn btn-outline-primary btn-sm m-1 w-100"> > ${l.getTenloai()}
					</a>
				</div>
				</c:forEach>
				
			</div>

			<c:choose>
    <c:when test="${not empty requestScope.lstSach}">
        <c:set var="ds" value="${requestScope.lstSach}" />
    </c:when>
    <c:when test="${not empty requestScope.lstma}">
        <c:set var="ds" value="${requestScope.lstma}" />
    </c:when>
    <c:otherwise>
        <c:set var="ds" value="${requestScope.lsttk}" />
    </c:otherwise>
</c:choose>

			<div class="col-6 mt-3">
    <div class="row g-3">
        <c:forEach var="s" items="${ds}">
            <div class="col-6">
                <div class="card m-1 h-100 p-1">
                    <img class="h-60" src="${s.anh}" alt="${s.tensach}" /><br>
                    <h5 class="m-0">${s.tensach}</h5>
                    <p class="m-0 fs-6">${s.tacgia}</p>
                    <p><b>Số lượng:</b> ${s.soluong}</p>
                    <p class="m-0 fw-bold text-danger">${s.gia} vnđ</p>

                    <a class="w-50 mt-auto pb-3"
                       href="GioHangServelet?action=add&masach=${s.masach}&tensach=${s.tensach}&gia=${s.gia}&soluong=1&anh=${s.anh}">
                        <img alt="Mua ngay" src="image_sach/buynow.jpg">
                    </a>
                </div>
            </div>
        </c:forEach>
    </div>
</div>
			
			<div class="col-3">
				<!-- Form tìm kiếm -->
      			<c:import url="Phai.jsp"></c:import>
			</div>
		</div>
	</div>


</body>
</html>