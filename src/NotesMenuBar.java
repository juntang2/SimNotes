import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NotesMenuBar {

    public static JMenuBar createMenuBar() {

        JMenuBar mb = new JMenuBar();

        JMenu mFile = new JMenu("File");
        JMenu mEdit = new JMenu("Edit");
        JMenu mOptions = new JMenu("Options");

        JMenuItem mOpen = new JMenuItem("Open");
        JMenuItem mSave = new JMenuItem("Save");
        JMenuItem mExit = new JMenuItem("Exit");

        JMenuItem mSelectAll = new JMenuItem("Select All");

        JCheckBoxMenuItem mDark = new JCheckBoxMenuItem("Dark Mode");
        mDark.setState(true);
        JMenuItem mAbout = new JMenuItem("About");
        JMenuItem mHelp = new JMenuItem("Help");

        int shortcutKey = Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx();

        mOpen.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, shortcutKey));
        mSave.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, shortcutKey));
        mExit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, shortcutKey));

        mSelectAll.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, shortcutKey));

        mOpen.addActionListener(e -> SimNt.openFile());
        mSave.addActionListener(e -> SimNt.saveFile());

        mExit.addActionListener(e -> SimNt.exitApp());

        mSelectAll.addActionListener(e -> SimNt.ta.selectAll());

        mDark.addActionListener(e -> SimNt.toggleTheme());

        mAbout.addActionListener(e -> showAboutDialog());

        mFile.add(mOpen);
        mFile.add(mSave);
        mFile.addSeparator();
        mFile.add(mExit);

        mEdit.add(mSelectAll);

        mOptions.add(mDark);
        mOptions.addSeparator();
        mOptions.add(mHelp);
        mOptions.add(mAbout);

        mb.add(mFile);
        mb.add(mEdit);
        mb.add(mOptions);

        return mb;
    } // <--- End of createMenuBar method

    private static void showAboutDialog() {
        ImageIcon icon = new ImageIcon("notes.jpg");

        if (icon.getIconWidth() > 0) {
            Image img = icon.getImage();
            Image newImg = img.getScaledInstance(120, 100, Image.SCALE_SMOOTH);
            icon = new ImageIcon(newImg);
        }

        JLabel imageLabel = new JLabel(icon);
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel textLabel = new JLabel("<html><center>"
                + "<h2>cubo tra test</h2>"
                + "<br>"
                + "<h2>bahaso programming klate tak dok ko <span style = 'font-size : 24px;'>\uD83D\uDDFF</span></h2>"
                + "</center></html>");

        textLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        textLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(imageLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(textLabel);

        JOptionPane.showMessageDialog(null, panel, "About", JOptionPane.PLAIN_MESSAGE);
    }

}