package swing;

import dao.PatientDAO;
import model.Patient;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PatientFrame extends JFrame {

    JTextField nameField;
    JTextField ageField;
    JTextField contactField;
    JTextField diseaseField;

    JComboBox<String> genderBox;

    DefaultTableModel model;
    JTable table;

    PatientDAO dao = new PatientDAO();

    public PatientFrame() {

        setTitle("Patient Management");
        setSize(800, 550);
        setLocationRelativeTo(null);

        JPanel top = new JPanel(new GridLayout(6, 2, 5, 5));

        nameField = new JTextField();
        ageField = new JTextField();
        contactField = new JTextField();
        diseaseField = new JTextField();

        genderBox = new JComboBox<>(
            new String[]{"Male", "Female", "Other"}
        );

        JButton addButton = new JButton("Add Patient");

        top.add(new JLabel("Patient Name:"));
        top.add(nameField);

        top.add(new JLabel("Age:"));
        top.add(ageField);

        top.add(new JLabel("Gender:"));
        top.add(genderBox);

        top.add(new JLabel("Contact:"));
        top.add(contactField);

        top.add(new JLabel("Disease:"));
        top.add(diseaseField);

        top.add(addButton);

        model = new DefaultTableModel(
            new String[]{
                "ID", "Name", "Age", "Gender", "Contact", "Disease"
            }, 0
        );

        table = new JTable(model);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        addButton.addActionListener(e -> addPatient());

        loadPatients();

        setVisible(true);
    }

    private void addPatient() {

        try {

            Patient patient = new Patient(
                nameField.getText(),
                Integer.parseInt(ageField.getText()),
                genderBox.getSelectedItem().toString(),
                contactField.getText(),
                diseaseField.getText()
            );

            if (dao.addPatient(patient)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Patient Added Successfully!"
                );

                nameField.setText("");
                ageField.setText("");
                contactField.setText("");
                diseaseField.setText("");

                loadPatients();

            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Age must be a number"
            );
        }
    }

    private void loadPatients() {

        model.setRowCount(0);

        for (Patient p : dao.getAllPatients()) {

            model.addRow(new Object[]{
                p.getPatientId(),
                p.getName(),
                p.getAge(),
                p.getGender(),
                p.getContact(),
                p.getDisease()
            });
        }
    }
}