package StudentInfo_system;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.net.URLEncoder;

public class StudentDashboard extends HttpServlet {
	
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("email") == null) {
            resp.sendRedirect("login.html");
            return;
        }

        String email = session.getAttribute("email").toString();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_info", "root", "root");
            PreparedStatement ps = con.prepareStatement("SELECT * FROM studentinfo WHERE email=?");
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String url = "StudentEdit.html?" +
                    "fullname=" + URLEncoder.encode(rs.getString("FULLNAME"), "UTF-8") +
                    "&rollno=" + URLEncoder.encode(rs.getString("ROLLNO"), "UTF-8") +
                    "&collegename=" + URLEncoder.encode(rs.getString("COLLEGENAME"), "UTF-8") +
                    "&branch=" + URLEncoder.encode(rs.getString("BRANCH"), "UTF-8") +
                    "&email=" + URLEncoder.encode(rs.getString("email"), "UTF-8") +
                    "&password=" + URLEncoder.encode(rs.getString("password"), "UTF-8") +
                    "&phone=" + URLEncoder.encode(rs.getString("phone"), "UTF-8");

                resp.sendRedirect(url);
            } else {
                resp.sendRedirect("login.html?error=notfound");
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("error.html");
        }
    }
}

