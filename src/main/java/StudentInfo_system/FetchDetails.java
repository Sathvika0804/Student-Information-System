//package StudentInfo_system;
//
//import java.io.*;
//import java.sql.*;
//import javax.servlet.*;
//import javax.servlet.http.*;
//
//public class FetchDetails extends HttpServlet {
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        PrintWriter pw = response.getWriter();
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con = DriverManager.getConnection(
//                    "jdbc:mysql://localhost:3306/student_info", "root", "root");
//
//            PreparedStatement ps = con.prepareStatement("SELECT * FROM studentinfo");
//            ResultSet rs = ps.executeQuery();
//
//            pw.println("<html><head><title>All Students</title>"
//            		+ "<style>"
//            		+ "body { font-family: Arial; padding: 20px; }"
//            		+ "table { width: 95%; margin: auto; border-collapse: collapse; box-shadow: 0 0 10px #ccc; }"
//            		+ "th, td { padding: 10px; border: 1px solid #ccc; text-align: center; }"
//            		+ "th, td { padding: 10px; border: 1px solid #ccc; text-align: center; }"
//            		+ ".edit-btn { background-color: green; color: white; padding: 6px 12px; border: none; border-radius: 5px; cursor: pointer; }"
//            		+ ".delete-btn { background-color: red; color: white; padding: 6px 12px; border: none; border-radius: 5px; cursor: pointer; }"
//            		+ "td[contenteditable='true'] { background-color: #ffffcc; }"
//            		+ "input.password-input { border: none; background: transparent; text-align: center; }"
//            		+ "</style></head><body>");
//
//            pw.println("<h2 style='text-align:center;'>All Registered Students</h2>"
//            		+ "<table>"
//            		+ "<tr><th>Name</th><th>Roll No</th><th>College</th><th>Branch</th><th>Email</th><th>Phone</th><th>Password</th><th>Actions</th></tr>");
//
//            while (rs.next()) {
//                String fullname = rs.getString("FULLNAME");
//                String rollno = rs.getString("ROLLNO");
//                String collegename = rs.getString("COLLEGENAME");
//                String branch = rs.getString("BRANCH");
//                String email = rs.getString("email");
//                String phone = rs.getString("phone");
//                String password = rs.getString("password");
//
//                pw.println("<tr>");
//                pw.println("<td contenteditable='false'>" + fullname + "</td>");
//                pw.println("<td contenteditable='false'>" + rollno + "</td>");
//                pw.println("<td contenteditable='false'>" + collegename + "</td>");
//                pw.println("<td contenteditable='false'>" + branch + "</td>");
//                pw.println("<td contenteditable='false'>" + email + "</td>");
//                pw.println("<td contenteditable='false'>" + phone + "</td>");
//                pw.println("<td><input class='password-input' type='password' value='" + password + "' readonly></td>");
//                pw.println("<td>");
//                pw.println("<button class='edit-btn' onclick='editRow(this)'>Edit</button> ");
//                pw.println("<button class='delete-btn' onclick='deleteRow(this)'>Delete</button>");
//                pw.println("</td>");
//                pw.println("</tr>");
//            }
//
//            pw.println("</table>");
//
//            pw.println("<script>");
//            pw.println("function editRow(button) {");
//            pw.println("  var row = button.parentNode.parentNode;");
//            pw.println("  var isEdit = button.textContent === 'Edit';");
//
//            pw.println("  if (isEdit) {");
//            pw.println("    for (var i = 0; i <= 5; i++) {");
//            pw.println("      if (i === 1 || i === 4) continue;");
//            pw.println("      row.cells[i].contentEditable = 'true';");
//            pw.println("      row.cells[i].style.backgroundColor = '#ffffcc';");
//            pw.println("    }");
//            pw.println("    var passwordInput = row.cells[6].children[0];");
//            pw.println("    passwordInput.readOnly = false;");
//            pw.println("    passwordInput.style.backgroundColor = '#ffffcc';");
//            pw.println("    button.textContent = 'Update';");
//            pw.println("  } else {");
//            pw.println("    var fullname = row.cells[0].textContent.trim();");
//            pw.println("    var rollno = row.cells[1].textContent.trim();");
//            pw.println("    var collegename = row.cells[2].textContent.trim();");
//            pw.println("    var branch = row.cells[3].textContent.trim();");
//            pw.println("    var email = row.cells[4].textContent.trim();");
//            pw.println("    var phone = row.cells[5].textContent.trim();");
//            pw.println("    var password = row.cells[6].children[0].value;");
//
//            pw.println("    var xhr = new XMLHttpRequest();");
//            pw.println("    xhr.open('POST', 'UpdateDetails', true);");
//            pw.println("    xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');");
//            pw.println("    xhr.onreadystatechange = function() {");
//            pw.println("      if (xhr.readyState === 4 && xhr.status === 200) {");
//            pw.println("        if (xhr.responseText.trim() === 'success') {");
//            pw.println("          window.location.href = 'login.html';");
//            pw.println("        } else {");
//            pw.println("          alert('Update failed: ' + xhr.responseText);");
//            pw.println("        }");
//            pw.println("      }");
//            pw.println("    };");
//
//            pw.println("    var params = 'fullname=' + fullname");
//            pw.println("      + '&rollno=' + rollno");
//            pw.println("      + '&collegename=' + collegename");
//            pw.println("      + '&branch=' + branch");
//            pw.println("      + '&email=' + email");
//            pw.println("      + '&phone=' + phone");
//            pw.println("      + '&password=' + password;");
//
//            pw.println("    xhr.send(params);");
//
//            pw.println("    for (var i = 0; i <= 5; i++) {");
//            pw.println("      row.cells[i].contentEditable = 'false';");
//            pw.println("      row.cells[i].style.backgroundColor = '';");
//            pw.println("    }");
//            pw.println("    passwordInput.readOnly = true;");
//            pw.println("    passwordInput.style.backgroundColor = 'transparent';");
//            pw.println("    button.textContent = 'Edit';");
//            pw.println("  }");
//            pw.println("}");
//
//            pw.println("function deleteRow(button) {");
//            pw.println("  var row = button.parentNode.parentNode;");
//            pw.println("  if (confirm('Are you sure you want to delete this student?')) {");
//            pw.println("    row.remove();");
//            pw.println("  }");
//            pw.println("}");
//            pw.println("</script>");
//
//            pw.println("</body></html>");
//
//            con.close();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            pw.println("<h3>Error loading data.</h3>");
//        }
//    }
//}


package StudentInfo_system;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class FetchDetails extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter pw = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student_info", "root", "root");

            PreparedStatement ps = con.prepareStatement("SELECT * FROM studentinfo");
            ResultSet rs = ps.executeQuery();

            pw.println("<html><head><title>All Students</title>"
            		+ "<style>"
            		+ "body { font-family: Arial; padding: 20px; }"
            		+ "table { width: 95%; margin: auto; border-collapse: collapse; box-shadow: 0 0 10px #ccc; }"
            		+ "th, td { padding: 10px; border: 1px solid #ccc; text-align: center; }"
            		+ "th, td { padding: 10px; border: 1px solid #ccc; text-align: center; }"
            		+ ".edit-btn { background-color: green; color: white; padding: 6px 12px; border: none; border-radius: 5px; cursor: pointer; }"
            		+ ".delete-btn { background-color: red; color: white; padding: 6px 12px; border: none; border-radius: 5px; cursor: pointer; }"
            		+ "td[contenteditable='true'] { background-color: #ffffcc; }"
            		+ "input.password-input { border: none; background: transparent; text-align: center; }"
            		+ "</style></head><body>");

            pw.println("<h2 style='text-align:center;'>All Registered Students</h2>"
            		+ "<table>"
            		+ "<tr><th>Name</th><th>Roll No</th><th>College</th><th>Branch</th><th>Email</th><th>Phone</th><th>Password</th><th>Actions</th></tr>");

            while (rs.next()) {
                String fullname = rs.getString("FULLNAME");
                String rollno = rs.getString("ROLLNO");
                String collegename = rs.getString("COLLEGENAME");
                String branch = rs.getString("BRANCH");
                String email = rs.getString("email");
                String phone = rs.getString("phone");
                String password = rs.getString("password");

                pw.println("<tr>");
                pw.println("<td contenteditable='false'>" + fullname + "</td>");
                pw.println("<td contenteditable='false'>" + rollno + "</td>");
                pw.println("<td contenteditable='false'>" + collegename + "</td>");
                pw.println("<td contenteditable='false'>" + branch + "</td>");
                pw.println("<td contenteditable='false'>" + email + "</td>");
                pw.println("<td contenteditable='false'>" + phone + "</td>");
                pw.println("<td><input class='password-input' type='password' value='" + password + "' readonly></td>");
                pw.println("<td>");
                pw.println("<button class='edit-btn' onclick='editRow(this)'>Edit</button> ");
                pw.println("<button class='delete-btn' onclick='deleteRow(this)'>Delete</button>");
                pw.println("</td>");
                pw.println("</tr>");
            }

            pw.println("</table>");

            pw.println("<script>");
            pw.println("function editRow(button) {");
            pw.println("  var row = button.parentNode.parentNode;");
            pw.println("  var isEdit = button.textContent === 'Edit';");

            pw.println("  if (isEdit) {");
            pw.println("    for (var i = 0; i <= 5; i++) {");
            pw.println("      if (i === 1 || i === 4) continue;");
            pw.println("      row.cells[i].contentEditable = 'true';");
            pw.println("      row.cells[i].style.backgroundColor = '#ffffcc';");
            pw.println("    }");
            pw.println("    var passwordInput = row.cells[6].children[0];");
            pw.println("    passwordInput.readOnly = false;");
            pw.println("    passwordInput.style.backgroundColor = '#ffffcc';");
            pw.println("    button.textContent = 'Update';");
            pw.println("  } else {");
            pw.println("    var fullname = row.cells[0].textContent.trim();");
            pw.println("    var rollno = row.cells[1].textContent.trim();");
            pw.println("    var collegename = row.cells[2].textContent.trim();");
            pw.println("    var branch = row.cells[3].textContent.trim();");
            pw.println("    var email = row.cells[4].textContent.trim();");
            pw.println("    var phone = row.cells[5].textContent.trim();");
            pw.println("    var password = row.cells[6].children[0].value;");

            pw.println("    var xhr = new XMLHttpRequest();");
            pw.println("    xhr.open('POST', 'UpdateDetails', true);");
            pw.println("    xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');");
            pw.println("    xhr.onreadystatechange = function() {");
            pw.println("      if (xhr.readyState === 4 && xhr.status === 200) {");
            pw.println("        if (xhr.responseText.trim() === 'success') {");
            pw.println("          window.location.href = 'login.html';");
            pw.println("        } else {");
            pw.println("          alert('Update failed: ' + xhr.responseText);");
            pw.println("        }");
            pw.println("      }");
            pw.println("    };");

            pw.println("    var params = 'fullname=' + fullname");
            pw.println("      + '&rollno=' + rollno");
            pw.println("      + '&collegename=' + collegename");
            pw.println("      + '&branch=' + branch");
            pw.println("      + '&email=' + email");
            pw.println("      + '&phone=' + phone");
            pw.println("      + '&password=' + password;");

            pw.println("    xhr.send(params);");

            pw.println("    for (var i = 0; i <= 5; i++) {");
            pw.println("      row.cells[i].contentEditable = 'false';");
            pw.println("      row.cells[i].style.backgroundColor = '';");
            pw.println("    }");
            pw.println("    passwordInput.readOnly = true;");
            pw.println("    passwordInput.style.backgroundColor = 'transparent';");
            pw.println("    button.textContent = 'Edit';");
            pw.println("  }");
            pw.println("}");

            pw.println("function deleteRow(button) {");
            pw.println("  var row = button.parentNode.parentNode;");
            pw.println("  if (confirm('Are you sure you want to delete this student?')) {");
            pw.println("    row.remove();");
            pw.println("  }");
            pw.println("}");
            pw.println("</script>");

            pw.println("</body></html>");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            pw.println("<h3>Error loading data.</h3>");
        }
    }
}

