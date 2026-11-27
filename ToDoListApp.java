
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoListApp extends JFrame {

    private JTextField taskField;
    private DefaultListModel<String> listModel;
    private JList<String> taskList;

    public ToDoListApp() {

        // Window settings
        setTitle("To-Do List Application");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );
        mainPanel.setBackground(new Color(240, 248, 255));

        // Heading
        JLabel heading = new JLabel(
            "MY TO-DO LIST", JLabel.CENTER
        );
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(Color.BLUE);

        mainPanel.add(heading, BorderLayout.NORTH);

        // Task input panel
        JPanel inputPanel = new JPanel(
            new BorderLayout(10, 10)
        );

        taskField = new JTextField();
        taskField.setFont(new Font("Arial", Font.PLAIN, 16));

        JButton addButton = new JButton("Add Task");
        addButton.setBackground(new Color(100, 200, 100));

        inputPanel.add(taskField, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);

        // Task list
        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        taskList.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(taskList);

        // Buttons panel
        JPanel buttonPanel = new JPanel();

        JButton deleteButton = new JButton("Delete Task");
        JButton clearButton = new JButton("Clear All");

        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        // Center panel
        JPanel centerPanel = new JPanel(
            new BorderLayout(10, 10)
        );

        centerPanel.add(inputPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Add task action
        addButton.addActionListener(e -> {
            String task = taskField.getText().trim();

            if (!task.isEmpty()) {
                listModel.addElement(task);
                taskField.setText("");
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter a task!"
                );
            }
        });

        // Delete selected task
        deleteButton.addActionListener(e -> {
            int selectedIndex = taskList.getSelectedIndex();

            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Please select a task to delete!"
                );
            }
        });

        // Clear all tasks
        clearButton.addActionListener(e -> {
            if (!listModel.isEmpty()) {
                int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to clear all tasks?",
                    "Confirm",
                    JOptionPane.YES_NO_OPTION
                );

                if (choice == JOptionPane.YES_OPTION) {
                    listModel.clear();
                }
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "The task list is already empty!"
                );
            }
        });

        add(mainPanel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ToDoListApp();
        });
    }
}
