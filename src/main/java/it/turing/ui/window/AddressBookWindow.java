package it.turing.ui.window;

import it.turing.config.WindowConfig;
import it.turing.model.Person;
import it.turing.service.PersonService;
import it.turing.ui.component.AddressBookToolbar;
import it.turing.ui.component.PersonTableComponent;

import javax.swing.*;
import java.awt.*;

public class AddressBookWindow extends JFrame {

    private PersonTableComponent personTable;
    private final PersonService personService;

    public AddressBookWindow(PersonService service) {
        this.personService = service;
        initContext();
    }

    private void initContext() {
        setTitle("Address Book");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        personTable =  new PersonTableComponent(personService.findAll());

        JToolBar toolbar = new AddressBookToolbar(
                this::handleAdd,
                this::handleEdit,
                this::handleDelete
        );

        add(toolbar, BorderLayout.NORTH);
        add(personTable, BorderLayout.CENTER);

        WindowConfig.applyIcon(this);
    }

        private void handleAdd() {

            PersonEditorWindow editor = new PersonEditorWindow(this, null);

            Person person = editor.showEditor();

            if (person != null) {
                personService.add(person);
                personTable.refresh();
            }
        }

    private void handleEdit() {

        Person selectedPerson = personTable.getSelectedPerson();

        if (selectedPerson == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "To make changes, you first need to select a person.",
                    "Edit Person",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        PersonEditorWindow editor = new PersonEditorWindow(this, selectedPerson);
        Person updatePerson = editor.showEditor();

        if (updatePerson != null) {
            personService.update(selectedPerson, updatePerson);
            personTable.refresh();
        }

    }

    private void handleDelete() {
        Person selectedPerson = personTable.getSelectedPerson();
        if (selectedPerson == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "To delete, you need to select a person first.",
                    "Cancel",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "\"Are you sure you want to delete this person?\"",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if(confirmation == JOptionPane.YES_OPTION) {
            personService.delete(selectedPerson);
        }
    }

}
