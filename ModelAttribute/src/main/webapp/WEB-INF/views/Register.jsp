<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>

<style>
    body{
        font-family: Arial, sans-serif;
        background-color: #f2f2f2;
    }

    .container{
        width: 300px;
        margin: 100px auto;
        padding: 20px;
        background-color: white;
        border-radius: 10px;
        box-shadow: 0px 0px 10px gray;
    }

    h2{
        text-align: center;
    }

    input[type="text"],
    input[type="password"]{
        width: 100%;
        padding: 10px;
        margin-top: 10px;
        margin-bottom: 15px;
    }

    input[type="submit"]{
        width: 100%;
        padding: 10px;
        background-color: blue;
        color: white;
        border: none;
        cursor: pointer;
    }

    input[type="submit"]:hover{
        background-color: darkblue;
    }
</style>

</head>
<body>

<div class="container">

    <h2>Login Form</h2>

    <form action="get">

        <label>Username</label>
        <input type="text" name="username" >

        <label>Password</label>
        <input type="password" name="password">

        <input type="submit" value="Submit">

    </form>

</div>

</body>
</html>