
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>


<form class="d-flex mt-3" action="SachServelet" method="get">
    <input class="form-control me-2" 
           type="text" 
           name="txttk"
           placeholder="Tìm sách..."
           value="${param.txttk != null ? param.txttk : ''}">
    <button class="btn btn-outline-success" 
            type="submit" 
            name="tx" 
            value="Search">
        Search
    </button>
</form>
