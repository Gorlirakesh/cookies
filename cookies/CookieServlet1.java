import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class CookieServlet1 extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        
        Cookie c = new Cookie("username", "Remo");

    
        c.setMaxAge(60 * 60);

        res.addCookie(c);

        out.println("<html><body>");
        out.println("<h3>Cookie Created Successfully</h3>");
        out.println("</body></html>");
    }
}