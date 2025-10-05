<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Question" %>
<html>
<head>
<title>Quiz</title>
<style>
body { font-family: Arial; background: #f5f5f5; }
.container { width: 600px; margin: auto; background: #fff; padding: 20px; border-radius: 10px; }
button { background: #2196F3; color: white; border: none; padding: 10px 20px; border-radius: 5px; }
</style>
</head>
<body>
<div class="container">
  <h2>Bài Quiz</h2>
  <form method="post" action="quiz">
    <%
      List<Question> list = (List<Question>) request.getAttribute("questions");
      int i = 1;
      if (list != null) {
        for (Question q : list) {
    %>
      <p><b><%=i++%>. <%=q.getQuestionText()%></b></p>
      <label><input type="radio" name="q<%=q.getId()%>" value="1"> <%=q.getOption1()%></label><br>
      <label><input type="radio" name="q<%=q.getId()%>" value="2"> <%=q.getOption2()%></label><br>
      <label><input type="radio" name="q<%=q.getId()%>" value="3"> <%=q.getOption3()%></label><br><br>
    <%   }
      } else {
    %>
      <p>Không có câu hỏi. Hãy kiểm tra kết nối đến database và bảng questions.</p>
    <% } %>
    <button type="submit">Nộp bài</button>
  </form>
</div>
</body>
</html>
