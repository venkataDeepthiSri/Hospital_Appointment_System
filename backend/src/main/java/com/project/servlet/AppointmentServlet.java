package com.project.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.project.dao.AppointmentDAO;
import com.project.model.Appointment;

public class AppointmentServlet extends HttpServlet {

    private final AppointmentDAO dao = new AppointmentDAO();
    private final Gson gson = new Gson();

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("application/json");
        res.setHeader("Access-Control-Allow-Origin", "*");  // allow React
        try {
            List<Appointment> list = dao.getAll();
            res.getWriter().print(gson.toJson(list));
        } catch (Exception e) { e.printStackTrace(); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setHeader("Access-Control-Allow-Origin", "*");
        res.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
        try {
            Appointment a = gson.fromJson(req.getReader(), Appointment.class);
            dao.save(a);
            res.setStatus(HttpServletResponse.SC_OK);
        } catch (Exception e) {
            e.printStackTrace();
            res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error booking appointment");
        }
    }
}
