
package it.turing;

import com.formdev.flatlaf.FlatLightLaf;
import it.turing.config.DatabaseConfig;
import it.turing.repository.JdbcPersonRepository;
import it.turing.service.PersonService;
import it.turing.service.UserService;
import it.turing.ui.window.AddressBookWindow;
import it.turing.ui.window.LoginWindow;
import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {
            try {
                DatabaseConfig databaseConfig = new DatabaseConfig();

                // Verify database connection
                try (Connection connection = databaseConfig.getConnection()) {
                    System.out.println("Database connection successful!");
                }

                LoginWindow loginWindow = getLoginWindow(databaseConfig);

                loginWindow.setVisible(true);
            } catch (SQLException | IllegalStateException e) {
                javax.swing.JOptionPane.showMessageDialog(
                        null,
                        "Unable to connect to the database:\n" + e.getMessage(),
                        "Database Error",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }

    private static LoginWindow getLoginWindow(DatabaseConfig databaseConfig) {
        PersonService personService = new PersonService(
                new JdbcPersonRepository(databaseConfig)
        );

        UserService userService = new UserService();

        return new LoginWindow(
                userService,
                () -> {
                    AddressBookWindow addressBook =
                            new AddressBookWindow(personService);

                    addressBook.setVisible(true);
                }
        );
    }
}
