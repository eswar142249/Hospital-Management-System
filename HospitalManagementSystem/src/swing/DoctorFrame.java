package swing;

import dao.DoctorDAO;
import model.Doctor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DoctorFrame extends JFrame {

    JTextField nameField;
    JTextField specializationField;
    JTextField contactField;

    DefaultTableModel model;
    JTable table;

    DoctorDAO dao = new DoctorDAO();

    public DoctorFrame() {

        setTitle("Doctor Management");
        setSize(700, 500);
        setLocationRelativeTo(null);

        JPanel top = new JPanel(new GridLayout(4, 2, 5, 5));

        nameField = new JTextField();
        specializationField = new JTextField();
        contactField = new JTextField();

        JButton addButton = new JButton("Add Doctor");

        top.add(new JLabel("Doctor Name:"));
        top.add(nameField);

        top.add(new JLabel("Specialization:"));
        top.add(specializationField);

        top.add(new JLabel("Contact:"));
        top.add(contactField);

        top.add(addButton);

        model = new DefaultTableModel(
            new String[]{"ID", "Name", "Specialization", "Contact"}, 0
        );

        table = new JTable(model);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        addButton.addActionListener(e -> addDoctor());

        loadDoctors();

        setVisible(true);
    }

    private void addDoctor() {

        Doctor doctor = new Doctor(
            nameField.getText(),
            specializationField.getText(),
            contactField.getText()
        );

        if (dao.addDoctor(doctor)) {

            JOptionPane.showMessageDialog(this, "Doctor Added!");

            nameField.setText("");
            specializationField.setText("");
            contactField.setText("");

            loadDoctors();

        } else {

            JOptionPane.showMessageDialog(this, "Error adding doctor");
        }
    }

    private void loadDoctors() {

        model.setRowCount(0);

        for (Doctor d : dao.getAllDoctors()) {

            model.addRow(new Object[]{
                d.getDoctorId(),
                d.getName(),
                d.getSpecialization(),
                d.getContact()
            });
        }
    }
}