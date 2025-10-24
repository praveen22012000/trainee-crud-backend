package cors;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebFilter("/*")
public class Cors implements Filter
{

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException
    {
       //servletRequest is a general request object (HttpServletRequest) tells Java:Treat this as an HTTP request I can use HTTP-specific methods
        HttpServletRequest request = (HttpServletRequest) servletRequest;

        //servletResponse is a general response object. (HttpServletResponse) tells Java: Treat this as an HTTP response so I can set headers, status codes, or write JSON.
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        //“Hey browser, it’s okay for web pages from any origin (any domain) to access this server’s resources.
        response.setHeader("Access-Control-Allow-Origin","*");

        //This line tells the browser which HTTP methods are allowed to be used when making requests from another origin (for example, from your React frontend to your Java backend).
        response.setHeader("Access-Control-Allow-Methods","POST,GET,PUT,OPTIONS,DELETE");

        //“Yes browser, you are allowed to include these headers in your requests to me.”
        response.setHeader("Access-Control-Allow-Headers","Content-Type,Authorization");

        //“It’s okay to send credentials (like cookies, HTTP authentication, or client-side certificates) along with cross-origin requests.”
        response.setHeader("Access-Control-Allow-Credentials","true");

        //request.getMethod() :- This gets the HTTP method of the incoming request (like GET, POST, PUT, DELETE, or OPTIONS).
        //"OPTIONS".equalsIgnoreCase(...):- Checks whether the HTTP method is OPTIONS,equalsIgnoreCase ignores letter case (so options or OPTIONS both match).
        if("OPTIONS".equalsIgnoreCase(request.getMethod()))
        {
            response.setStatus(HttpServletResponse.SC_OK);
            return;
        }

        filterChain.doFilter(request,response);
    }
}
