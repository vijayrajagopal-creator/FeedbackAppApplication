package com.example.FeedbackAppApplication.config;

import com.example.FeedbackAppApplication.servlet.FeedbackServlet;
import com.example.FeedbackAppApplication.dao.FeedbackDAO;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class ServletConfiguration {
    @Bean
    public FeedbackDAO feedbackDAO(JdbcTemplate jdbcTemplate) {        
        return new FeedbackDAO(jdbcTemplate);
    }
    @Bean
    public ServletRegistrationBean<FeedbackServlet> feedbackServletRegistration(FeedbackDAO feedbackDAO) {
        FeedbackServlet servlet = new FeedbackServlet(feedbackDAO);
        
        ServletRegistrationBean<FeedbackServlet> registrationBean = 
            new ServletRegistrationBean<>(servlet, "/feedback");
        
        registrationBean.setLoadOnStartup(1);
        registrationBean.setName("FeedbackServlet");        
        return registrationBean;
    }
}