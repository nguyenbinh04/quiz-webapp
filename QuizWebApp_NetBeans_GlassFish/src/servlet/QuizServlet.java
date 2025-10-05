package servlet;

import dao.QuestionDAO;
import model.Question;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

public class QuizServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        QuestionDAO dao = new QuestionDAO();
        List<Question> questions = dao.getAllQuestions();
        request.setAttribute("questions", questions);
        RequestDispatcher rd = request.getRequestDispatcher("quiz.jsp");
        rd.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int score = 0;
        QuestionDAO dao = new QuestionDAO();
        List<Question> questions = dao.getAllQuestions();

        for (Question q : questions) {
            String ans = request.getParameter("q" + q.getId());
            if (ans != null) {
                try {
                    if (Integer.parseInt(ans) == q.getCorrectOption()) {
                        score++;
                    }
                } catch (NumberFormatException ex) {
                    // ignore
                }
            }
        }

        request.setAttribute("score", score);
        request.setAttribute("total", questions.size());
        RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
        rd.forward(request, response);
    }
}
