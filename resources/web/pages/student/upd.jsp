<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="zh">
	<jsp:include page="/templates/head.jsp"></jsp:include>
<body>
	<jsp:include page="/templates/nav.jsp"></jsp:include>
	
	<div class="main">
		<jsp:include page="/templates/menu.jsp"></jsp:include>
		<div class="main-right">
			
			<div class="panel">
				<div class="panel-desc">
					<span class="main-nav-active">
						<a href="/stuscore/">首页</a>
					</span>
					<span class="main-nav-sep">
						/
					</span>
					<span class="main-nav-active">
						<a href="/stuscore/student?action=page&pageIndex=1&pageSize=10">学生信息管理</a>
					</span>
					<span class="main-nav-sep">
						/
					</span>
					<span class="main-nav-this">
						编辑学生信息
					</span>
				</div>
			</div>
			
			<div class="panel">
				<div class="panel-desc">
					<form class="form-edit" action="/stuscore/student?action=upd" method="post">
						<div class="form-input">
							<span>
								学生姓名
							</span>
							<input type="text" name="name" value="${student.name}"/>
						</div>
						<div class="form-select">
							<span>
								所属班级
							</span>
							<select name="gid">
								<c:forEach var="classroom" items="${classes}">
									<c:choose>
										<c:when test="${student.classId == grade.id}">
											<option value="${classroom.id}" selected="selected">${classroom.displayName}</option>
										</c:when>
										<c:otherwise>
											<option value="${classroom.id}">${classroom.displayName}</option>
										</c:otherwise>
									</c:choose>
								</c:forEach>
							</select>
						</div>
						<div class="form-radio">
							<span>
								学生性别
							</span>
							<c:choose>
								<c:when test="${student.sex == '男'}">
									<input type="radio" name="sex" value="男" checked="checked"/> 男
									<input type="radio" name="sex" value="女"/> 女
								</c:when>
								<c:when test="${student.sex == '女'}">
									<input type="radio" name="sex" value="男"/> 男
									<input type="radio" name="sex" value="女" checked="checked"/> 女
								</c:when>
							</c:choose>
						</div>
						<input type="hidden" name="id" value="${student.id}"/>
						<div class="form-btn">
							<button class="form-btn-sub" type="submit">提交</button>
							<button class="form-btn-res" type="reset">重置</button>
						</div>
					</form>
				</div>
			</div>			
		</div>	
	</div>
	
	<jsp:include page="/templates/foot.jsp"></jsp:include>
	
	<script type="text/javascript" src="/stuscore/js/jquery-1.12.4.min.js"></script>
	<script type="text/javascript">
		$(".top-user").on("click", function(){
			
			$(this).find("ul").toggleClass("open");
		})
	</script>
</body>
</html>
