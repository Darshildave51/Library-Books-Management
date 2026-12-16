import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.time.*;
import java.time.temporal.ChronoUnit;

class InvalidDateException extends Exception {}
class RecordNotFoundException extends Exception {}

public class libraryFineManagement {
    
    public static void main(String args[]) {
        JFrame f = new JFrame("Library Fine Management");

        JLabel BookId = new JLabel("Book ID :");
        BookId.setBounds(50, 50, 100, 30);
        f.add(BookId);

        JTextField BookIdField = new JTextField();
        BookIdField.setBounds(220, 50, 200, 30);
        f.add(BookIdField);

        JLabel Member = new JLabel("Member Name :");
        Member.setBounds(50, 90, 100, 30);
        f.add(Member);

        JTextField Name = new JTextField();
        Name.setBounds(220, 90, 200, 30);
        f.add(Name);

        JLabel IssueDate = new JLabel("Issue Date (YYYY-MM-DD):");
        IssueDate.setBounds(50, 130, 170, 30);
        f.add(IssueDate);

        JTextField IssueDateField = new JTextField();
        IssueDateField.setBounds(220, 130, 200, 30);
        f.add(IssueDateField);

        JLabel returnDate = new JLabel("Return Date (YYYY-MM-DD):");
        returnDate.setBounds(50, 170, 180, 30);
        f.add(returnDate);

        JTextField returnDateField = new JTextField();
        returnDateField.setBounds(220, 170, 200, 30);
        f.add(returnDateField);

       JTextArea RecordsArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(RecordsArea);
        scrollPane.setBounds(50, 270, 580, 150);
        f.add(scrollPane);

        JButton b1 = new JButton("Issue");
        b1.setBounds(100, 220, 120, 30);

        b1.addActionListener(e -> save(BookIdField, Name, IssueDateField, returnDateField, "Issue"));
        f.add(b1);

        JButton b2 = new JButton("Return");
        b2.setBounds(250, 220, 120, 30);
        b2.addActionListener(e -> save(BookIdField, Name, IssueDateField, returnDateField, "Return"));
        f.add(b2);

        JButton b3 = new JButton("View Records");
        b3.setBounds(400, 220, 150, 30);
        b3.addActionListener(e -> {
            try (BufferedReader r = new BufferedReader(new FileReader("library.txt"))) {
                RecordsArea.setText("");
                String s;
                while ((s = r.readLine()) != null)
                    RecordsArea.append(s + "\n");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, "No records found");
            }
        });
        f.add(b3);

         f.setSize(700, 500);
        f.setLayout(null); 
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true); 
    }

    public static void save(JTextField id, JTextField n, JTextField i, JTextField r, String type) {
        try {
            LocalDate d1 = LocalDate.parse(i.getText());
            
            LocalDate d2;
            if (type.equals("Return")) {
                d2 = LocalDate.parse(r.getText());
            } else {
                d2 = d1; 
            }

            if (d2.isBefore(d1))
                throw new InvalidDateException();

            if (type.equals("Return") && !new File("library.txt").exists())
                throw new RecordNotFoundException();

            long days = ChronoUnit.DAYS.between(d1.atStartOfDay(), d2.atStartOfDay());
            double fine = type.equals("Return") ? (days > 7 ? (days - 7) * 5 : 0) : 0;

            try (BufferedWriter w = new BufferedWriter(new FileWriter("library.txt", true))) {
                w.write(type + " | ID: " + id.getText() + " | Member: " + n.getText() + " | Issue Date: " + i.getText() + " | Return Date: " + r.getText() + " | Fine: Rs." + fine);
                w.newLine();
            }
            JOptionPane.showMessageDialog(null, type + " recorded successfully! Fine: Rs." + fine);
            
        } catch (InvalidDateException ex) {
            JOptionPane.showMessageDialog(null, "Return date cannot be before issue date.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (RecordNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "No matching issue record found.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Invalid date format. Please use YYYY-MM-DD.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}