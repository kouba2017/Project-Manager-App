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
        <title>new Project</title>
        <link rel="stylesheet" href="/webjars/bootstrap/css/bootstrap.min.css">
        <script src="/webjars/bootstrap/js/bootstrap.min.js"></script>
        
    </head>
    <body>
    <div >
    	<div style="display:flex;
    				justify-content:space-between;
    				margin:30px;" >
    		<div>
    			<h1>Create Project</h1>
    		</div>
    		
    	</div>
    	<div class="container at-6" >
    		<form:form action="/projects/new" method="post" modelAttribute="newProject" >
    			<form:hidden value="${userId}" path="teamLead" />
    			<div class="form-group" >
       				<form:label path="title" class="form-label" >Project Title: </form:label>
       				<form:input path="title"  class="form-control" />
       				<form:errors path="title" class="text-danger" />
       			</div>
       			<div class="form-group" >
       				<form:label path="description" class="form-label" >Project Description: </form:label>
       				<form:textarea path="description" class="form-control" />
       				<form:errors path="description" class="text-danger" />
       			</div>
       			<div class="form-group" >
       				<form:label path="dueDate" class="form-label" >Due Date: </form:label>
       				<form:input type="date" path="dueDate" class="form-control"  />
       				<form:errors path="dueDate" class="text-danger" />
       			</div>
       			<div  style="margin-top: 20px ; position:absolute;right:120px; ">
       				<button  class="btn btn-primary" type="submit">Submit</button>
       				<a class="btn btn-secondary" href="/dashboard">Cancel</a>
       			</div>
       					
    		</form:form>
    	</div>
    		
    </div>
    </body>
    </html>