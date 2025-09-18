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
        <title>User Form</title>
        <link rel="stylesheet" href="/webjars/bootstrap/css/bootstrap.min.css">
        <script src="/webjars/bootstrap/js/bootstrap.min.js"></script>
        
    </head>
    <body>
    <div  style="display:flex;
    			flex-direction:column;
    			
    			align-items: center;" >
    <div style="margin-left:150px; text:center;" class="container at-6"  >
   	 	<h1 style="color: rgb(154,3,255);" >Project Manager</h1>
    	<h6>A place for teams to share projects.</h6>
    
    </div>
    <div class="container at-6" style="display:flex; 
    					justify-content: space-around;
    					align-items:flex-start;
    					margin:50px; " >
    <div  >
    	<h1>Register</h1>
    	<form:form action="/register" method="post" modelAttribute="newUser" >
    		<div class="form-group" >
       			<form:label path="userName" class="form-label" >User Name: </form:label>
       			<form:input path="userName" class="form-control" />
       			<form:errors path="userName" class="text-danger" />
       		</div>
       		<div class="form-group" >
       			<form:label path="email" class="form-label" >Email: </form:label>
       			<form:input path="email" type="email" class="form-control" />
       			<form:errors path="email" class="text-danger" />
       		</div>
       		<div class="form-group" >
       			<form:label path="password" class="form-label" >Password: </form:label>
       			<form:input path="password" type="password" class="form-control" />
       		    <form:errors path="password" class="text-danger" />
       		</div>
       			<div class="form-group" >
       			<form:label path="confirm" class="form-label" >Confirm Password: </form:label>
       			<form:input path="confirm" type="password" class="form-control" />
       			<form:errors path="confirm" class="text-danger" />  
       		</div>
       		<button style="margin-top: 20px ; " class="btn btn-primary" type="submit">Submit</button>
    	</form:form>
    </div>
    <div  >
    	<h1>Login</h1>
    	<form:form action="/login" method="post" modelAttribute="newLogin" >
    		<div class="form-group" >
       			<form:label path="email" class="form-label" >Email: </form:label>
       			<form:input path="email" type="email" class="form-control" />
       			<form:errors path="email" class="text-danger" />
       		</div>
       		<div class="form-group" >
       			<form:label path="password" class="form-label" >Password: </form:label>
       			<form:input path="password" type="password" class="form-control" />
       			<form:errors path="password" class="text-danger" />
       		</div>
       		<button style="margin-top: 20px ;  " class="btn btn-primary" type="submit">Submit</button>
       		
    	</form:form>
    </div>
    </div>
    </div>
    </body>
    </html>