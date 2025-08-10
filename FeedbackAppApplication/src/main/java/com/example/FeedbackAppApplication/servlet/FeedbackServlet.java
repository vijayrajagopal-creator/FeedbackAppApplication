package com.example.FeedbackAppApplication.servlet;

import com.example.FeedbackAppApplication.dao.FeedbackDAO;
import com.example.FeedbackAppApplication.model.Feedback;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class FeedbackServlet extends HttpServlet {
    
    private final FeedbackDAO feedbackDAO;
    
    public FeedbackServlet(FeedbackDAO feedbackDAO) {
        this.feedbackDAO = feedbackDAO;
        System.out.println("FeedbackServlet created with injected FeedbackDAO: " + 
                          feedbackDAO.getClass().getSimpleName());
    }
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        try {
            req.getRequestDispatcher("/WEB-INF/views/feedback-form.jsp").forward(req, resp);
        } catch (Exception e) {
            resp.setContentType("text/html");
            PrintWriter out = resp.getWriter();
            out.println(getHtmlForm());
        }
    }
    
  @Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
        throws ServletException, IOException {
    
    String name = req.getParameter("name");
    String bookName = req.getParameter("bookName");
    String feedbackText = req.getParameter("feedback");
    
    Feedback fb = new Feedback(
        name == null ? "" : name,
        bookName == null ? "" : bookName,
        feedbackText == null ? "" : feedbackText
    );
    
    String message;
    try {
        int rows = feedbackDAO.save(fb);
        if (rows > 0) {
            message = "Thank you! Your feedback was saved successfully.";
        } else {
            message = "Sorry, there was an error saving your feedback.";
        }
    } catch (Exception e) {
        message = "Error saving feedback: " + e.getMessage();
    }
    req.setAttribute("message", message);
    req.getRequestDispatcher("/WEB-INF/views/feedback-result.jsp").forward(req, resp);
}

    private String getHtmlForm() {
        return """
            <!DOCTYPE html>
            <html>
            <head><title>Feedback Form</title></head>
            <body>
                <h2>Book Feedback Form</h2>
                <form method="post" action="/feedback">
                    <p>Name: <input type="text" name="name" /></p>
                    <p>Book Name: <input type="text" name="bookName" /></p>
                    <p>Feedback: <textarea name="feedback"></textarea></p>
                    <p><input type="submit" value="Submit Feedback" /></p>
                </form>
            </body>
            </html>
            """;
    }
}