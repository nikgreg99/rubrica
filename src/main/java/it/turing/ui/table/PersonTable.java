package it.turing.ui.table;

import it.turing.model.Person;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class PersonTable extends AbstractTableModel {

    private final List<Person> people;

    private static final String[] HEADERS = {"First Name", "Last Name", "Telephone"};

    public PersonTable(List<Person> people) {
        this.people = people;
    }

    @Override
    public int getRowCount() {
        return people.size();
    }

    @Override
    public int getColumnCount() {
        return HEADERS.length;
    }

    @Override
    public String getColumnName(int column) {
        return HEADERS[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Person person = people.get(rowIndex);

        return switch(columnIndex){
            case 0 -> person.getFirstName();
            case 1 -> person.getLastName();
            case 2 -> person.getTelephone();
            default -> null;
        };
    }

    public Person getPersonAt(int row) {
        return people.get(row);
    }


    public void refresh(){
        fireTableDataChanged();
    }
}
