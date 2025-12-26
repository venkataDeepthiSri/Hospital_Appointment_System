package com.project.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.project.model.Appointment;

public class AppointmentDAO {
    private final String url = "jdbc:mysql://localhost:3306/healthcare_db";
    private final String user = "root";
    private final String password = "Deepu@2006";

    public void save(Appointment a) throws Exception {
        Connection con = DriverManager.getConnection(url, user, password);
        String sql = "INSERT INTO appointments VALUES (NULL,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, a.patientName);
        ps.setString(2, a.doctorName);
        ps.setString(3, a.specialization);
        ps.setString(4, a.date);
        ps.setString(5, a.time);
        ps.executeUpdate();
        con.close();
    }

    public List<Appointment> getAll() throws Exception {
        List<Appointment> list = new ArrayList<>();
        Connection con = DriverManager.getConnection(url, user, password);
        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM appointments");
        while (rs.next()) {
            Appointment a = new Appointment();
            a.id = rs.getInt("id");
            a.patientName = rs.getString("patient_name");
            a.doctorName = rs.getString("doctor_name");
            a.specialization = rs.getString("specialization");
            a.date = rs.getString("date");
            a.time = rs.getString("time");
            list.add(a);
        }
        con.close();
        return list;
    }
}
