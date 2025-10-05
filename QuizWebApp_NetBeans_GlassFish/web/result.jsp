<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
<title>Kết quả</title>
<style>
body { text-align:center; font-family:Arial; background:#eaeaea; }
.box { margin-top:100px; display:inline-block; background:white; padding:30px; border-radius:10px; }
</style>
</head>
<body>
<div class="box">
  <h2>Kết quả của bạn</h2>
  <p>Bạn trả lời đúng <b><%=request.getAttribute("score")%></b> / <b><%=request.getAttribute("total")%></b> câu</p>
</div>
</body>
</html>
