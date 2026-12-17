
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Check whether user is logged in
        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.html");
            return;
        }

        String username =
            (String) session.getAttribute("username");

        UserDAO dao = new UserDAO();

        List<User> users = dao.getAllUsers();

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>SportsMeet Welcome</title>");

        out.println("<style>");
        out.println("body { font-family: Arial; "
                + "background-color: #eaf1f8; "
                + "text-align: center; padding: 30px; }");

        out.println("h1 { color: #174b80; }");

        out.println("table { width: 75%; margin: auto; "
                + "border-collapse: collapse; background: white; }");

        out.println("th, td { padding: 12px; "
                + "border: 1px solid #ccc; }");

        out.println("th { background: #174b80; color: white; }");

        out.println("a { color: #174b80; }");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<h1>Welcome to SportsMeet!</h1>");

        out.println("<h3>Hello, "
                + escapeHtml(username) + "</h3>");

        out.println("<h2>Registered Users</h2>");

        out.println("<table>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Username</th>");
        out.println("<th>Email</th>");
        out.println("</tr>");

        for (User user : users) {

            out.println("<tr>");

            out.println("<td>" + user.getId() + "</td>");

            out.println("<td>"
                    + escapeHtml(user.getUsername()) + "</td>");

            out.println("<td>"
                    + escapeHtml(user.getEmail()) + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><br>");

        out.println("<a href='LogoutServlet'>Logout</a>");

        out.println("<br><br>");

        out.println("<footer>");
        out.println("Register Number: 721225ITDA05");
        out.println("</footer>");

        out.println("</body>");
        out.println("</html>");
    }

    private String escapeHtml(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
