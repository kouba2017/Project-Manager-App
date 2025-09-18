<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
    <!-- c:out ; c:forEach etc. --> 
    <%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
    <!-- Formatting (dates) --> 
    <%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"  %>
    <!-- form:form -->
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
    <!-- for rendering errors on PUT routes -->
    <%@ page isErrorPage="true" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
    <!DOCTYPE html>
    <html>
    <head>
  		<meta charset="UTF-8">
        <title>Dashboard</title>
        <link rel="stylesheet" href="/webjars/bootstrap/css/bootstrap.min.css">
        <script src="/webjars/bootstrap/js/bootstrap.min.js"></script>
        
    </head>
    <body>
    	 <div class="container" >
    	<div style="display:flex;
    				justify-content:space-between;
    				margin:30px;" >
    		<div>
    			<h1>Welcome, <c:out value="${userName}" >${userName}</c:out> </h1>
    			
    		</div>
    		<div style="display:flex;
    			flex-direction:column;
    			align-items:flex-end;" >
     	 		<a href="/logout" class="btn btn-link" >Logout</a>
     	 		<a href="/projects/new" class="btn btn-link" >+ New project</a>	
    		</div>
    	</div>
    	<div class="top-table" >
    	<h6>All projects:</h6>
    	<table style="margin:20px auto ;" class="table table-striped table-light" >
			<thead>
				<tr>
					<th>Project</th>
					<th>Team Lead</th>
					<th>Due Date</th>
					<th>Actions</th>
				</tr>
			</thead>   
			<tbody>
				<c:forEach var="project" items="${unjoinedProj}">
					<c:if test="${project.teamLead.id!=loggedId}" >
					<tr>
						<td><a href="/project/${project.id}" ><c:out value="${project.title}" ></c:out></a></td>
						<td><c:out value="${project.teamLead.userName}"></c:out></td>
						<fmt:formatDate value="${project.dueDate}" type="date" pattern="MMM dd" var="formattedDate"/>	
						<td><c:out value="${formattedDate}"></c:out></td>
						<td>
    						<div   style="margin-top: 5px ; display:flex; ">
    							<a  href="/join/${project.id}" >Join Team</a>
    						</div>
    						</td>			
					</tr>
					</c:if>
				</c:forEach>
			</tbody> 	
    	</table>
    	
    	</div>
        	
    	
    	<div class="bottom-table" >
    	<h6>Your Projects: </h6>
    	<table style="margin:20px auto ;" class="table table-striped table-light" >
			<thead>
				<tr>
					<th>Project</th>
					<th>Team Lead</th>
					<th>Due Date</th>
					<th>Actions</th>
				</tr>
			</thead>   
			<tbody>
				<c:forEach var="project" items="${projectList}">
				
					<tr>
						<td><a href="/project/${project.id}" ><c:out value="${project.title}" ></c:out></a></td>
						<td><c:out value="${project.teamLead.userName}"></c:out></td>
						<fmt:formatDate value="${project.dueDate}" type="date" pattern="MMM dd" var="formattedDate"/>	
						<td><c:out value="${formattedDate}"></c:out></td>
						<td>
    						<div   style="margin-top: 5px ; display:flex; ">
    							<a  href="/leave/${project.id}" >Leave Team</a>
    						</div>
    		
    					</td>			
					</tr>
				</c:forEach>
				<c:forEach var="project" items="${ownedProjects}">
				
					<tr>
						<td><a href="/project/${project.id}" ><c:out value="${project.title}" ></c:out></a></td>
						<td><c:out value="${project.teamLead.userName}"></c:out></td>
						<fmt:formatDate value="${project.dueDate}" type="date" pattern="MMM dd" var="formattedDate"/>	
						<td><c:out value="${formattedDate}"></c:out></td>
						<td>
    						<div   style="margin-top: 5px ; display:flex; ">
    							<a  href="/edit/${project.id}" >edit</a>
    						</div>
    		
    					</td>			
					</tr>
				</c:forEach>
			</tbody> 	
    	</table>
    	</div>	
    	
    	
    	</div>
    </body>
    
    </html>