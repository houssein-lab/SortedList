import javax.swing.*;
import java.awt.*;

public class SortedListFrame extends JFrame {

    private final SortedList sortedList;
    private final JTextArea displayArea;
    private final JTextField inputField;
    private final JTextField searchField;

    public SortedListFrame() {
        sortedList = new SortedList();

        setTitle("Sorted List with Binary Search");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== INPUT PANEL =====
        JPanel inputPanel = new JPanel();
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add String"));
        inputField = new JTextField(15);
        JButton addButton = new JButton("Add");
        inputPanel.add(inputField);
        inputPanel.add(addButton);

        // ===== SEARCH PANEL =====
        JPanel searchPanel = new JPanel();
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search"));
        searchField = new JTextField(15);
        JButton searchButton = new JButton("Search");
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        // ===== DISPLAY AREA =====
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        // ===== BUTTON ACTIONS =====
        addButton.addActionListener(e -> {
            String text = inputField.getText().trim();
            if (!text.isEmpty()) {
                sortedList.add(text);
                displayArea.setText("LIST CONTENTS:\n" + sortedList);
                inputField.setText("");
            }
        });

        searchButton.addActionListener(e -> {
            String target = searchField.getText().trim();
            if (!target.isEmpty()) {
                int result = sortedList.search(target);
                if (result >= 0)
                    displayArea.append("\nFOUND '" + target + "' at index " + result + "\n");
                else
                    displayArea.append("\nNOT FOUND. Would be inserted at index " + (-result - 1) + "\n");
            }
        });

        // ===== LAYOUT =====
        JPanel topPanel = new JPanel(new GridLayout(1, 2));
        topPanel.add(inputPanel);
        topPanel.add(searchPanel);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // ⭐ THIS LINE IS CRITICAL ⭐
        setVisible(true);
    }
}
