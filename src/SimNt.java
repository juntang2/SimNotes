import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;
import javax.swing.event.*;

class SimNt extends JFrame implements  ActionListener {

    static JFrame f;
    static JTextArea ta;
    static JPanel p;
    static JScrollPane scroll;

    static boolean isDarkMode = true;

    static boolean isTextChanged = false;

    static void main (String[] args) {

        f = new JFrame("SimNotes");

        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        JMenuBar myMenu = NotesMenuBar.createMenuBar();
        f.setJMenuBar(myMenu);


        ta = new JTextArea();
        ta.setEditable(true);
        ta.setFont(new Font("Constantia", Font.PLAIN, 30));
        ta.setLineWrap(true);
        ta.setWrapStyleWord(true);

        ta.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                isTextChanged = true;
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                isTextChanged = true;
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                isTextChanged = true;
            }
        });

        scroll = new JScrollPane(ta);
        scroll.setBorder(BorderFactory.createEmptyBorder());


        p = new JPanel(new BorderLayout());
        p.add(scroll, BorderLayout.CENTER);

        f.add(p);
        f.setSize(500,600);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        f.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                exitApp();
            }
        });

        f.setVisible(true);

        applyTheme();
    }

    public static void exitApp() {
        if (isTextChanged) {
            int result = JOptionPane.showConfirmDialog(f, "Do you want to save your changes?", "Unsaved Changes", JOptionPane.YES_NO_CANCEL_OPTION);

            if (result == JOptionPane.YES_OPTION) {
                saveFile();
                System.exit(0);
            } else if (result == JOptionPane.NO_OPTION) {
                System.exit(0);
            }
        } else {
            System.exit(0);
        }
    }

    public static void saveFile() {

        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showSaveDialog(f);

        if (option == JFileChooser.APPROVE_OPTION) {
            try {
                File file = fileChooser.getSelectedFile();
                BufferedWriter out = new BufferedWriter(new FileWriter(file));
                ta.write(out);
                out.close();

                isTextChanged = false;

                JOptionPane.showMessageDialog(f, "File Saved Successfully");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f,"Error Saving File: " + ex.getMessage());
            }

        }

    }

    public static void openFile() {

        if (isTextChanged) {
            int result = JOptionPane.showConfirmDialog(f, "Save changes before opening?", "Unsaved Changes", JOptionPane.YES_NO_CANCEL_OPTION);
            if (result == JOptionPane.YES_OPTION) {
                saveFile();
            }
            else if (result == JOptionPane.CANCEL_OPTION) return;
        }

        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showOpenDialog(f);

        if (option == JFileChooser.APPROVE_OPTION) {
            try {
                File file = fileChooser.getSelectedFile();
                BufferedReader in = new BufferedReader(new FileReader(file));

                ta.read(in,null);
                in.close();

                isTextChanged = false;

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, "Error Opening File: " + ex.getMessage());
            }
        }
    }

    public static void toggleTheme() {
        isDarkMode = !isDarkMode;
        applyTheme();
    }

    public static void applyTheme() {

        if (isDarkMode) {
            Color darkbg = Color.DARK_GRAY;
            Color darkerbg = new Color(50,50,50);
            Color textWhite = Color.WHITE;

            p.setBackground(darkbg);
            ta.setBackground(darkerbg);
            ta.setForeground(textWhite);
            ta.setCaretColor(Color.WHITE);
        }else {
            p.setBackground(Color.LIGHT_GRAY);
            ta.setBackground(Color.WHITE);
            ta.setForeground(Color.BLACK);
            ta.setCaretColor(Color.BLACK);
        }

    }

    @Override
    public void actionPerformed(ActionEvent e) {
    }
}