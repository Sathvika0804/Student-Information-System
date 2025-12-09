package StudentInfo_system;

//import java.io.*;
//import javax.servlet.*;
//import javax.servlet.http.*;
//import java.sql.*;
//
//public class UpdateDetails extends HttpServlet {
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
//            throws ServletException, IOException {
//
//        String fullname = req.getParameter("fullname");
//        String rollno = req.getParameter("rollno");
//        String collegename = req.getParameter("collegename");
//        String branch = req.getParameter("branch");
//        String email = req.getParameter("email");
//        String phone = req.getParameter("phone");
//        String password = req.getParameter("password");
//
//        PrintWriter out = resp.getWriter();
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con = DriverManager.getConnection(
//                "jdbc:mysql://localhost:3306/student_info", "root", "root");
//
//            String sql = "UPDATE studentinfo SET FULLNAME=?, COLLEGENAME=?, BRANCH=?, phone=?, password=? WHERE ROLLNO=? AND email=?";
//            PreparedStatement ps = con.prepareStatement(sql);
//            ps.setString(1, fullname);
//            ps.setString(2, collegename);
//            ps.setString(3, branch);
//            ps.setString(4, phone);
//            ps.setString(5, password);
//            ps.setString(6, rollno);
//            ps.setString(7, email);
//
//            int rowsUpdated = ps.executeUpdate();
//            ps.close();
//            con.close();
//
//            if (rowsUpdated > 0) {
//                out.write("success");
//            } else {
//                out.write("failure");
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            out.write("error: " + e.getMessage());
//        }
//    }
//}


import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class UpdateDetails extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String name = req.getParameter("name");
        String rollno = req.getParameter("rollno");
        String college = req.getParameter("college");
        String branch = req.getParameter("branch");
        String pass = req.getParameter("pass");
        String phone = req.getParameter("phone");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_info", "root", "root");

            PreparedStatement ps = con.prepareStatement("UPDATE studentinfo SET fullname=?, collegename=?, branch=?, password=?, phone=? WHERE rollno=?");
            ps.setString(1, name);
            ps.setString(2, college);
            ps.setString(3, branch);
            ps.setString(4, pass);
            ps.setString(5, phone);
            ps.setString(6, rollno);

            int i = ps.executeUpdate();
            if (i > 0) {
                res.sendRedirect("index.html");
            } else {
                res.getWriter().println("Update Failed");
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("Error: " + e.getMessage());
        }
    }
}

