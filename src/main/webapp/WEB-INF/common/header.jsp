<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>${empty title ? '특전부사관 체력 기록' : title}</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<nav class="navbar navbar-expand-md navbar-dark bg-dark">
	<div class="container">
		<a class="navbar-brand fw-bold" href="<c:url value='/' />">특전부사관 체력 기록</a>
		<button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#menu">
			<span class="navbar-toggler-icon"></span>
		</button>
		<div class="collapse navbar-collapse" id="menu">
			<ul class="navbar-nav ms-auto">
				<li class="nav-item"><a class="nav-link ${exercise eq 'pushup' ? 'active' : ''}" href="<c:url value='/RecordController/pushup' />">팔굽혀펴기</a></li>
				<li class="nav-item"><a class="nav-link ${exercise eq 'situp' ? 'active' : ''}" href="<c:url value='/RecordController/situp' />">윗몸일으키기</a></li>
				<li class="nav-item"><a class="nav-link ${exercise eq 'pullup' ? 'active' : ''}" href="<c:url value='/RecordController/pullup' />">턱걸이</a></li>
				<li class="nav-item"><a class="nav-link ${exercise eq 'running240m' ? 'active' : ''}" href="<c:url value='/RecordController/running240m' />">240m 왕복</a></li>
				<li class="nav-item"><a class="nav-link ${exercise eq 'running3km' ? 'active' : ''}" href="<c:url value='/RecordController/running3km' />">3km</a></li>
				<li class="nav-item"><a class="nav-link ${title eq '날씨 기록' ? 'active' : ''}" href="<c:url value='/weather' />">날씨 기록</a></li>
			</ul>
		</div>
	</div>
</nav>

<main class="container py-4">