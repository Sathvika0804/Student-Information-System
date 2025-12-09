//package StudentInfo_system;
//
//import java.io.*;
//import java.sql.*;
//import javax.servlet.*;
//import javax.servlet.http.*;
//
//public class LoginInfo extends HttpServlet {
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        String email = req.getParameter("email");
//        String password = req.getParameter("pass");
//        String usertype = req.getParameter("usertype");
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_info", "root", "root");
//            PreparedStatement ps = con.prepareStatement("SELECT * FROM studentinfo WHERE email=? AND password=?");
//            ps.setString(1, email);
//            ps.setString(2, password);
//            ResultSet rs = ps.executeQuery();
//
//            if (rs.next()) {
//                HttpSession session = req.getSession();
//                session.setAttribute("email", email);
//                session.setAttribute("usertype", usertype);
//
//                if ("admin".equals(usertype)) {
//                    resp.sendRedirect("FetchDetails");
//                } else {
//                    resp.sendRedirect("StudentDashboard");
//                }
//            } else {
//                RequestDispatcher rd = req.getRequestDispatcher("login.html");
//                rd.include(req, resp);
//                resp.getWriter().println("<h3 style='color:red;'>Invalid login</h3>");
//            }
//            con.close();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}



package StudentInfo_system;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginInfo extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("pass");
        String usertype = req.getParameter("usertype");

        // -------------------------------
        // 🔹 Step 1: Hardcoded admin
        // -------------------------------
        if ("admin".equals(usertype) && "admin@gmail.com".equals(email) && "admin123".equals(password)) {
            HttpSession session = req.getSession();
            session.setAttribute("email", email);
            session.setAttribute("usertype", "admin");
            resp.sendRedirect("FetchDetails");  // Admin dashboard
            return;
        }

        // -------------------------------
        // 🔹 Step 2: Student login via DB
        // -------------------------------
        if ("student".equals(usertype)) {
            try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}   // may throw ClassNotFoundException

            try (
                Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student_info", "root", "root"
                );
                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM studentinfo WHERE email=? AND password=?"
                )
            ) {
                ps.setString(1, email);
                ps.setString(2, password);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        HttpSession session = req.getSession();
                        session.setAttribute("email", email);
                        session.setAttribute("usertype", "student");
                        resp.sendRedirect("StudentDashboard");
                    } else {
                        RequestDispatcher rd = req.getRequestDispatcher("login.html");
                        rd.include(req, resp);
                        resp.getWriter().println("<h3 style='color:red;'>Invalid Student Login</h3>");
                    }
                }
            } catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            return;
        }

        // -------------------------------
        // 🔹 Step 3: Invalid role
        // -------------------------------
        RequestDispatcher rd = req.getRequestDispatcher("login.html");
        rd.include(req, resp);
        resp.getWriter().println("<h3 style='color:red;'>Invalid role selected</h3>");
    }
}
