package it.turing.ui.component;

import it.turing.model.Person;
import it.turing.ui.table.PersonTable;
import lombok.Getter;

import javax.swing.*;
import java.awt.*;
import java.util.List;

@Getter
public class PersonTableComponent extends JPanel {

    private final JTable table;
    private final PersonTable tableModel;

    public PersonTableComponent(List<Person> people) {

        setLayout(new BorderLayout());

        tableModel = new PersonTable(people);
        table = new JTable(tableModel);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public Person getSelectedPerson() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            return null;
        }

        int modelRow = table.convertRowIndexToModel(selectedRow);

        return tableModel.getPersonAt(modelRow);
    }

    public void refresh(){
        tableModel.refresh();
    }
}
