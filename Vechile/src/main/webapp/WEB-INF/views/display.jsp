<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display Vehicles</title>
<style>
* { margin:0; padding:0; box-sizing:border-box; font-family:Arial,sans-serif; }

body {
    background: linear-gradient(135deg, #0d1b2a 0%, #1a1040 50%, #0d0d2a 100%);
    min-height: 100vh;
    padding: 30px;
    position: relative;
    overflow-x: hidden;
}

/* ── Road ── */
.road {
    position: fixed; bottom:0; left:0; right:0;
    height:34px; background:#0a0a1a;
    border-top:3px solid #1a1a3a; z-index:0;
}
.road-line {
    position:absolute; bottom:12px;
    height:4px; width:50px;
    background:rgba(200,180,255,0.18); border-radius:2px;
}

/* ── Vehicle watermarks ── */
.veh {
    position: fixed; fill:white; opacity:0.09;
    pointer-events:none; z-index:0;
}
@keyframes float1 { 0%,100%{transform:translateY(0)} 50%{transform:translateY(-7px)} }
@keyframes float2 { 0%,100%{transform:translateY(0)} 50%{transform:translateY(-10px)} }
@keyframes drift  { 0%,100%{transform:translateX(0)} 50%{transform:translateX(5px)} }

/* ── Main card ── */
.container {
    width: 95%; max-width: 1100px;
    margin: auto;
    background: rgba(255,255,255,0.97);
    padding: 24px 26px;
    border-radius: 16px;
    box-shadow: 0 12px 40px rgba(0,0,0,0.5);
    position: relative; z-index:1;
}

/* ── Top bar ── */
.top-bar {
    display: flex; justify-content:space-between;
    align-items:center; margin-bottom:20px;
}
.page-title { font-size:20px; font-weight:700; color:#0d1b2a; }
.badge {
    display:inline-block; background:rgba(102,126,234,0.12);
    color:#667eea; font-size:10px; padding:2px 10px;
    border-radius:20px; border:1px solid rgba(102,126,234,0.3);
    font-weight:700; letter-spacing:0.8px;
    margin-left:10px; vertical-align:middle;
}
.home-btn {
    text-decoration:none;
    background:linear-gradient(135deg,#667eea,#764ba2);
    color:white; padding:9px 18px;
    border-radius:8px; font-size:13px; font-weight:700;
    box-shadow:0 3px 10px rgba(102,126,234,0.4);
    transition:transform .2s;
}
.home-btn:hover { transform:translateY(-1px); }

/* ── Stats strip ── */
.stats {
    display:grid; grid-template-columns:repeat(3,1fr);
    gap:10px; margin-bottom:20px;
}
.stat { background:#f8f7ff; border-radius:10px; padding:12px 14px; border:1px solid #ede8ff; }
.stat-label { font-size:11px; color:#9b8ec4; font-weight:700; text-transform:uppercase; letter-spacing:0.5px; }
.stat-val { font-size:22px; font-weight:700; color:#0d1b2a; margin-top:2px; }

/* ── Table ── */
table { width:100%; border-collapse:collapse; }
thead tr { background:linear-gradient(135deg,#667eea,#764ba2); }
thead th {
    color:white; padding:13px 14px;
    font-size:12px; font-weight:700;
    text-transform:uppercase; letter-spacing:0.6px; text-align:center;
}
thead th:first-child { border-radius:8px 0 0 0; }
thead th:last-child  { border-radius:0 8px 0 0; }

tbody tr { border-bottom:1px solid #f0ecff; transition:background .15s; }
tbody tr:hover { background:#f8f7ff; }
tbody td { padding:12px 14px; text-align:center; font-size:14px; color:#2d1f4a; }
tbody td:first-child { font-weight:700; color:#667eea; }

.type-badge {
    display:inline-block; background:#ede8ff;
    color:#5a3ea8; font-size:11px;
    padding:3px 10px; border-radius:12px; font-weight:700;
}
.price-val { font-weight:700; color:#1a7a3c; }

/* ── Action buttons ── */
.btn {
    display:inline-block; padding:6px 14px;
    border-radius:6px; color:white;
    font-size:12px; font-weight:700;
    text-decoration:none;
    transition:transform .15s, box-shadow .15s;
}
.btn:hover { transform:translateY(-1px); }
.delete { background:linear-gradient(135deg,#ff6b6b,#e74c3c); box-shadow:0 2px 8px rgba(231,76,60,0.35); }
.update { background:linear-gradient(135deg,#2ecc71,#27ae60); box-shadow:0 2px 8px rgba(39,174,96,0.35); }
.delete:hover { box-shadow:0 4px 12px rgba(231,76,60,0.5); }
.update:hover { box-shadow:0 4px 12px rgba(39,174,96,0.5); }

/* ── Pagination ── */
.pagination {
    display:flex; justify-content:center;
    align-items:center; gap:6px; margin-top:20px;
}
.pagination a {
    padding:7px 13px; border-radius:7px;
    background:linear-gradient(135deg,#667eea,#764ba2);
    color:white; font-size:13px; font-weight:700;
    text-decoration:none;
    box-shadow:0 2px 8px rgba(102,126,234,0.3);
    transition:transform .15s;
}
.pagination a:hover { transform:translateY(-1px); }
.pagination .pg-nav {
    background:#f0ecff; color:#667eea;
    box-shadow:none; border:1px solid #ded8ff;
}
</style>
</head>
<body>

<!-- Road -->
<div class="road">
    <div class="road-line" style="left:4%"></div>
    <div class="road-line" style="left:18%"></div>
    <div class="road-line" style="left:33%"></div>
    <div class="road-line" style="left:48%"></div>
    <div class="road-line" style="left:63%"></div>
    <div class="road-line" style="left:78%"></div>
    <div class="road-line" style="left:91%"></div>
</div>

<!-- SEDAN -->
<svg class="veh" style="width:190px;top:2%;left:0%;animation:float1 7s ease-in-out infinite" viewBox="0 0 220 95">
    <path d="M15,62 L12,62 L12,52 C12,48 14,45 18,43 L55,30 C62,18 78,12 108,12 L152,12 C178,12 190,22 196,35 L208,50 L208,62 L195,62 Q193,48 178,48 Q163,48 161,62 L59,62 Q57,48 42,48 Q27,48 25,62Z"/>
    <ellipse cx="42" cy="63" rx="16" ry="16"/><ellipse cx="42" cy="63" rx="9" ry="9" fill="#0d1b2a"/>
    <ellipse cx="178" cy="63" rx="16" ry="16"/><ellipse cx="178" cy="63" rx="9" ry="9" fill="#0d1b2a"/>
    <rect x="60" y="15" width="38" height="22" rx="3" fill="#0d1b2a" opacity=".4"/>
    <rect x="103" y="15" width="42" height="22" rx="3" fill="#0d1b2a" opacity=".4"/>
    <rect x="196" y="46" width="12" height="10" rx="2" fill="#ffe082" opacity=".9"/>
    <rect x="10" y="50" width="10" height="7" rx="2" fill="#ff7043" opacity=".9"/>
</svg>

<!-- TRUCK -->
<svg class="veh" style="width:230px;top:1%;right:0%;animation:float2 9s ease-in-out 1s infinite" viewBox="0 0 300 100">
    <rect x="5" y="25" width="180" height="55" rx="5"/>
    <rect x="185" y="10" width="110" height="70" rx="6"/>
    <rect x="190" y="16" width="50" height="30" rx="4" fill="#0d1b2a" opacity=".5"/>
    <rect x="248" y="16" width="40" height="30" rx="4" fill="#0d1b2a" opacity=".5"/>
    <ellipse cx="40" cy="82" rx="16" ry="16"/><ellipse cx="40" cy="82" rx="8" ry="8" fill="#0d1b2a"/>
    <ellipse cx="100" cy="82" rx="16" ry="16"/><ellipse cx="100" cy="82" rx="8" ry="8" fill="#0d1b2a"/>
    <ellipse cx="245" cy="82" rx="16" ry="16"/><ellipse cx="245" cy="82" rx="8" ry="8" fill="#0d1b2a"/>
    <rect x="290" y="48" width="10" height="16" rx="2" fill="#ffe082" opacity=".9"/>
    <rect x="0" y="44" width="8" height="12" rx="2" fill="#ff7043" opacity=".9"/>
</svg>

<!-- MOTORCYCLE -->
<svg class="veh" style="width:115px;bottom:8%;left:1%;animation:float1 6s ease-in-out 0.5s infinite" viewBox="0 0 150 110">
    <ellipse cx="30" cy="82" rx="24" ry="24"/><ellipse cx="30" cy="82" rx="13" ry="13" fill="#0d1b2a"/>
    <ellipse cx="120" cy="82" rx="24" ry="24"/><ellipse cx="120" cy="82" rx="13" ry="13" fill="#0d1b2a"/>
    <path d="M30,82 L55,55 L80,50 L100,55 L120,82"/>
    <path d="M55,55 L60,28 L80,22 L90,28 L80,50"/>
    <ellipse cx="73" cy="35" rx="14" ry="8"/>
    <rect x="56" y="20" width="28" height="8" rx="4"/>
    <line x1="80" y1="50" x2="100" y2="35" stroke="white" stroke-width="4" stroke-linecap="round"/>
</svg>

<!-- BUS -->
<svg class="veh" style="width:240px;bottom:7%;right:0%;animation:float2 10s ease-in-out 2s infinite" viewBox="0 0 320 100">
    <rect x="5" y="10" width="310" height="68" rx="8"/>
    <rect x="15" y="18" width="40" height="28" rx="3" fill="#0d1b2a" opacity=".5"/>
    <rect x="63" y="18" width="40" height="28" rx="3" fill="#0d1b2a" opacity=".5"/>
    <rect x="111" y="18" width="40" height="28" rx="3" fill="#0d1b2a" opacity=".5"/>
    <rect x="159" y="18" width="40" height="28" rx="3" fill="#0d1b2a" opacity=".5"/>
    <rect x="207" y="18" width="40" height="28" rx="3" fill="#0d1b2a" opacity=".5"/>
    <ellipse cx="55" cy="80" rx="16" ry="16"/><ellipse cx="55" cy="80" rx="8" ry="8" fill="#0d1b2a"/>
    <ellipse cx="255" cy="80" rx="16" ry="16"/><ellipse cx="255" cy="80" rx="8" ry="8" fill="#0d1b2a"/>
    <rect x="0" y="28" width="8" height="20" rx="2" fill="#ff7043" opacity=".9"/>
    <rect x="312" y="28" width="8" height="20" rx="2" fill="#ffe082" opacity=".9"/>
</svg>

<!-- SPORTS CAR -->
<svg class="veh" style="width:155px;top:40%;left:0%;animation:drift 8s ease-in-out 1.5s infinite" viewBox="0 0 230 80">
    <path d="M5,55 L5,46 C5,42 8,38 14,36 L50,26 C62,10 82,6 115,6 L162,6 C188,6 202,16 212,30 L225,46 L225,55 L210,55 Q208,40 192,40 Q176,40 174,55 L55,55 Q53,40 37,40 Q21,40 19,55Z"/>
    <ellipse cx="37" cy="56" rx="17" ry="17"/><ellipse cx="37" cy="56" rx="9" ry="9" fill="#0d1b2a"/>
    <ellipse cx="192" cy="56" rx="17" ry="17"/><ellipse cx="192" cy="56" rx="9" ry="9" fill="#0d1b2a"/>
    <rect x="214" y="40" width="13" height="10" rx="2" fill="#ffe082" opacity=".9"/>
    <rect x="3" y="42" width="10" height="8" rx="2" fill="#ff7043" opacity=".9"/>
</svg>

<!-- SUV -->
<svg class="veh" style="width:155px;top:38%;right:0%;animation:float1 7.5s ease-in-out 3s infinite" viewBox="0 0 210 95">
    <rect x="10" y="28" width="190" height="50" rx="8"/>
    <path d="M30,28 L45,8 L165,8 L180,28Z"/>
    <rect x="48" y="12" width="45" height="22" rx="3" fill="#0d1b2a" opacity=".45"/>
    <rect x="98" y="12" width="60" height="22" rx="3" fill="#0d1b2a" opacity=".45"/>
    <ellipse cx="45" cy="80" rx="15" ry="15"/><ellipse cx="45" cy="80" rx="8" ry="8" fill="#0d1b2a"/>
    <ellipse cx="165" cy="80" rx="15" ry="15"/><ellipse cx="165" cy="80" rx="8" ry="8" fill="#0d1b2a"/>
    <rect x="195" y="38" width="12" height="14" rx="2" fill="#ffe082" opacity=".9"/>
</svg>

<!-- Main Container -->
<div class="container">
    <div class="top-bar">
        <div>
            <span class="page-title">Vehicle Details</span>
            <span class="badge">FLEET LIST</span>
        </div>
        <a href="get" class="home-btn">Home</a>
    </div>

    <!-- Stats Strip -->
    <div class="stats">
        <div class="stat">
            <div class="stat-label">Total Vehicles</div>
            <div class="stat-val">${totalCount}</div>
        </div>
        <div class="stat">
            <div class="stat-label">Current Page</div>
            <div class="stat-val">${currentPage + 1} / ${totalPages}</div>
        </div>
        <div class="stat">
            <div class="stat-label">Records / Page</div>
            <div class="stat-val">5</div>
        </div>
    </div>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Type</th>
                <th>Company</th>
                <th>Model</th>
                <th>Price</th>
                <th>Delete</th>
                <th>Update</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="v" items="${list}">
            <tr>
                <td>${v.id}</td>
                <td><span class="type-badge">${v.type}</span></td>
                <td>${v.company}</td>
                <td>${v.model}</td>
                <td class="price-val">₹${v.price}</td>
                <td><a href="delete?id=${v.id}" class="btn delete">Delete</a></td>
                <td><a href="update?id=${v.id}" class="btn update">Update</a></td>
            </tr>
            </c:forEach>
        </tbody>
    </table>

    <div class="pagination">
        <c:if test="${currentPage > 0}">
            <a href="dis?page=${currentPage-1}" class="pg-nav">← Prev</a>
        </c:if>
        <c:forEach begin="0" end="${totalPages-1}" var="i">
            <a href="dis?page=${i}">${i+1}</a>
        </c:forEach>
        <c:if test="${currentPage < totalPages-1}">
            <a href="dis?page=${currentPage+1}" class="pg-nav">Next →</a>
        </c:if>
    </div>
</div>

</body>
</html>