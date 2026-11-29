
package it.turing.ui.window;

import it.turing.config.WindowConfig;
import it.turing.service.UserService;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import java.awt.*;

public class LoginWindow extends JFrame {

    private final UserService userService;
    private final Runnable onLoginSuccess;

    private final JTextField usernameField = new JTextField(18);
    private final JPasswordField passwordField = new JPasswordField(18);

    public LoginWindow(UserService userService, Runnable onLoginSuccess) {
        super("Login");

        this.userService = userService;
        this.onLoginSuccess = onLoginSuccess;

        initializeWindow();
        initializeLayout();

        WindowConfig.applyIcon(this);
    }

    private void initializeWindow() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void initializeLayout() {
        JPanel mainPanel = new JPanel(new BorderLayout(0, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        mainPanel.add(createForm(), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 5));
        buttonPanel.add(createLoginButton(), BorderLayout.SOUTH);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        pack();
        setLocationRelativeTo(null);
    }

    private JPanel createForm() {
        JPanel form = new JPanel(new GridBagLayout());

        form.setBorder(
                BorderFactory.createEmptyBorder(10, 0, 10, 0)
        );

        addFormRow(
                form,
                createIconLabel("Username", FontAwesomeSolid.USER),
                usernameField,
                0
        );

        addFormRow(
                form,
                createIconLabel("Password", FontAwesomeSolid.LOCK),
                passwordField,
                1
        );

        return form;
    }

    private void addFormRow(
            JPanel form,
            JLabel label,
            JTextField field,
            int row
    ) {
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = row;
        gbc.insets = new Insets(8, 5, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;

        form.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        form.add(field, gbc);
    }

    private JLabel createIconLabel(
            String text,
            FontAwesomeSolid icon
    ) {
        JLabel label = new JLabel(text);
        label.setIcon(FontIcon.of(icon, 12));

        return label;
    }

    private JButton createLoginButton() {
        JButton loginButton = new JButton("Login");

        loginButton.setIcon(
                FontIcon.of(FontAwesomeSolid.SIGN_IN_ALT, 16)
        );

        loginButton.setPreferredSize(new Dimension(120, 36));

        loginButton.setHorizontalTextPosition(SwingConstants.LEFT);
        loginButton.setHorizontalAlignment(SwingConstants.CENTER);
        loginButton.setVerticalAlignment(SwingConstants.CENTER);
        loginButton.setVerticalTextPosition(SwingConstants.CENTER);
        loginButton.setIconTextGap(8);

        loginButton.setFocusPainted(false);
        loginButton.addActionListener(e -> login());

        return loginButton;
    }

    private void login() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (userService.authenticate(username, password)) {
            dispose();
            onLoginSuccess.run();
        } else {
            showAuthenticationError();
        }
    }

    private void showAuthenticationError() {
        JOptionPane.showMessageDialog(
                this,
                "Login Failed!",
                "Authentication Error",
                JOptionPane.ERROR_MESSAGE
        );

        passwordField.setText("");
    }
}
