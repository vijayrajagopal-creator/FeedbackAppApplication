<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Feedback Result</title>
    <style>
      body {
        font-family: Arial, sans-serif;
        margin: 50px;
        background-color: #f5f5f5;
      }
      .container {
        background: white;
        padding: 30px;
        border-radius: 8px;
        box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
        max-width: 600px;
        margin: 0 auto;
        text-align: center;
      }
      .message {
        font-size: 18px;
        color: #333;
      }
      a {
        color: #4caf50;
        text-decoration: none;
      }
    </style>
  </head>
  <body>
    <div class="container">
      <p class="message">${message}</p>
      <a href="${pageContext.request.contextPath}/feedback"
        >Submit Another Feedback</a
      >
    </div>
  </body>
</html>
