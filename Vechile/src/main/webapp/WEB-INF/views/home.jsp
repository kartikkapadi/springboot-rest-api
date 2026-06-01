<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Vehicle Management System</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,sans-serif;
}

body{
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background:linear-gradient(135deg,#0d1b2a 0%,#1b3a5c 50%,#0d2137 100%);
    overflow:hidden;
    position:relative;
}

/* Road */

.road{
    position:fixed;
    bottom:0;
    left:0;
    right:0;
    height:38px;
    background:#1a1a2e;
    border-top:3px solid #2a2a4a;
    z-index:0;
}

.road-line{
    position:absolute;
    bottom:14px;
    height:4px;
    width:60px;
    background:rgba(255,255,200,0.25);
    border-radius:2px;
}

/* Vehicle Watermarks */

.veh{
    position:fixed;
    fill:white;
    opacity:0.13;
    pointer-events:none;
    z-index:0;
}

@keyframes float1{
    0%,100%{
        transform:translateY(0px);
    }
    50%{
        transform:translateY(-8px);
    }
}

@keyframes float2{
    0%,100%{
        transform:translateY(0px);
    }
    50%{
        transform:translateY(-10px);
    }
}

/* Main Card */

.container{
    width:380px;
    background:rgba(255,255,255,0.97);
    padding:40px 32px;
    border-radius:18px;
    box-shadow:0 12px 40px rgba(0,0,0,0.5);
    text-align:center;
    position:relative;
    z-index:1;
}

.badge{
    display:inline-block;
    background:rgba(0,123,255,0.1);
    color:#007bff;
    font-size:11px;
    padding:4px 12px;
    border-radius:20px;
    border:1px solid rgba(0,123,255,0.25);
    margin-bottom:18px;
    font-weight:bold;
}

h1{
    font-size:24px;
    color:#0d1b2a;
    margin-bottom:10px;
}

.sub{
    font-size:13px;
    color:#6b7a8d;
    letter-spacing:1px;
    text-transform:uppercase;
    margin-bottom:28px;
}

/* Buttons */

.container a{
    display:block;
    text-decoration:none;
    color:white;
    padding:14px;
    margin:14px 0;
    border-radius:10px;
    font-size:16px;
    font-weight:bold;
    transition:0.3s;
}

/* Register */

.container a:nth-of-type(1){
    background:linear-gradient(135deg,#007bff,#0056d2);
    box-shadow:0 4px 14px rgba(0,120,255,0.35);
}

/* Display */

.container a:nth-of-type(2){
    background:linear-gradient(135deg,#17a2b8,#0e7a8a);
    box-shadow:0 4px 14px rgba(23,162,184,0.35);
}

/* Search */

.container a:nth-of-type(3){
    background:linear-gradient(135deg,#6f42c1,#4a1fa8);
    box-shadow:0 4px 14px rgba(111,66,193,0.35);
}

.container a:hover{
    transform:translateY(-3px) scale(1.03);
}

/* Hover Glow */

.container a:nth-of-type(1):hover{
    box-shadow:0 8px 20px rgba(0,120,255,0.5);
}

.container a:nth-of-type(2):hover{
    box-shadow:0 8px 20px rgba(23,162,184,0.5);
}

.container a:nth-of-type(3):hover{
    box-shadow:0 8px 20px rgba(111,66,193,0.5);
}

</style>

</head>
<body>

<!-- Road -->

<div class="road">

    <div class="road-line" style="left:5%"></div>
    <div class="road-line" style="left:22%"></div>
    <div class="road-line" style="left:39%"></div>
    <div class="road-line" style="left:56%"></div>
    <div class="road-line" style="left:73%"></div>
    <div class="road-line" style="left:88%"></div>

</div>

<!-- Car -->

<svg class="veh"
style="width:210px;top:4%;left:1%;animation:float1 7s ease-in-out infinite"
viewBox="0 0 220 95">

<path d="M15,62 L12,62 L12,52 C12,48 14,45 18,43 L55,30
C62,18 78,12 108,12 L152,12 C178,12 190,22 196,35
L208,50 L208,62 L195,62 Q193,48 178,48 Q163,48 161,62
L59,62 Q57,48 42,48 Q27,48 25,62 Z"/>

<ellipse cx="42" cy="63" rx="16" ry="16"/>
<ellipse cx="178" cy="63" rx="16" ry="16"/>

</svg>

<!-- Truck -->

<svg class="veh"
style="width:250px;top:3%;right:0%;animation:float2 9s ease-in-out infinite"
viewBox="0 0 300 100">

<rect x="5" y="25" width="180" height="55" rx="5"/>
<rect x="185" y="10" width="110" height="70" rx="6"/>

</svg>

<!-- Main Container -->

<div class="container">

    <div class="badge">Fleet Dashboard</div>

    <h1>Vehicle Management System</h1>

    <p class="sub">Manage • Track • Monitor</p>

    <a href="save">Register Vehicle</a>

    <a href="dis">Display Vehicles</a>

    <a href="search.jsp">Search Vehicle</a>

</div>

</body>
</html>