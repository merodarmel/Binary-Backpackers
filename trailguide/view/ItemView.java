package trailguide.view;

import trailguide.model.Item;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

/**
 * Shows the trail list and form, and reports user actions to the controller.
 * @author Matthew Rodarmel and Paul Sheridan
 */
public class ItemView extends JFrame {

    private final JTextField nameField = new JTextField(20);
    private final JTextField regionField = new JTextField(20);
    private final JTextField lengthField = new JTextField(8);
    private final JCheckBox dogFriendlyBox = new JCheckBox("Dogs are allowed");

    private final JButton createButton = new JButton("Create");
    private final JButton updateButton = new JButton("Update");
    private final JButton deleteButton = new JButton("Delete");
    private final JButton clearButton = new JButton("Clear");

    private final ItemTableModel tableModel = new ItemTableModel();
    private final JTable table = new JTable(tableModel);
    private final JLabel statusLabel = new JLabel(" ");

    public ItemView() {
        super("Trail Guide");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getColumnModel().getColumn(0).setMaxWidth(55);
        table.getColumnModel().getColumn(3).setMaxWidth(110);
        table.getColumnModel().getColumn(4).setMaxWidth(100);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(0, 1, 4, 4));
        form.setBorder(BorderFactory.createTitledBorder("Trail details"));
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Region:"));
        form.add(regionField);
        form.add(new JLabel("Length in miles:"));
        form.add(lengthField);
        form.add(dogFriendlyBox);

        JPanel buttons = new JPanel(new GridLayout(2, 2, 4, 4));
        buttons.add(createButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        JPanel details = new JPanel(new BorderLayout(4, 4));
        details.add(form, BorderLayout.NORTH);
        details.add(buttons, BorderLayout.SOUTH);
        add(details, BorderLayout.EAST);

        JPanel status = new JPanel(new FlowLayout(FlowLayout.LEFT));
        status.add(statusLabel);
        add(status, BorderLayout.SOUTH);

        getRootPane().setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        setSize(900, 450);
        setLocationRelativeTo(null);
    }

    public void addCreateListener(ActionListener listener) {
        createButton.addActionListener(listener);
    }

    public void addUpdateListener(ActionListener listener) {
        updateButton.addActionListener(listener);
    }

    public void addDeleteListener(ActionListener listener) {
        deleteButton.addActionListener(listener);
    }

    public void addClearListener(ActionListener listener) {
        clearButton.addActionListener(listener);
    }

    public void addSelectionListener(Runnable listener) {
        table.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                listener.run();
            }
        });
    }

    public String getNameInput() {
        return nameField.getText();
    }

    public String getRegionInput() {
        return regionField.getText();
    }

    public String getLengthMilesInput() {
        return lengthField.getText();
    }

    public boolean isDogFriendlyInput() {
        return dogFriendlyBox.isSelected();
    }

    public void showItems(List<Item> items) {
        tableModel.setTrails(items);
    }

    public Item getSelectedTrail() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            return null;
        }
        return tableModel.getTrailAt(selectedRow);
    }

    public void fillForm(Item trail) {
        nameField.setText(trail.getName());
        regionField.setText(trail.getRegion());
        lengthField.setText(String.valueOf(trail.getLengthMiles()));
        dogFriendlyBox.setSelected(trail.isDogFriendly());
    }

    public void clearForm() {
        table.clearSelection();
        nameField.setText("");
        regionField.setText("");
        lengthField.setText("");
        dogFriendlyBox.setSelected(false);
        nameField.requestFocusInWindow();
    }

    public void showMessage(String message) {
        statusLabel.setForeground(new Color(0, 110, 0));
        statusLabel.setText(message);
    }

    public void showError(String message) {
        statusLabel.setForeground(Color.RED.darker());
        statusLabel.setText(message);
    }

    public void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Trail Guide", JOptionPane.ERROR_MESSAGE);
    }
    
    public boolean confirm(String question) {
        int answer = JOptionPane.showConfirmDialog(
                this, question, "Please confirm", JOptionPane.YES_NO_OPTION);
        return answer == JOptionPane.YES_OPTION;
    }
}
