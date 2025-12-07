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
		<form class="row" action="GioHangServelet" method="get">

			<!-- Nếu giỏ hàng trống -->
			<c:if
				test="${empty sessionScope.giohang or sessionScope.giohang.getDs().size() == 0}">
				<h2 class="text-center text-secondary text-danger mb-4">Giỏ
					hàng trống</h2>
			</c:if>

			<!-- Duyệt danh sách sản phẩm -->
			<c:forEach var="t" items="${sessionScope.giohang.getDs()}">
				<div
					class="col-12 d-flex align-items-center border rounded p-3 mb-3 shadow-sm bg-white">
					<input type="checkbox" style="width: 30px;" name="select"
						value="${t.masach}">

					<!-- Ảnh -->
					<div class="me-3" style="width: 130px;">
						<img src="${t.anh}" class="img-fluid rounded" alt="Sách">
					</div>

					<!-- Thông tin sách -->
					<div class="flex-grow-1">
						<h5 class="mb-2">${t.tensach}</h5>

						<div class="d-flex align-items-center mb-2">
							<strong class="me-2">Số lượng:</strong> <input type="hidden"
								name="masach" value="${t.masach}"> <input type="number"
								class="form-control form-control-sm text-center"
								style="width: 70px;" name="${t.masach}" value="${t.soluong}">

							<button type="submit" name="butsua"
								class="btn btn-primary btn-sm ms-2" value="${t.masach}">
								Cập nhật</button>

							<a href="GioHangServelet?action=remove&masach=${t.masach}"
								class="btn btn-danger btn-sm ms-2">Xóa</a>
						</div>

						<div class="d-flex align-items-center mb-2">
							<strong class="me-2">Giá bán:</strong> <span
								class="form-control form-control-sm text-center"
								style="width: 100px;"> ${t.gia} VNĐ </span>
						</div>

						<p class="mb-0 text-danger fw-bold">Thành tiền: ${t.thanhtien}
							VNĐ</p>
					</div>
				</div>
			</c:forEach>

			<!-- Nút xóa đã chọn -->
			<c:if
				test="${not empty sessionScope.giohang and sessionScope.giohang.ds.size() > 0}">
				<button type="submit" class="btn btn-primary"
					style="max-width: 150px;" name="xoatoanbo" value="delete">
					Xóa đã chọn</button>
			</c:if>

		</form>
	</div>


	<div class="container d-flex justify-content-end align-items-center gap-3 mt-3">

		<c:if
			test="${not empty sessionScope.giohang and sessionScope.giohang.ds.size() > 0}">
			<label class="mb-0 fs-5"> <strong>Tổng tiền: </strong> <span
				class="text-danger"> ${sessionScope.giohang.tongTien()} VNĐ </span>
			</label>

			<a href="GioHangServelet?dathang=true" class="btn btn-success px-4">Xác nhận đặt hàng </a>
		</c:if>

	</div>


	</div>


</body>
</html>