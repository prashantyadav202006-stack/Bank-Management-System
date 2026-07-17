package B.M.S;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class main extends JFrame implements ActionListener {

    JLabel head;

    JButton dep, fast, pin, cash, mini, bal, exit;
    String p;

    main(String p){
        this.p = p;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1380, 900, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l1 = new JLabel(i3);
        l1.setBounds(0, 0, 1380, 900);
        add(l1);

        head = new JLabel("Please Select Your Transaction");
        head.setFont(new Font("Times New Roman", Font.BOLD, 25));
        head.setBounds(380, 160, 350, 50);
        head.setForeground(Color.white);
        l1.add(head);

        dep = new JButton("DEPOSIT");
        dep.setBounds(365, 300, 120, 30);
        dep.setFocusable(false);
        dep.setBackground(new Color(65,125,128));
        dep.addActionListener(this);
        l1.add(dep);

        fast= new JButton("FAST CASH");
        fast.setBounds(365, 350, 120, 30);
        fast.setFocusable(false);
        fast.setBackground(new Color(65,125,128));
        fast.addActionListener(this);
        l1.add(fast);

        pin= new JButton("PIN CHANGE");
        pin.setBounds(365, 400, 120, 30);
        pin.setBackground(new Color(65,125,128));
        pin.setFocusable(false);
        pin.addActionListener(this);
        l1.add(pin);

        cash= new JButton("CASH WITHDRAWL");
        cash.setBounds(600, 300, 150, 30);
        cash.setFocusable(false);
        cash.setBackground(new Color(65,125,128));
        cash.addActionListener(this);
        l1.add(cash);

        mini= new JButton("MINI STATEMENT");
        mini.setBounds(600, 350, 150, 30);
        mini.setFocusable(false);
        mini.setBackground(new Color(65,125,128));
        mini.addActionListener(this);
        l1.add(mini);

        bal= new JButton("BALANCE ENQUIRY");
        bal.setBounds(600, 400, 150, 30);
        bal.setFocusable(false);
        bal.setBackground(new Color(65,125,128));
        bal.addActionListener(this);
        l1.add(bal);

        exit= new JButton("EXIT");
        exit.setBounds(600, 450, 150, 30);
        exit.setFocusable(false);
        exit.setBackground(new Color(65,125,128));
        exit.addActionListener(this);
        l1.add(exit);



       setSize(1380, 900);
       setLocation(50, 0);
       setLayout(null);
       setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //JButton dep, fast, pin, cash, mini, bal, exit;
        if(e.getSource() == dep){
            setVisible(false);
            new dep(p);
        }else if(e.getSource() == bal){
            setVisible(false);
            new  balanceq(p);
        }else if (e.getSource() == cash){
            setVisible(false);
            new with(p);
        }else if (e.getSource() == mini){
            setVisible(false);
            new sta(p);
        }else if (e.getSource() == exit){
            setVisible(false);
            System.exit(0);
        }else if (e.getSource() == fast){
            setVisible(false);
            new fast(p);
        }else if (e.getSource() == pin){
            setVisible(false);
            new change(p);
        }
    }

    public static void main(String[] args){
        new main("");
    }
}
