package com.example.FeedbackAppApplication.dao;

import com.example.FeedbackAppApplication.model.Feedback;
import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

@Repository
public class FeedbackDAO {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    public FeedbackDAO() {
    }
    public FeedbackDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    public int save(Feedback feedback) {        
        String sql = "INSERT INTO feedbacks (name, book_name, feedback) VALUES (?, ?, ?)";
        
        try {
            int rows = jdbcTemplate.update(sql, 
                feedback.getName(), 
                feedback.getBookName(), 
                feedback.getFeedback());
            return rows;
            
        } catch (Exception e) {
            throw e;
        }
    }
}