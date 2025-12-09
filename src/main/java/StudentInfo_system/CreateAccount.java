package StudentInfo_system;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class CreateAccount extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        
        PrintWriter pw = resp.getWriter();

        // Read form parameters (must match HTML 'name' attributes)
        String fullName = req.getParameter("name");
        String rollNo = req.getParameter("roll");
        String collegeName = req.getParameter("college");
        String branch = req.getParameter("branch");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String phoneStr = req.getParameter("phone");

        try {
            // Validate phone number (basic check for 10 digits)
            if (phoneStr == null || !phoneStr.matches("\\d{10}")) {
                pw.println("<h2 style='color:red; text-align:center;'>Invalid or missing phone number! Must be 10 digits.</h2>");
                return;
            }

            long phone = Long.parseLong(phoneStr); // Safe parsing now

            // DB logic
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_info", "root", "root");

            // Check if account already exists
            PreparedStatement checkStmt = con.prepareStatement("SELECT * FROM studentinfo WHERE email = ? OR ROLLNO = ?");
            checkStmt.setString(1, email);
            checkStmt.setString(2, rollNo);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                // User already exists
                pw.println("<html><body style='text-align:center;'>");
                pw.println("<h3 style='color:red;'>Account already exists! Please login.</h3>");
                pw.println("<a href='login.html'>Go to Login</a>");
                pw.println("</body></html>");
            } else {
                // Insert new user
                PreparedStatement insertStmt = con.prepareStatement(
                    "INSERT INTO studentinfo (FULLNAME, ROLLNO, COLLEGENAME, BRANCH, email, password, phone) VALUES (?, ?, ?, ?, ?, ?, ?)"
                );
                insertStmt.setString(1, fullName);
                insertStmt.setString(2, rollNo);
                insertStmt.setString(3, collegeName);
                insertStmt.setString(4, branch);
                insertStmt.setString(5, email);
                insertStmt.setString(6, password);
                insertStmt.setLong(7, phone);

                int result = insertStmt.executeUpdate();

                if (result > 0) {
                    pw.println("<html><body style='text-align:center; background-color: #e6ffe6;'>");
                    pw.println("<h2 style='color:green;'>Registration Successful!</h2>");
                    pw.println("<a href='login.html'>Click here to Login</a>");
                    pw.println("</body></html>");
                } else {
                    pw.println("<h3 style='color:red; text-align:center;'>Failed to register. Please try again.</h3>");
                }
                insertStmt.close();
            }

            rs.close();
            checkStmt.close();
            con.close();

        } catch (Exception e) {
            pw.println("<h3 style='color:red; text-align:center;'>Something went wrong. Please try again.</h3>");
            e.printStackTrace(pw); // Optional: for debugging
        }
    }
}
