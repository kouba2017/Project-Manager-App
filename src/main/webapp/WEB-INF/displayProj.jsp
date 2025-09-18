  <%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
    <!-- c:out ; c:forEach etc. --> 
    <%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
    <!-- Formatting (dates) --> 
    <%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"  %>
    <!-- form:form -->
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
    <!-- for rendering errors on PUT routes -->
    <%@ page isErrorPage="true" %>
    <!DOCTYPE html>
    <html>
    <head>
  		<meta charset="UTF-8">
        <title>View Project</title>
        <link rel="stylesheet" href="/webjars/bootstrap/css/bootstrap.min.css">
        <script src="/webjars/bootstrap/js/bootstrap.min.js"></script>
        
    </head>
    <body>
    <div class="container" >
    	<div style="display:flex;
    				justify-content:space-between;
    				margin:30px;" >
    		<div>
    			<h1><c:out  value="${project.title}" >${project.title}</c:out></h1>
    		</div>
    		<div style="display:flex;
    			flex-direction:column;
    			align-items:flex-end;" >
     	 		<a href="/dashboard" class="btn btn-link" >Back to Dashboard</a>	
    		</div>
    	</div>
    	<div>
    		
    		<h5  style="padding:20px;border: 2px black; border-style: solid none;" >Project Lead: <c:out  value="${project.teamLead.userName}" >${project.teamLead.userName}</c:out> </h5>
    		<h5  style="padding:20px;border: 2px black; border-style: solid none;" >Project Description: <c:out  value="${project.description}" >${project.description}</c:out> </h5>
    		<fmt:formatDate value="${project.dueDate}" type="date" pattern="MMM dd" var="formattedDate"/>	
    		<h5  style="padding:20px;border: 2px black; border-style: solid none;" >Project Due Date: <c:out  value="${formattedDate}" >${formattedDate}</c:out> </h5>
    	</div>
    	
    	<c:if test="${project.teamLead.id==loggedId}">
    		<div   style="margin-top: 20px ; position:absolute;right:120px; display:flex; ">
    			<div >
					<form action="/projects/${project.id}" method="post">
    					<input type="hidden" name="_method" value="delete">
    					<input type="submit" style="margin-left:20px;" class="btn btn-outline-danger" value="Delete">
					</form>
				</div>
    		</div>
    		
    	</c:if>
    	<c:if test="${authorized || project.teamLead.id==loggedId}" >
    	<a href="/tasks/${project.id}" >Add a task</a>
    	</c:if>
    </div>
    </body>
    </html>