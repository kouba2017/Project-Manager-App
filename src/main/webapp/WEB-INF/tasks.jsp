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
        <title>Add Task</title>
        <link rel="stylesheet" href="/webjars/bootstrap/css/bootstrap.min.css">
        <script src="/webjars/bootstrap/js/bootstrap.min.js"></script>
        
    </head>
    <body>
    	 <div class="container" >
    		<div style="display:flex;
    				justify-content:space-between;
    				margin:30px;" >
    			<div>
    				<h1>Project: <span>${project.title}</span></h1>
    				<h5>Project Lead: <span>${project.teamLead.userName}</span></h5>
    			</div>
    			<div style="display:flex;
    				flex-direction:column;
    				align-items:flex-end;" >
     	 			<a href="/dashboard" class="btn btn-link" >Back to dashboard</a>	
    			</div>
    		</div>
    		<div>
    			
    			
    			<div id="taskForm"  >
    				<form:form  action="/tasks/${project.id}" method="post" modelAttribute="newTask">
    					<form:hidden path="owner" value="${userId}"/>
    					<form:hidden path="selectedProject" value="${project.id}"/>
   						<div class=" mb-3 row col-sm-10">
   							<form:label path="ticket" class="form-label" >Add a Task Ticket for this team:</form:label>  							
    						<form:textarea path="ticket" class="form-control "  />
    						<form:errors path="ticket" class="text-danger"/>
    					</div>
    					<button class="btn btn-success" type="submit" >Submit</button>
    				</form:form>
    			</div>
    			<div class="tasks" style="margin: 50px auto;" >
    				<h3>Tasks:</h3>
    				<c:forEach var="task" items="${taskList}" >
    					<fmt:formatDate value="${task.createdAt}" type="both" pattern="hh:mm aa, MMM dd" var="formattedDate"/>
    					<h6>Added By <span>${userName}</span> at <span>${formattedDate}</span>: </h6>
    					<p>${task.ticket}</p>
    				</c:forEach>
    			</div>
   			</div>
   		</div>
    		
    </body>
    </html>