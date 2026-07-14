<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>

<style>

body{
    font-family: Arial;
    background-color:#f2f2f2;
}

.container{

    width:350px;
    margin:100px auto;
    background:white;
    padding:20px;
    border-radius:10px;
    box-shadow:0px 0px 10px gray;
}

input{

    width:100%;
    padding:10px;
    margin-top:10px;
    margin-bottom:15px;
}

button{

    width:100%;
    padding:10px;
    background:green;
    color:white;
    border:none;
    font-size:18px;
    cursor:pointer;
}

button:hover{

    background:darkgreen;
}

</style>

</head>

<body>

<div class="container">

<h2 align="center">User Login</h2>

<form action="login" method="post">

<label>Email</label>

<input
type="email"
name="email"
placeholder="Enter Email"
required>

<label>Password</label>

<input
type="password"
name="password"
placeholder="Enter Password"
required>

<input
type="checkbox"
name="remember"
value="yes">

Remember Me

<br><br>

<button type="submit">

Login

</button>

</form>

</div>

</body>
</html>