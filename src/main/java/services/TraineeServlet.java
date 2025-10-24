package services;


import com.google.gson.Gson;
import com.google.gson.JsonObject;
import dao.TraineeDao;
import model.Trainee;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

import static dao.TraineeDao.*;

@WebServlet("/Trainee")
public class TraineeServlet extends HttpServlet
{
    private final Gson gson= new Gson();
    private final TraineeDao traineeDao=new TraineeDao();


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {

        //“The data I am sending back is in JSON format.”
        resp.setContentType("application/json");

        //req is an object of HttpServletRequest.
        //The method getReader() gives you a BufferedReader object.This reader allows you to read the raw body content (the actual text data) that the client sent in the request.
        try(BufferedReader reader=req.getReader())
        {
            Trainee trainee=gson.fromJson(reader, Trainee.class);

            if(trainee == null)
            {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST); //400

                resp.getWriter().write("{\"error\":\" Invalid Input \"}");
                return;
            }

            boolean isSaved = traineeDao.saveTrainee(trainee);
            System.out.println(isSaved);

            if(isSaved)
            {
               resp.setStatus(HttpServletResponse.SC_OK);
                resp.getWriter().write("{\"message\":\"Trainee saved successfully\"}");
            }

            else
            {
                resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                resp.getWriter().write("{\"error\":\"Failed to insert Trainee\"}");
            }


        }
        catch (Exception e)
        {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().write("{\"error\":\"Invalid JSON: " + e.getMessage() + "\"}");
        }

    }


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("application/json");

        String idParam = req.getParameter("id");

        if (idParam == null)
        {
            getAllTrainees(req, resp);

        }
        else
        {
           /* if (idParam == null)
            {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().write("{\"error\": \"Trainee ID is required\"}");
                return;
            }*/

            try {
                int id = Integer.parseInt(idParam);
                Trainee trainee = traineeDao.getTraineeById(id);

                if (trainee != null) {
                    String json = gson.toJson(trainee);
                    resp.setStatus(HttpServletResponse.SC_OK);
                    resp.getWriter().write(json);
                } else {
                    resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    resp.getWriter().write("{\"error\": \"Trainee not found\"}");
                }
            } catch (NumberFormatException e) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().write("{\"error\": \"Invalid trainee ID\"}");
            }
        }

    }


    // This method is written to getAll trainees
    private void getAllTrainees(HttpServletRequest req, HttpServletResponse resp) throws IOException
    {
        try
        {
            List<Trainee> trainees = traineeDao.getAllTrainees();

            if (trainees != null && !trainees.isEmpty())
            {
                // gson.toJson(...) is like a magic translator that turns Java toys into a string that computers and other programs can understand.
                String json = gson.toJson(trainees);
                resp.setStatus(HttpServletResponse.SC_OK);
                resp.getWriter().write(json);
            }
            else
            {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                resp.getWriter().write("{\"error\": \"No trainees found\"}");
            }
        }
        catch (Exception e)
        {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write("{\"error\": \"Error fetching trainees: " + e.getMessage() + "\"}");
        }
    }


    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("application/json");

        String idParam = req.getParameter("id");

        if(idParam ==null)
        {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\" error \": \" Trainee ID is required \"}");
            return;
        }



        try
        {
            int id = Integer.parseInt(idParam);

            boolean isSaved = traineeDao.deleteTraineeById(id);

            System.out.println(isSaved);

            if(isSaved)
            {
                resp.setStatus(HttpServletResponse.SC_OK);
                resp.getWriter().write("{\" message: \":\" Trainee Record Deleted Successfully \"}");
            }
            else
            {
                resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                resp.getWriter().write("{'\" error: \":\" Failed to Delete this trainee \"}");
            }

        }
        catch(Exception e)
        {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"Invalid JSON: " + e.getMessage() + "\"}");
        }


    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        resp.setContentType("application/json");

        String idParam = req.getParameter("id");

        if(idParam==null)
        {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("\"error\" : \" Trainee ID is required \" ");
            return;

        }

        try(BufferedReader reader=req.getReader()) {
            int id = Integer.parseInt(idParam);

            Trainee trainee= gson.fromJson(reader, Trainee.class);

            boolean isUpdated = traineeDao.updateTraineeById(id,trainee);

            System.out.println("isUpdated"+isUpdated);

            if(isUpdated)
            {
                resp.setStatus(HttpServletResponse.SC_OK);
                resp.getWriter().write("{\"messsage\":\"Trainee Record Updated Successfully\"}");
            }

            else
            {
                resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                resp.getWriter().write("{\" error \":\" Failed to Update the Trainee Record \"}");
            }

        }

        catch (Exception e)
        {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            resp.getWriter().write("{\"error\":\"Invalid JSON: " + e.getMessage() + "\"}");
        }
    }
}
