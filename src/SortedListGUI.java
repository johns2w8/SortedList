import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SortedListGUI extends JFrame
{
    private SortedList sortedList;

    private JTextField inputField;
    private JButton addButton, searchButton;
    private JPanel titlePanel, controlPanel;
    private JLabel titleLabel;
    private JTextArea displayArea;

    public SortedListGUI()
    {
        sortedList = new SortedList();

        setTitle("Sorted List");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        inputField = new JTextField(15);
        addButton = new JButton("Add");
        searchButton = new JButton("Search");
        displayArea = new JTextArea(15, 30);

        titlePanel = new JPanel();
        titleLabel = new JLabel("Sorted List:");
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setFont(new Font("Time New Romans", Font.ITALIC, 24));
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);


        controlPanel = new JPanel();
        controlPanel.add(inputField);
        controlPanel.add(addButton);
        controlPanel.add(searchButton);

        add(controlPanel, BorderLayout.CENTER);
        add(new JScrollPane(displayArea), BorderLayout.SOUTH);

        // Button actions
        addButton.addActionListener(e -> addItem());
        searchButton.addActionListener(e -> searchItem());
    }

    private void addItem()
    {
        String text = inputField.getText();

        // call sortedList.add(text)
        // update displayArea

        sortedList.add(text);
        displayArea.setText(sortedList.toString());
    }

    private void searchItem()
    {
        String text = inputField.getText();

        // call sortedList.search(text)
        // show result in displayArea
        String results = sortedList.search(text);
        displayArea.setText(results + "\n " + sortedList.toString());
    }

    public static void main(String[] args)
    {
        new SortedListGUI().setVisible(true);
    }
}
