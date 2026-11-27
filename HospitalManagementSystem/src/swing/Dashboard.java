package swing;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("Hospital Management System");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 1, 15, 15));

        panel.setBorder(
            BorderFactory.createEmptyBorder(40, 100, 40, 100)
        );

        JLabel title = new JLabel(
            "HOSPITAL MANAGEMENT SYSTEM",
            SwingConstants.CENTER
        );

        JButton doctorButton = new JButton("Doctor Management");
        JButton patientButton = new JButton("Patient Management");
        JButton appointmentButton = new JButton("Appointment Management");

        panel.add(title);
        panel.add(doctorButton);
        panel.add(patientButton);
        panel.add(appointmentButton);

        doctorButton.addActionListener(e -> new DoctorFrame());
        patientButton.addActionListener(e -> new PatientFrame());
        appointmentButton.addActionListener(e -> new AppointmentFrame());

        add(panel);

        setVisible(true);
    }
}