<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="javax.servlet.http.Cookie"%>

<%
    // Get session email
    String email = (String)session.getAttribute("email");

    // If session does not exist, go back to login page
    if(email == null)
    {
        response.sendRedirect("Login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home Page</title>

<style>

body{
    font-family:Arial;
    background:#f2f2f2;
}

.container{

    width:500px;
    margin:80px auto;
    background:white;
    padding:20px;
    border-radius:10px;
    box-shadow:0px 0px 10px gray;

}

table{

    width:100%;
    border-collapse:collapse;
}

table,tr,td{

    border:1px solid black;
    padding:10px;
}

button{

    padding:10px;
    width:100%;
    background:red;
    color:white;
    border:none;
    font-size:18px;
    cursor:pointer;
}

</style>

</head>

<body>

<div class="container">

<h2 align="center">

Welcome

<%=email%>

</h2>

<h3>Cookie Information</h3>

<table>

<tr>

<td><b>Cookie Name</b></td>

<td><b>Cookie Value</b></td>

</tr>

<%

Cookie cookies[] = request.getCookies();

if(cookies!=null)
{

    for(Cookie c : cookies)
    {

%>

<tr>

<td>

<%=c.getName()%>

</td>

<td>

<%=c.getValue()%>

</td>

</tr>

<%

    }

}

%>

</table>

<br>

<form action="logout" method="post">

<button>

Logout

</button>

</form>

</div>

</body>

</html>