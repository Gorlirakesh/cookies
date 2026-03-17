import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ReadCookieServlet1 extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        Cookie[] cookies = req.getCookies();

        out.println("<html><body>");

        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals("username")) {
                    out.println("<h3>Welcome " + c.getValue() + "</h3>");
                }
            }
        } else {
            out.println("<h3>No cookies found</h3>");
        }

        out.println("</body></html>");
    }
}