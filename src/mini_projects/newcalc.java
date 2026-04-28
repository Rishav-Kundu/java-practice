package mini_projects;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class newcalc extends JFrame implements ActionListener {
    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12,b13,b14,b15,b16;
    JButton num[] = new JButton[10];
    JTextField tf1;
    JPanel p1,p2;
    double a1=0.0,a2=0.0;
    int calc=0, dec=0;
    String op="";
    char opp;

    public newcalc()  {

        tf1=new JTextField(10);
        tf1.addActionListener(this);

        p1=new JPanel();
        p1.setLayout(new GridLayout(1,2));
        p1.add(tf1);

        // NUMBER BUTTONS USING LOOP
        for(int i=0;i<=9;i++)
        {
            num[i]=new JButton(Integer.toString(i));
            num[i].addActionListener(this);
        }

        // ASSIGNING NUMBER BUTTONS
        b1=num[7];
        b2=num[8];
        b3=num[9];
        b5=num[4];
        b6=num[5];
        b7=num[6];
        b9=num[1];
        b10=num[2];
        b11=num[3];
        b13=num[0];

        // OPERATOR BUTTONS
        b4=new JButton("+");
        b8=new JButton("-");
        b12=new JButton("X");
        b16=new JButton("/");
        b14=new JButton(".");
        b15=new JButton("=");

        JButton ops[] = {b4,b8,b12,b16,b14,b15};

        for(JButton b: ops)
            b.addActionListener(this);

        p2=new JPanel();
        p2.setLayout(new GridLayout(4,4));

        // ADDING BUTTONS IN SAME ORDER
        JButton order[] = {
                b1,b2,b3,b4,
                b5,b6,b7,b8,
                b9,b10,b11,b12,
                b13,b14,b15,b16
        };

        for(JButton b: order)
            p2.add(b);

        this.setLayout(new BorderLayout());
        this.add(p2,BorderLayout.CENTER);
        this.add(p1,BorderLayout.NORTH);
    }

    public void actionPerformed(ActionEvent e) {

        int b=0;
        String s= ((JButton) e.getSource()).getActionCommand();
        char ch= s.charAt(0);

        if(!Character.isDigit(ch) && !s.equals(".")) {

            b=1;

            if(!op.isEmpty())   // CONTINUOUS CALCULATION
            {
                a2 = Double.parseDouble(tf1.getText());

                System.out.println( a1 + " " + a2 + " " + opp);

                if(opp=='+') {
                    a1 = a1 + a2;
                    System.out.println( (a1-a2) + " + " + a2 + " = " + a1);
                }
                else if(opp=='-') {
                    a1 = a1 - a2;
                    System.out.println( (a1+a2) + " - " + a2 + " = " + a1);
                }
                else if(opp=='*') {
                    a1 = a1 * a2;
                    System.out.println( (a1/a2) + " * " + a2 + " = " + a1);
                }
                else if(opp=='/') {
                    a1 = a1 / a2;
                    System.out.println( (a1*a2) + " / " + a2 + " = " + a1);
                }

                tf1.setText(Double.toString(a1));

                System.out.println("Result = " + a1);
            }

            if(ch=='=')
            {
                op="";
                a2=0;
                return;
            }
            else if(ch=='+')
            {
                opp='+';
            }
            else if(ch=='-')
            {
                opp='-';
            }
            else if(ch=='X')
            {
                opp='*';
            }
            else if(ch=='/')
            {
                opp='/';
            }

            op=s;
            a1=Double.parseDouble(tf1.getText());
            tf1.setText("");
        }

        if(b==0)
        {
            tf1.setText(tf1.getText()+s);
        }
    }

    public static void main(String[] args) {

        newcalc obj=new newcalc();
        obj.setSize(500,500);
        obj.setVisible(true);
    }
}