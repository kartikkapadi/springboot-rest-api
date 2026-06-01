<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Vehicle</title>
<style>
* { margin:0; padding:0; box-sizing:border-box; font-family:Arial,sans-serif; }

body {
    height: 100vh;
    display: flex;
    justify-content: center;
    align-items: center;
    background: linear-gradient(135deg, #1a0a00 0%, #3d1a00 45%, #1a0808 100%);
    overflow: hidden;
    position: relative;
}

/* ── Road ── */
.road {
    position: fixed; bottom:0; left:0; right:0;
    height:38px; background:#1a0a00;
    border-top:3px solid #2e1500; z-index:0;
}
.road-line {
    position:absolute; bottom:14px;
    height:4px; width:60px;
    background:rgba(255,180,100,0.2); border-radius:2px;
}

/* ── Vehicle watermarks ── */
.veh {
    position: fixed; fill:white; opacity:0.12;
    pointer-events:none; z-index:0;
}
@keyframes float1 { 0%,100%{transform:translateY(0)} 50%{transform:translateY(-8px)} }
@keyframes float2 { 0%,100%{transform:translateY(0)} 50%{transform:translateY(-10px)} }
@keyframes drift  { 0%,100%{transform:translateX(0)} 50%{transform:translateX(6px)} }

/* ── Card ── */
.container {
    width: 450px;
    background: rgba(255,255,255,0.97);
    padding: 36px 34px 28px;
    border-radius: 16px;
    box-shadow: 0 12px 40px rgba(0,0,0,0.55);
    position: relative; z-index:1;
}
.card-header { text-align:center; margin-bottom:24px; }

.badge {
    display:inline-block; background:rgba(255,94,98,0.12);
    color:#ff5e62; font-size:11px; padding:3px 12px;
    border-radius:20px; border:1px solid rgba(255,94,98,0.3);
    margin-bottom:10px; font-weight:700; letter-spacing:0.8px;
}
h1 { font-size:22px; font-weight:700; color:#1a0808; margin:0; }

/* ── Form grid ── */
.form-grid { display:grid; grid-template-columns:1fr 1fr; gap:14px 16px; }
.form-group { display:flex; flex-direction:column; }
.form-group.full { grid-column:1/-1; }

label {
    font-size:12px; font-weight:700; color:#7a5050;
    text-transform:uppercase; letter-spacing:0.6px; margin-bottom:6px;
}
.icon-wrap { position:relative; }
.icon-wrap .ico {
    position:absolute; left:11px; top:50%;
    transform:translateY(-50%); font-size:15px; font-style:normal;
}
input {
    padding:11px 12px 11px 34px;
    border:1.5px solid #f0dada; border-radius:9px;
    font-size:14px; color:#1a0808; outline:none;
    background:#fff8f8; width:100%;
    transition:border-color .2s, box-shadow .2s;
}
input:focus {
    border-color:#ff5e62;
    box-shadow:0 0 0 3px rgba(255,94,98,0.15);
    background:white;
}
input[readonly] {
    background:#f5f5f5; color:#999;
    cursor:not-allowed; border-color:#e8e8e8;
}

button {
    margin-top:22px; width:100%; padding:13px;
    background:linear-gradient(135deg,#ff9966,#ff5e62);
    color:white; border:none; border-radius:10px;
    font-size:16px; font-weight:700; cursor:pointer;
    letter-spacing:0.4px;
    box-shadow:0 4px 14px rgba(255,94,98,0.4);
    transition:transform .2s, box-shadow .2s;
}
button:hover {
    transform:translateY(-2px);
    box-shadow:0 8px 20px rgba(255,94,98,0.55);
}

.divider { height:1px; background:#fde8e8; margin:20px 0 0; }

a {
    display:block; text-align:center; margin-top:16px;
    text-decoration:none; color:#ff5e62;
    font-size:13px; font-weight:600;
}
a:hover { text-decoration:underline; }
</style>
</head>
<body>

<!-- Road -->
<div class="road">
    <div class="road-line" style="left:5%"></div>
    <div class="road-line" style="left:22%"></div>
    <div class="road-line" style="left:40%"></div>
    <div class="road-line" style="left:58%"></div>
    <div class="road-line" style="left:75%"></div>
    <div class="road-line" style="left:90%"></div>
</div>

<!-- SEDAN -->
<svg class="veh" style="width:200px;top:3%;left:0%;animation:float1 7s ease-in-out infinite" viewBox="0 0 220 95">
    <path d="M15,62 L12,62 L12,52 C12,48 14,45 18,43 L55,30 C62,18 78,12 108,12 L152,12 C178,12 190,22 196,35 L208,50 L208,62 L195,62 Q193,48 178,48 Q163,48 161,62 L59,62 Q57,48 42,48 Q27,48 25,62Z"/>
    <ellipse cx="42" cy="63" rx="16" ry="16"/><ellipse cx="42" cy="63" rx="9" ry="9" fill="#1a0808"/>
    <ellipse cx="178" cy="63" rx="16" ry="16"/><ellipse cx="178" cy="63" rx="9" ry="9" fill="#1a0808"/>
    <rect x="60" y="15" width="38" height="22" rx="3" fill="#1a0808" opacity=".4"/>
    <rect x="103" y="15" width="42" height="22" rx="3" fill="#1a0808" opacity=".4"/>
    <rect x="196" y="46" width="12" height="10" rx="2" fill="#ffe082" opacity=".9"/>
    <rect x="10" y="50" width="10" height="7" rx="2" fill="#ff7043" opacity=".9"/>
</svg>

<!-- TRUCK -->
<svg class="veh" style="width:245px;top:2%;right:0%;animation:float2 9s ease-in-out 1s infinite" viewBox="0 0 300 100">
    <rect x="5" y="25" width="180" height="55" rx="5"/>
    <rect x="185" y="10" width="110" height="70" rx="6"/>
    <rect x="190" y="16" width="50" height="30" rx="4" fill="#1a0808" opacity=".5"/>
    <rect x="248" y="16" width="40" height="30" rx="4" fill="#1a0808" opacity=".5"/>
    <line x1="185" y1="40" x2="185" y2="80" stroke="#1a0808" stroke-width="3"/>
    <ellipse cx="40" cy="82" rx="16" ry="16"/><ellipse cx="40" cy="82" rx="8" ry="8" fill="#1a0808"/>
    <ellipse cx="100" cy="82" rx="16" ry="16"/><ellipse cx="100" cy="82" rx="8" ry="8" fill="#1a0808"/>
    <ellipse cx="245" cy="82" rx="16" ry="16"/><ellipse cx="245" cy="82" rx="8" ry="8" fill="#1a0808"/>
    <rect x="290" y="48" width="10" height="16" rx="2" fill="#ffe082" opacity=".9"/>
    <rect x="0" y="44" width="8" height="12" rx="2" fill="#ff7043" opacity=".9"/>
</svg>

<!-- MOTORCYCLE -->
<svg class="veh" style="width:125px;bottom:9%;left:2%;animation:float1 6s ease-in-out 0.5s infinite" viewBox="0 0 150 110">
    <ellipse cx="30" cy="82" rx="24" ry="24"/><ellipse cx="30" cy="82" rx="13" ry="13" fill="#1a0808"/>
    <ellipse cx="120" cy="82" rx="24" ry="24"/><ellipse cx="120" cy="82" rx="13" ry="13" fill="#1a0808"/>
    <path d="M30,82 L55,55 L80,50 L100,55 L120,82"/>
    <path d="M55,55 L60,28 L80,22 L90,28 L80,50"/>
    <ellipse cx="73" cy="35" rx="14" ry="8"/>
    <rect x="56" y="20" width="28" height="8" rx="4"/>
    <line x1="80" y1="50" x2="100" y2="35" stroke="white" stroke-width="4" stroke-linecap="round"/>
    <rect x="118" y="65" width="12" height="8" rx="2" fill="#ffe082" opacity=".9"/>
</svg>

<!-- BUS -->
<svg class="veh" style="width:255px;bottom:8%;right:0%;animation:float2 10s ease-in-out 2s infinite" viewBox="0 0 320 100">
    <rect x="5" y="10" width="310" height="68" rx="8"/>
    <rect x="15" y="18" width="40" height="28" rx="3" fill="#1a0808" opacity=".5"/>
    <rect x="63" y="18" width="40" height="28" rx="3" fill="#1a0808" opacity=".5"/>
    <rect x="111" y="18" width="40" height="28" rx="3" fill="#1a0808" opacity=".5"/>
    <rect x="159" y="18" width="40" height="28" rx="3" fill="#1a0808" opacity=".5"/>
    <rect x="207" y="18" width="40" height="28" rx="3" fill="#1a0808" opacity=".5"/>
    <rect x="255" y="18" width="50" height="28" rx="3" fill="#1a0808" opacity=".5"/>
    <rect x="130" y="52" width="50" height="26" rx="3" fill="#1a0808" opacity=".3"/>
    <ellipse cx="55" cy="80" rx="16" ry="16"/><ellipse cx="55" cy="80" rx="8" ry="8" fill="#1a0808"/>
    <ellipse cx="255" cy="80" rx="16" ry="16"/><ellipse cx="255" cy="80" rx="8" ry="8" fill="#1a0808"/>
    <rect x="0" y="28" width="8" height="20" rx="2" fill="#ff7043" opacity=".9"/>
    <rect x="312" y="28" width="8" height="20" rx="2" fill="#ffe082" opacity=".9"/>
</svg>

<!-- SUV -->
<svg class="veh" style="width:165px;top:38%;left:0%;animation:drift 8s ease-in-out 1.5s infinite" viewBox="0 0 210 95">
    <rect x="10" y="28" width="190" height="50" rx="8"/>
    <path d="M30,28 L45,8 L165,8 L180,28Z"/>
    <rect x="48" y="12" width="45" height="22" rx="3" fill="#1a0808" opacity=".45"/>
    <rect x="98" y="12" width="60" height="22" rx="3" fill="#1a0808" opacity=".45"/>
    <ellipse cx="45" cy="80" rx="15" ry="15"/><ellipse cx="45" cy="80" rx="8" ry="8" fill="#1a0808"/>
    <ellipse cx="165" cy="80" rx="15" ry="15"/><ellipse cx="165" cy="80" rx="8" ry="8" fill="#1a0808"/>
    <rect x="195" y="38" width="12" height="14" rx="2" fill="#ffe082" opacity=".9"/>
    <rect x="2" y="38" width="12" height="14" rx="2" fill="#ff7043" opacity=".9"/>
</svg>

<!-- SPORTS CAR -->
<svg class="veh" style="width:180px;top:35%;right:0%;animation:float1 7.5s ease-in-out 3s infinite" viewBox="0 0 230 80">
    <path d="M5,55 L5,46 C5,42 8,38 14,36 L50,26 C62,10 82,6 115,6 L162,6 C188,6 202,16 212,30 L225,46 L225,55 L210,55 Q208,40 192,40 Q176,40 174,55 L55,55 Q53,40 37,40 Q21,40 19,55Z"/>
    <ellipse cx="37" cy="56" rx="17" ry="17"/><ellipse cx="37" cy="56" rx="9" ry="9" fill="#1a0808"/>
    <ellipse cx="192" cy="56" rx="17" ry="17"/><ellipse cx="192" cy="56" rx="9" ry="9" fill="#1a0808"/>
    <path d="M55,26 L60,10 L160,10 L175,26Z" fill="#1a0808" opacity=".4"/>
    <rect x="214" y="40" width="13" height="10" rx="2" fill="#ffe082" opacity=".9"/>
    <rect x="3" y="42" width="10" height="8" rx="2" fill="#ff7043" opacity=".9"/>
</svg>

<!-- Form Card -->
<div class="container">
    <div class="card-header">
        <div class="badge">EDIT RECORD</div>
        <h1>Update Vehicle</h1>
    </div>

    <form action="edit" method="get">
        <div class="form-grid">

            <div class="form-group full">
                <label>Vehicle ID <span style="font-weight:400;text-transform:none;letter-spacing:0;font-size:11px">(read-only)</span></label>
                <div class="icon-wrap">
                    <i class="ico">#</i>
                    <input type="number" name="id" value="${vech.id}" readonly>
                </div>
            </div>

            <div class="form-group">
                <label>Type</label>
                <div class="icon-wrap">
                    <i class="ico">🚗</i>
                    <input type="text" name="type" value="${vech.type}" required>
                </div>
            </div>

            <div class="form-group">
                <label>Company</label>
                <div class="icon-wrap">
                    <i class="ico">🏭</i>
                    <input type="text" name="company" value="${vech.company}" required>
                </div>
            </div>

            <div class="form-group full">
                <label>Model</label>
                <div class="icon-wrap">
                    <i class="ico">📋</i>
                    <input type="text" name="model" value="${vech.model}" required>
                </div>
            </div>

            <div class="form-group full">
                <label>Price (₹)</label>
                <div class="icon-wrap">
                    <i class="ico">₹</i>
                    <input type="number" step="0.01" name="price" value="${vech.price}" required>
                </div>
            </div>

        </div>
        <button type="submit">Update Vehicle</button>
    </form>

    <div class="divider"></div>
    <a href="dis">← Back to Display</a>
</div>

</body>
</html>