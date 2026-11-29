package it.turing.ui.component;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;
import java.awt.*;

public class AddressBookToolbar extends JToolBar {

    public AddressBookToolbar(
            Runnable onAdd,
            Runnable onEdit,
            Runnable onDelete
    ) {
        setFloatable(false);
        setRollover(true);
        setOrientation(SwingConstants.HORIZONTAL);

        setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JButton addButton = createButton(
                "Add",
                FontAwesomeSolid.PLUS,
                onAdd
        );

        JButton editButton = createButton(
                "Edit",
                FontAwesomeSolid.PENCIL_ALT,
                onEdit
        );

        JButton deleteButton = createButton(
                "Delete",
                FontAwesomeSolid.TRASH_ALT,
                onDelete
        );

        add(addButton);
        add(editButton);
        add(deleteButton);
    }

    private JButton createButton(
            String text,
            FontAwesomeSolid icon,
            Runnable action
    ) {
        JButton button = new JButton(text);
        button.setIcon(FontIcon.of(icon, 10));
        button.setFocusable(false);
        button.setToolTipText(text);
        button.addActionListener(e -> action.run());

        return button;
    }
}