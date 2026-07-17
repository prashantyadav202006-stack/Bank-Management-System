package B.M.S;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class fast extends JFrame implements ActionListener {

    JLabel head;
    JButton dep, fast, pin, cash, mini, bal, exit;
    String y;
    fast(String y){
        this.y= y;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1380, 900, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l1 = new JLabel(i3);
        l1.setBounds(0, 0, 1380, 900);
        add(l1);

        head = new JLabel("Enter Amount You want to Fast Withdrawal");
        head.setFont(new Font("Times New Roman", Font.BOLD, 19));
        head.setBounds(400, 180, 300, 50);
        head.setForeground(Color.white);
        l1.add(head);

        dep = new JButton("Rs. 100");
        dep.setBounds(365, 300, 120, 30);
        dep.setFocusable(false);
        dep.setBackground(new Color(65,125,128));
        dep.addActionListener(this);
        l1.add(dep);

        fast= new JButton("Rs. 1000");
        fast.setBounds(365, 350, 120, 30);
        fast.setFocusable(false);
        fast.setBackground(new Color(65,125,128));
        fast.addActionListener(this);
        l1.add(fast);

        pin= new JButton("Rs. 5000");
        pin.setBounds(365, 400, 120, 30);
        pin.setBackground(new Color(65,125,128));
        pin.setFocusable(false);
        pin.addActionListener(this);
        l1.add(pin);

        cash= new JButton("Rs. 500");
        cash.setBounds(600, 300, 150, 30);
        cash.setFocusable(false);
        cash.setBackground(new Color(65,125,128));
        cash.addActionListener(this);
        l1.add(cash);

        mini= new JButton("Rs. 2000");
        mini.setBounds(600, 350, 150, 30);
        mini.setFocusable(false);
        mini.setBackground(new Color(65,125,128));
        mini.addActionListener(this);
        l1.add(mini);

        bal= new JButton("Rs. 10000");
        bal.setBounds(600, 400, 150, 30);
        bal.setFocusable(false);
        bal.setBackground(new Color(65,125,128));
        bal.addActionListener(this);
        l1.add(bal);

        exit= new JButton("Back");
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
        if (e.getSource()==exit) {
            setVisible(false);
            new main(y);
        }else {
            String a1 = ((JButton)e.getSource()).getText().substring(4);
            conn c = new conn();
            Date date = new Date();
            try{
                ResultSet resultSet = c.str.executeQuery("select * from amount where pin = '"+y+"'");
                int b =0;
                while (resultSet.next()){
                    if (resultSet.getString("type").equals("Deposit")){
                        b += Integer.parseInt(resultSet.getString("balance"));
                    }else {
                        b -= Integer.parseInt(resultSet.getString("balance"));
                    }
                }

                if (e.getSource() != exit && b < Integer.parseInt(a1)){
                    JOptionPane.showMessageDialog(null, "Insuffient Balance");
                    return;
                }

                c.str.executeUpdate("insert into amount values('"+y+"','"+date+"', 'Withdrawal', '"+a1+"')");
                JOptionPane.showMessageDialog(null, "Rs. "+a1+" Debited Successfully");
            }catch (Exception E){
                E.printStackTrace();
            }
            setVisible(false);
            new main(y);
        }
    }

    public static void main(String[] args) {
        new fast("");
    }
}

