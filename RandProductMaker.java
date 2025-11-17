import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class RandProductMaker extends JFrame {

    private JTextField nameField;
    private JTextField descField;
    private JTextField idField;
    private JTextField costField;
    private JTextField countField;

    private RandomAccessFile raf;

    public RandProductMaker() {

        try {
            raf = new RandomAccessFile("products.dat", "rw");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Cannot open file.");
        }

        setTitle("Random Access Product Maker");
        setSize(450, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new GridLayout(6, 2));

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Description:"));
        descField = new JTextField();
        add(descField);

        add(new JLabel("ID:"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("Cost:"));
        costField = new JTextField();
        add(costField);

        add(new JLabel("Record Count:"));
        countField = new JTextField("0");
        countField.setEditable(false);
        add(countField);

        JButton addBtn = new JButton("Add Record");
        JButton quitBtn = new JButton("Quit");

        add(addBtn);
        add(quitBtn);

        addBtn.addActionListener(e -> addRecord());
        quitBtn.addActionListener(e -> System.exit(0));
    }

    private void addRecord() {
        try {
            String name = nameField.getText();
            String desc = descField.getText();
            String id = idField.getText();
            double cost = Double.parseDouble(costField.getText());

            Product p = new Product(name, desc, id, cost);

            raf.seek(raf.length());
            p.write(raf);

            long count = raf.length() / Product.RECORD_SIZE;
            countField.setText(Long.toString(count));

            nameField.setText("");
            descField.setText("");
            idField.setText("");
            costField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input.");
        }
    }

    public static void main(String[] args) {
        new RandProductMaker().setVisible(true);
    }
}
