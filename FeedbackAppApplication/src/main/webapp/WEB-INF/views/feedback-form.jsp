<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Submit Feedback</title>
    <style>
      body {
        font-family: Arial, sans-serif;
        margin: 50px;
        background-color: #f5f5f5;
      }
      .container {
        background-color: white;
        padding: 30px;
        border-radius: 8px;
        box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
        max-width: 600px;
        margin: 0 auto;
      }
      h2 {
        color: #333;
        text-align: center;
        margin-bottom: 30px;
      }
      table {
        width: 100%;
        border-collapse: collapse;
        margin: 20px 0;
      }
      td {
        padding: 12px;
        vertical-align: top;
      }
      label {
        font-weight: bold;
        color: #555;
      }
      input[type="text"],
      textarea {
        width: 100%;
        padding: 8px;
        border: 2px solid #ddd;
        border-radius: 4px;
        font-size: 14px;
        box-sizing: border-box;
      }
      input[type="text"]:focus,
      textarea:focus {
        border-color: #4caf50;
        outline: none;
      }
      input[type="submit"] {
        background-color: #4caf50;
        color: white;
        padding: 12px 30px;
        border: none;
        border-radius: 4px;
        cursor: pointer;
        font-size: 16px;
        margin: 20px auto;
        display: block;
      }
      input[type="submit"]:hover {
        background-color: #45a049;
      }
      .required {
        color: red;
      }
    </style>
    <script>
      function showAlert() {
        alert(
          "Thank you for submitting your feedback! Your response has been recorded."
        );
        return true; // Allow form submission to proceed
      }

      function validateForm() {
        var name = document.forms["feedbackForm"]["name"].value;
        var bookName = document.forms["feedbackForm"]["bookName"].value;
        var feedback = document.forms["feedbackForm"]["feedback"].value;

        if (name == "" || bookName == "" || feedback == "") {
          alert("All fields are required. Please fill out the complete form.");
          return false;
        }

        return showAlert();
      }
    </script>
  </head>
  <body>
    <div class="container">
      <h2>Submit Your Book Feedback</h2>

      <form
        name="feedbackForm"
        action="${pageContext.request.contextPath}/feedback"
        method="post"
        onsubmit="return validateForm()"
      >
        <table>
          <tr>
            <td style="width: 30%">
              <label for="name"
                >Your Name: <span class="required">*</span></label
              >
            </td>
            <td style="width: 70%">
              <input
                type="text"
                id="name"
                name="name"
                placeholder="Enter your full name"
              />
            </td>
          </tr>

          <tr>
            <td>
              <label for="bookName"
                >Book Name: <span class="required">*</span></label
              >
            </td>
            <td>
              <input
                type="text"
                id="bookName"
                name="bookName"
                placeholder="Enter the book title"
              />
            </td>
          </tr>

          <tr>
            <td>
              <label for="feedback"
                >Your Feedback: <span class="required">*</span></label
              >
            </td>
            <td>
              <textarea
                id="feedback"
                name="feedback"
                rows="6"
                cols="40"
                placeholder="Share your thoughts about the book..."
              ></textarea>
            </td>
          </tr>

          <tr>
            <td colspan="2" style="text-align: center">
              <input type="submit" value="Submit Feedback" />
            </td>
          </tr>
        </table>
      </form>

      <p style="text-align: center; color: #666; font-size: 12px">
        <span class="required">*</span> All fields are required
      </p>
    </div>
  </body>
</html>
