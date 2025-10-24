package services;


import com.google.gson.Gson;
import dao.ContributionDao;
import model.Contribution;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;

@WebServlet("/contributions")
public class ContributionServlet extends HttpServlet {
    private final Gson gson = new Gson();
    private final ContributionDao contributionDao = new ContributionDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");

        /* Creates a BufferedReader object named reader. It reads the body of the HTTP request from the client,
        You can now use reader to read the data line by line or pass it to a parser like Gson.
        getReader() is a method of HttpServletRequest,it returns a BufferedReader object.Purpose: to read the body of the HTTP request as text.
         */

        /* why BufferedReader reader = request.getReader() is included in the try block
        BufferedReader implements the AutoCloseable interface,Any resource that implements AutoCloseable can be used in try-with-resources.
        Java will automatically close the resource (here, the reader) when the try block ends, even if an exception occurs.
           */
        /*
         request → represents the HTTP request sent by the client (for example, from a web page or API call).
         getReader() → gives you a BufferedReader object that can read the body (content) of that HTTP request.
         So the reader object is used to read the data that the client sent — usually in JSON, form data, or plain text.
        */

        try(BufferedReader reader = request.getReader()) {


            /* contribution → This is the variable name that will hold the Java object after conversion.
            gson is an instance of the Gson library, which is used to convert between JSON and Java objects.fromJson() is a built-in method of Gson.Purpose: Converts JSON text into a Java object
            reader is the BufferedReader that reads the JSON sent in the POST request body.Tells Gson “convert the JSON into an object of the Contribution class”.
             */
            Contribution contribution = gson.fromJson(reader, Contribution.class);

            if (contribution == null)
            {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

                /* response is an instance of HttpServletResponse.,It is used in servlets to send data back to the client,
                getWriter() is a method of HttpServletResponse.Purpose:Returns a PrintWriter object.This PrintWriter allows you to write text (like HTML, JSON, or plain text) to the HTTP response body.
                write() is a method of the PrintWriter class.Purpose:Sends the actual text data to the client.Whatever you pass to write() will appear in the HTTP response body.
                  */
                response.getWriter().write("{\"error\":\"Invalid input\"}");
                return;
            }

            boolean isSaved = contributionDao.saveContribution(contribution);
            System.out.println(isSaved);

            if(isSaved)
            {
                response.setStatus(HttpServletResponse.SC_OK);
                response.getWriter().write("{\"message\":\"Contribution saved successfully\"}");
            }
            else
            {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("{\"error\":\"Failed to insert contribution\"}");
            }
        }
        catch (Exception e)
        {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("{\"error\":\"Invalid JSON: " + e.getMessage() + "\"}");
        }
    }
}