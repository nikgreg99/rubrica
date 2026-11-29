package it.turing.ui.window;

import it.turing.config.WindowConfig;
import it.turing.model.Person;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import java.awt.*;

public class PersonEditorWindow extends JDialog {

    private static final int NUM_COLUMN = 15;

    private final JTextField firstNameField = new JTextField(NUM_COLUMN);
    private final JTextField lastNameField = new JTextField(NUM_COLUMN);
    private final JTextField addressField = new JTextField(NUM_COLUMN);
    private final JTextField phoneField = new JTextField(NUM_COLUMN);
    private final JTextField ageField = new JTextField(NUM_COLUMN);

    private final Person selectedPerson;
    private Person result = null;

    public PersonEditorWindow(JFrame owner, Person person) {
        super(owner, "Person Editor", true);

        this.selectedPerson = person;

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initializeFields();
        initializeLayout();

        pack();
        setResizable(false);
        setLocationRelativeTo(owner);

        WindowConfig.applyIcon(this);
    }

    private void initializeFields() {
        if (selectedPerson != null) {
            firstNameField.setText(selectedPerson.getFirstName());
            lastNameField.setText(selectedPerson.getLastName());
            addressField.setText(selectedPerson.getAddress());
            phoneField.setText(selectedPerson.getTelephone());
            ageField.setText(String.valueOf(selectedPerson.getAge()));
        }
    }

    private void initializeLayout() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        addRow(form, 0, "First Name:", firstNameField);
        addRow(form, 1, "Last Name:", lastNameField);
        addRow(form, 2, "Address:", addressField);
        addRow(form, 3, "Phone Number:", phoneField);
        addRow(form, 4, "Age:", ageField);

        JButton saveButton = new JButton("Save");
        saveButton.setIcon(FontIcon.of(FontAwesomeSolid.SAVE, 16));

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setIcon(FontIcon.of(FontAwesomeSolid.TIMES, 16));

        saveButton.addActionListener(e -> save());
        cancelButton.addActionListener(e -> dispose());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        setLayout(new BorderLayout());
        add(form, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        getRootPane().setDefaultButton(saveButton);
    }

    private void addRow(JPanel panel, int row, String labelText, JTextField field) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = row;
        gbc.insets = new Insets(4, 4, 4, 4);

        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(new JLabel(labelText), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panel.add(field, gbc);
    }

    private void save() {
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String address = addressField.getText().trim();
        String phone = phoneField.getText().trim();
        String age = ageField.getText().trim();

        if (firstName.isEmpty() || lastName.isEmpty()
                || address.isEmpty() || phone.isEmpty() || age.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "All fields are required.",
                    "Validation error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try {
            result = new Person(firstName, lastName, address, phone, Integer.parseInt(age));
            dispose();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Age must be a valid number.",
                    "Validation error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public Person showEditor() {
        setVisible(true);
        return result;
    }
}