package swing;

import dao.AppointmentDAO;
import model.Appointment;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;

public class AppointmentFrame extends JFrame {

    JTextField patientIdField;
    JTextField doctorIdField;
    JTextField dateField;

    AppointmentDAO dao = new AppointmentDAO();

    public AppointmentFrame() {

        setTitle("Appointment Management");
        setSize(500, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        panel.setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        patientIdField = new JTextField();
        doctorIdField = new JTextField();
        dateField = new JTextField();

        JButton bookButton = new JButton("Book Appointment");

        panel.add(new JLabel("Patient ID:"));
        panel.add(patientIdField);

        panel.add(new JLabel("Doctor ID:"));
        panel.add(doctorIdField);

        panel.add(new JLabel("Date (YYYY-MM-DD):"));
        panel.add(dateField);

        panel.add(new JLabel("Status:"));
        panel.add(new JLabel("Scheduled"));

        panel.add(bookButton);

        bookButton.addActionListener(e -> bookAppointment());

        add(panel);

        setVisible(true);
    }

    private void bookAppointment() {

        try {

            int patientId =
                Integer.parseInt(patientIdField.getText());

            int doctorId =
                Integer.parseInt(doctorIdField.getText());

            Date date =
                Date.valueOf(dateField.getText());

            Appointment appointment =
                new Appointment(
                    patientId,
                    doctorId,
                    date,
                    "Scheduled"
                );

            if (dao.addAppointment(appointment)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Appointment Booked Successfully!"
                );

                patientIdField.setText("");
                doctorIdField.setText("");
                dateField.setText("");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Enter valid Patient ID, Doctor ID and Date"
            );
        }
    }
}