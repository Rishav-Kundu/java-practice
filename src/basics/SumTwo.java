package basics;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SumTwo extends JFrame {
    JButton b1,b2,b3,b4,b5,b6;
    JTextField tf1,tf2,tf3;
    JLabel l1,l2,l3;

    public SumTwo(){
        b1=new JButton("Add");
        b2=new JButton("Subtract");
        b3=new JButton("Multiply");
        b4=new JButton("Divide");
        b5=new JButton("Cancel");
        b6=new JButton("Exit");

        tf1=new JTextField(15);
        tf2=new JTextField(15);
        tf3=new JTextField(15);
        tf3.setEditable(false);

        l1=new JLabel("Number 1");
        l2=new JLabel("Number 2");
        l3=new JLabel("Result");

        b1.addActionListener(new MyButton());
        b2.addActionListener(new MyButton());
        b3.addActionListener(new MyButton());
        b4.addActionListener(new MyButton());
        b5.addActionListener(new MyButton());
        b6.addActionListener(new MyButton());

        setLayout(new GridLayout(6,2));

        add(l1);
        add(tf1);
        add(l2);
        add(tf2);
        add(l3);
        add(tf3);
        add(b1);
        add(b2);
        add(b3);
        add(b4);
        add(b5);
        add(b6);
    }

    class MyButton implements ActionListener{
        public void actionPerformed(ActionEvent ae) {
            String str = ae.getActionCommand();
            String a1 = tf1.getText();
            String a2 = tf2.getText();
            int k=0;
            if (str.equals("Cancel")) {
                tf1.setText("");
                tf2.setText("");
                tf3.setText("");

                for (int i = 0; i < a1.length(); i++) {
                    char ch = a1.charAt(i);

                    if (ch < 48 || ch > 57) {
                        k = 1;
                        break;
                    }
                }
                for (int i = 0; i < a2.length(); i++) {
                    char ch = a2.charAt(i);

                    if (ch < 48 || ch > 57) {
                        k = 1;
                        break;
                    }
                }
            }
            if (str.equals("Stop")) {
                System.exit(0);
            }

            if (a1.isEmpty() || a2.isEmpty()) {
                tf3.setText("Invalid");
            } else if (k == 0) {

                if (str.equals("Add")) {

                    int n = Integer.parseInt(tf1.getText());
                    int m = Integer.parseInt(tf2.getText());
                    int sum = n + m;
                    tf3.setText("" + sum);

                } else if (str.equals("Subtract")) {

                    int n = Integer.parseInt(tf1.getText());
                    int m = Integer.parseInt(tf2.getText());
                    int diff = n - m;
                    tf3.setText("" + diff);

                } else if (str.equals("Multiply")) {

                    int n = Integer.parseInt(tf1.getText());
                    int m = Integer.parseInt(tf2.getText());
                    int mul = n * m;
                    tf3.setText("" + mul);

                } else if (str.equals("Divide")) {

                    double n = Integer.parseInt(tf1.getText());
                    double m = Integer.parseInt(tf2.getText());
                    double div = n / m;
                    tf3.setText("" + div);

                } else if (str.equals("Cancel")) {
                    tf1.setText("");
                    tf2.setText("");
                    tf3.setText("");
                } else {
                    System.exit(0);
                }
            } else {
                tf3.setText("Invalid");
            }

        }
    }
    public static void main(String[] args) {
        SumTwo obj = new SumTwo();
        obj.setSize(600,600);
        obj.setVisible(true);
    }
}
