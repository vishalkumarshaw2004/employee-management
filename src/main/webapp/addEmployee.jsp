<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Add Employee</h2>
<s:form action="addEmployee" method="post">
    <s:textfield name="employee.name" label="Name"/><br>
    <s:textfield name="employee.department" label="Department"/><br>
    <s:textfield name="employee.salary" label="Salary"/><br>
    <s:submit value="Add Employee"/>
    </s:form>
</body>
</html>