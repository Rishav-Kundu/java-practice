package mini_projects;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class SimpleNotepad extends JFrame implements ActionListener {

    JTextArea ta;
    JMenuBar mb;
    JMenu fileMenu;
    JMenuItem newFile, openFile, saveFile, saveAsFile, exit;

    File currentFile = null;

    public SimpleNotepad() {

        // TEXT AREA
        ta = new JTextArea();
        JScrollPane sp = new JScrollPane(ta);

        // MENU BAR
        mb = new JMenuBar();
        fileMenu = new JMenu("File");

        newFile = new JMenuItem("New");
        openFile = new JMenuItem("Open");
        saveFile = new JMenuItem("Save");
        saveAsFile = new JMenuItem("Save As");
        exit = new JMenuItem("Exit");

        // ADD ACTION LISTENER
        newFile.addActionListener(this);
        openFile.addActionListener(this);
        saveFile.addActionListener(this);
        saveAsFile.addActionListener(this);
        exit.addActionListener(this);

        // ADD ITEMS TO MENU
        fileMenu.add(newFile);
        fileMenu.add(openFile);
        fileMenu.add(saveFile);
        fileMenu.add(saveAsFile);
        fileMenu.addSeparator();
        fileMenu.add(exit);

        mb.add(fileMenu);
        this.setJMenuBar(mb);

        // FRAME SETTINGS
        this.setLayout(new BorderLayout());
        this.add(sp, BorderLayout.CENTER);
        this.setTitle("Simple Notepad");
    }

    public void actionPerformed(ActionEvent e) {

        // NEW FILE
        if (e.getSource() == newFile) {
            ta.setText("");
            currentFile = null;
        }

        // OPEN FILE
        else if (e.getSource() == openFile) {
            JFileChooser fc = new JFileChooser();
            int result = fc.showOpenDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {
                currentFile = fc.getSelectedFile();
                try {
                    BufferedReader br = new BufferedReader(new FileReader(currentFile));
                    ta.setText("");
                    String line;
                    while ((line = br.readLine()) != null) {
                        ta.append(line + "\n");
                    }
                    br.close();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error opening file");
                }
            }
        }

        // SAVE FILE
        else if (e.getSource() == saveFile) {
            if (currentFile == null) {
                saveAs(); // if no file, go to Save As
            } else {
                saveToFile(currentFile);
            }
        }

        // SAVE AS
        else if (e.getSource() == saveAsFile) {
            saveAs();
        }

        // EXIT
        else if (e.getSource() == exit) {
            System.exit(0);
        }
    }

    // SAVE AS METHOD
    private void saveAs() {
        JFileChooser fc = new JFileChooser();
        int result = fc.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            currentFile = fc.getSelectedFile();
            saveToFile(currentFile);
        }
    }

    // COMMON SAVE METHOD
    private void saveToFile(File file) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            bw.write(ta.getText());
            bw.close();
            JOptionPane.showMessageDialog(this, "Saved successfully!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving file");
        }
    }

    public static void main(String[] args) {
        SimpleNotepad obj = new SimpleNotepad();
        obj.setSize(600, 500);
        obj.setVisible(true);
        obj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}