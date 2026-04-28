package mini_projects;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class calc extends JFrame implements ActionListener {
    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12,b13,b14,b15,b16;
    JTextField tf1;
    JPanel p1,p2;
    double a1=0.0,a2=0.0;
    int calc=0, dec=0;
    String op="";
    char opp;
    public calc()  {
        tf1=new JTextField(10);
        tf1.addActionListener(this);

        p1=new JPanel();
        p1.setLayout(new GridLayout(1,2));
        p1.add(tf1);

        b1=new JButton("7");
        b2=new JButton("8");
        b3=new JButton("9");
        b4=new JButton("+");
        b5=new JButton("4");
        b6=new JButton("5");
        b7=new JButton("6");
        b8=new JButton("-");
        b9=new JButton("1");
        b10=new JButton("2");
        b11=new JButton("3");
        b12=new JButton("X");
        b13=new JButton("0");
        b14=new JButton(".");
        b15=new JButton("=");
        b16=new JButton("/");

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
        b10.addActionListener(this);
        b11.addActionListener(this);
        b12.addActionListener(this);
        b13.addActionListener(this);
        b14.addActionListener(this);
        b15.addActionListener(this);
        b16.addActionListener(this);

        p2=new JPanel();
        p2.setLayout(new GridLayout(4,4));

        p2.add(b1);
        p2.add(b2);
        p2.add(b3);
        p2.add(b4);
        p2.add(b5);
        p2.add(b6);
        p2.add(b7);
        p2.add(b8);
        p2.add(b9);
        p2.add(b10);
        p2.add(b11);
        p2.add(b12);
        p2.add(b13);
        p2.add(b14);
        p2.add(b15);
        p2.add(b16);


        this.setLayout(new BorderLayout());
        this.add(p2,BorderLayout.CENTER);
        this.add(p1,BorderLayout.NORTH);
    }

    public void actionPerformed(ActionEvent e) {
        int b=0;
        int v=1,v1=1;
        String s= ((JButton) e.getSource()).getActionCommand();
        System.out.println(s);
        char ch= s.charAt(0);
            if(! Character.isDigit(ch)&& !s.equals("."))  {
                b=1;

                if(ch=='=')  {
                    calc=1;
                    a2=Double.parseDouble(tf1.getText());
                    tf1.setText("");
                }
                else if(ch=='+') {
                    op=s;
                    opp='+';
                    a1=Double.parseDouble(tf1.getText());
                    tf1.setText("");
                }
                else if(ch=='-') {
                    op=s;
                    opp='-';
                    a1=Double.parseDouble(tf1.getText());
                    tf1.setText("");
                }
                else if(ch=='X') {
                    op=s;
                    opp='*';
                    a1=Double.parseDouble(tf1.getText());
                    tf1.setText("");
                }
                else if(ch=='/') {
                    op=s;
                    opp='/';
                    a1=Double.parseDouble(tf1.getText());
                    tf1.setText("");
                }
                else  {
                    dec=1;
                }
            }
        if(op.isEmpty()) {
            tf1.setText(tf1.getText()+s);
        }
        else  {
            if(b==0)  {
                tf1.setText(tf1.getText()+s);
        }
       System.out.println(a1 +" "+ a2+ " "+op);
            if(calc==1)  {
                if(opp=='+') {
                    a1 = a1 + a2;
                    op = "";
                    calc=0;
                    tf1.setText(Double.toString(a1));
                    System.out.println(a1);
                    a2=0;
                }
                else if(opp=='-') {
                    a1 = a1 - a2;
                    op = "";
                    calc=0;
                    tf1.setText(Double.toString(a1));
                    System.out.println(a1);
                    a2=0;
                }
                else if(opp=='*') {
                    a1 = a1 * a2;
                    op = "";
                    calc=0;
                    tf1.setText(Double.toString(a1));
                    System.out.println(a1);
                    a2=0;
                }
                else if(opp=='/') {
                    a1 = a1 / a2;
                    op = "";
                    calc=0;
                    tf1.setText(Double.toString(a1));
                    System.out.println(a1);
                    a2=0;
                }
            }
        }
    }

    public static void main(String[] args) {
        calc obj=new calc();
        obj.setSize(500,500);
        obj.setVisible(true);
    }

}

