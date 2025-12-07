<%@page import="Model.BO.GioHangBO"%>
<%@page import="Model.Bean.GioHangBean"%>
<%@page import="Model.Bean.LoaiBean"%>
<%@page import="Model.Bean.SachBean"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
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


	<div class="container mt-4">

			<!-- Duyệt danh sách sản phẩm -->
			<c:forEach var="t" items="${ds}">
				<div
					class="col-12 d-flex align-items-center border rounded p-3 mb-3 shadow-sm bg-white">

					<!-- Ảnh -->
					<div class="me-3" style="width: 130px;">
						<img src="${t.getAnh()}" class="img-fluid rounded" alt="Sách">
					</div>

					<!-- Thông tin sách -->
					<div class="flex-grow-1">
						<h5 class="mb-2">${t.getTenhang()}</h5>

						<div class="d-flex align-items-center mb-2">
							<strong class="me-2">Số lượng: ${t.getSoluong() }</strong> 
							
						</div>

						<div class="d-flex align-items-center mb-2">
							<strong class="me-2">Giá bán:</strong> <span
								class="form-control form-control-sm text-center"
								style="width: 100px;"> <fmt:formatNumber value="${t.getGia()}" type="number" maxFractionDigits="0" /> VNĐ </span>
						</div>

						<p class="mb-0 text-danger fw-bold">Thành tiền: <fmt:formatNumber value="${t.getThanhtien()}" type="number" maxFractionDigits="0" />VNĐ</p>
					</div>
				</div>
			</c:forEach>

	</div>


	<div class="container d-flex justify-content-between align-items-center gap-3 mt-3">
		<a href="HoaDonServelet" class="btn btn-primary">Trở lại</a>
			<label class="mb-0 fs-5"> <strong>Tổng tiền: </strong> <span
				class="text-danger"> <fmt:formatNumber value="${tongtien}" type="number" maxFractionDigits="0" /> VNĐ </span>
			</label>
	</div>




</body>
</html>