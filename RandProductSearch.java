import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class RandProductSearch extends JFrame {

    private JTextField searchField;
    private JTextArea results;
    private RandomAccessFile raf;

    public RandProductSearch() {

        try {
            raf = new RandomAccessFile("products.dat", "r");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Cannot open file.");
        }

        setTitle("Random Access Product Search");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.add(new JLabel("Search name:"));
        searchField = new JTextField(20);
        top.add(searchField);

        JButton searchBtn = new JButton("Search");
        top.add(searchBtn);

        add(top, BorderLayout.NORTH);

        results = new JTextArea();
        add(new JScrollPane(results), BorderLayout.CENTER);

        searchBtn.addActionListener(e -> search());
    }

    private void search() {
        try {
            results.setText("");
            raf.seek(0);

            String query = searchField.getText().toLowerCase();

            while (raf.getFilePointer() < raf.length()) {
                Product p = new Product();
                p.read(raf);

                if (p.getName().toLowerCase().contains(query)) {
                    results.append(p.toString() + "\n");
                }
            }

        } catch (IOException e) {
            results.setText("Error reading file.");
        }
    }

    public static void main(String[] args) {
        new RandProductSearch().setVisible(true);
    }
}
