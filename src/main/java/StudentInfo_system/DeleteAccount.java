package StudentInfo_system;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class DeleteAccount extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String email = request.getParameter("email");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_info", "root", "root");

            PreparedStatement ps = con.prepareStatement("DELETE FROM studentinfo WHERE email=?");
            ps.setString(1, email);

            int rowsDeleted = ps.executeUpdate();

            if (rowsDeleted > 0) {
                response.sendRedirect("index.html");
            } else {
                response.getWriter().println("<h3 style='color:red;'>Failed to delete record.</h3>");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h3 style='color:red;'>An error occurred while deleting.</h3>");
        }
    }
}

