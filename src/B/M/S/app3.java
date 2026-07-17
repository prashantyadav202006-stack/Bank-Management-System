package B.M.S;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Random;

public class app3 extends JFrame implements ActionListener {

    JLabel head, name, card, pin, req, not, word, page;
    JRadioButton a1, a2, a3, a4, r1, r2, r3, r4, r5, r6;
    JTextField username, password;
    JButton sub, cancel;
    String sformno;

    app3(String sformno) {
        this.sformno = sformno;

        ImageIcon i1 = new  ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 =  new ImageIcon(i2);
        JLabel l1 = new JLabel(i3);
        l1.setBounds(50, 0, 100, 100);
        add(l1);

        head = new JLabel("Account Details");
        head.setFont(new Font("Times New Roman", Font.BOLD, 25));
        head.setBounds(250, 5, 310, 50);
        add(head);

        name = new JLabel("Account Type:");
        name.setFont(new Font("Times New Roman", Font.BOLD, 20));
        name.setBounds(105, 110, 330, 30);
        add(name);

        a1 = new JRadioButton("Saving Account");
        a1.setFont(new Font("Times New Roman", Font.BOLD, 12));
        a1.setBounds(130, 145, 120, 30);
        a1.setFocusable(false);
        a1.setOpaque(false);
        add(a1);

        a2 = new JRadioButton("Current Account");
        a2.setFont(new Font("Times New Roman", Font.BOLD, 12));
        a2.setBounds(130, 175, 120, 30);
        a2.setOpaque(false);
        a2.setFocusable(false);
        add(a2);

        a3 = new JRadioButton("Fixed Deposit Account");
        a3.setFont(new Font("Times New Roman", Font.BOLD, 12));
        a3.setBounds(350, 145, 170, 30);
        a3.setOpaque(false);
        a3.setFocusable(false);
        add(a3);

        a4 = new JRadioButton("Deposit Account");
        a4.setFont(new Font("Times New Roman", Font.BOLD, 12));
        a4.setBounds(350, 175, 120, 30);
        a4.setOpaque(false);
        a4.setFocusable(false);
        add(a4);

        card = new  JLabel("Card Number:");
        card.setFont(new Font("Times New Roman",Font.BOLD,20));
        card.setBounds(130, 230, 200, 50);
        add(card);

        JLabel l2 = new JLabel("XXXX-XXXX-XXXX-");
        l2.setBounds(350, 230, 200, 50);
        add(l2);

        not = new JLabel("");
        not.setFont(new Font("Times New Roman", Font.BOLD,18));
        not.setBounds(459, 230, 200, 50);
        add(not);

        Random ran = new Random();
        int num = ran.nextInt() % 10000;
        not.setText(""+ Math.abs(num));


        pin = new  JLabel("Pin:");
        pin.setFont(new Font("Times New Roman",Font.BOLD,20));
        pin.setBounds(130, 280, 200, 50);
        add(pin);

        JLabel l3 = new JLabel("XXXX");
        l3.setBounds(350, 280, 200, 50);
        add(l3);

        req = new JLabel("Service Required:");
        req.setFont(new Font("Times New Roman",Font.BOLD,20));
        req.setBounds(130, 350, 200, 50);
        add(req);

        r1 = new JRadioButton("ATM Card");
        r1.setFont(new Font("Times New Roman",Font.BOLD,12));
        r1.setBounds(150, 380, 200, 50);
        r1.setOpaque(false);
        r1.setFocusable(false);
        add(r1);

        r2 = new JRadioButton("Mobile Banking");
        r2.setFont(new Font("Times New Roman",Font.BOLD,12));
        r2.setBounds(150, 430, 200, 50);
        r2.setOpaque(false);
        r2.setFocusable(false);
        add(r2);

        r3 = new JRadioButton("Cheque Book");
        r3.setFont(new Font("Times New Roman",Font.BOLD,12));
        r3.setBounds(150, 480, 200, 50);
        r3.setOpaque(false);
        r3.setFocusable(false);
        add(r3);

        r4 = new JRadioButton("Internet Banking");
        r4.setFont(new Font("Times New Roman", Font.BOLD,12));
        r4.setBounds(350, 380, 200, 50);
        r4.setOpaque(false);
        r4.setFocusable(false);
        add(r4);

        r5 = new JRadioButton("Email Alerts");
        r5.setFont(new Font("Times New Roman", Font.BOLD,12));
        r5.setBounds(350, 430, 200, 50);
        r5.setOpaque(false);
        r5.setFocusable(false);
        add(r5);

        r6 = new JRadioButton("E-Statement");
        r6.setFont(new Font("Times New Roman", Font.BOLD,12));
        r6.setBounds(350, 480, 200, 50);
        r6.setOpaque(false);
        r6.setFocusable(false);
        add(r6);

        word = new JLabel("I hereby declares that the above entered details corret to the best of my knowledge.");
        word.setFont(new Font("Times New Roman", Font.BOLD,12));
        word.setBounds(130, 530, 500, 50);
        add(word);

        JCheckBox cb = new JCheckBox();
        cb.setBounds(105, 545, 20, 20);
        cb.setFocusable(false);
        add(cb);

        sub = new JButton("Submit");
        sub.setFont(new Font("Times New Roman", Font.BOLD,20));
        sub.setBounds(200, 590, 100, 30);
        sub.setFocusable(false);
        sub.addActionListener(this);
        add(sub);

        cancel = new JButton("Cancel");
        cancel.setFont(new Font("Times New Roman", Font.BOLD,20));
        cancel.setBounds(350, 590, 100, 30);
        cancel.setFocusable(false);
        add(cancel);

        page= new JLabel("Page 3");
        page.setFont(new Font("Times New Roman", Font.BOLD, 20));
        page.setBounds(600, 600, 330, 30);
        add(page);

        JLabel F = new JLabel("Form No:");
        F.setFont(new Font("Times New Roman", Font.BOLD, 20));
        F.setBounds(230, 35, 100, 50);
        add(F);

        JLabel Fo = new JLabel();
        Fo.setBounds(350, 35, 100, 50);
        Fo.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(Fo);
        String query = "select * from signup";
        try{
            conn c = new conn();
            ResultSet rs = c.str.executeQuery(query);
            while(rs.next()){
                Fo.setText(rs.getString("form_no"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        getContentPane().setBackground(new Color(215,252,252));

        setSize(700, 700);
        setLocation(250, 100);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String type = null;
        if(a1.isSelected()){
            type = "Saving Account";
        }else if(a2.isSelected()){
            type = "Current Account";
        }else if(a3.isSelected()){
            type = "Fixed Deposit Account";
        }else if(a4.isSelected()){
            type = "Deposit Account";
        }

        String v = null;
        if(r1.isSelected()){
            v = "ATM Card";
        }else if(r2.isSelected()){
            v = "Mobile Banking";
        }else if(r3.isSelected()){
            v = "Cheque Book";
        }else if(r4.isSelected()){
            v = "Internet Banking";
        }else if(r5.isSelected()){
            v = "Email Alerts";
        }else if(r6.isSelected()){
            v = "E-Statement";
        }


        Random ran = new Random();
        long num = (ran.nextLong() % 90000000L) + 1409963000000000L;
        String x = ""+ Math.abs(num);

        Random rana = new Random();
        long numa = (rana.nextLong() % 9000L)+ 10000L;
        String y = "" + Math.abs(numa);



        if(e.getSource() == sub) {
            try{
                conn c = new conn();
                String qu = "insert into acc values('"+sformno+"', '"+type+"', '"+v+"')    ";
                String o = "insert into login values('"+sformno+"', '"+x+"', '"+y+"') ";
                c.str.executeUpdate(qu);
                c.str.executeUpdate(o);
            }catch(Exception E){
                E.printStackTrace();
            }
            JOptionPane.showMessageDialog(null, "Card number: " + x + "\n Pin :" + y);
            new dep(y);
            new with(y);

            setVisible(false);
        }else {
//            new app2("");
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new app3("");
    }
}
