package B.M.S;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class with extends JFrame implements ActionListener {

    JLabel head;
    JTextField to;
    JButton depo, back;
    String y;

    with(String y){
        this.y = y;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1380, 900, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l1 = new JLabel(i3);
        l1.setBounds(0, 0, 1380, 900);
        add(l1);

        head = new JLabel("Enter Amount You want to Withdrawal");
        head.setFont(new Font("Times New Roman", Font.BOLD, 19));
        head.setBounds(400, 180, 350, 50);
        head.setForeground(Color.white);
        l1.add(head);

        to = new JTextField();
        to.setBounds(400, 250, 300, 30);
        to.setBackground(new Color(65,125,128));
        l1.add(to);

        depo = new JButton("Withdraw");
        depo.setBounds(650, 400, 100, 30);
        depo.setFocusable(false);
        depo.setBackground(new Color(65,125,128));
        depo.addActionListener(this);
        l1.add(depo);

        back = new JButton("Back");
        back.setBounds(650, 450, 100, 30);
        back.setFocusable(false);
        back.setBackground(new Color(65,125,128));
        back.addActionListener(this);
        l1.add(back);

        setSize(1380, 900);
        setLocation(50, 0);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==depo) {
            try {
                String a = to.getText();
                Date date = new Date();
                if (to.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Please enter the Amount you want to withdraw");
                } else {
                    conn c = new conn();
                    ResultSet resultSet = c.str.executeQuery("select * from amount where pin = '" + y + "'");
                    int b = 0;
                    while (resultSet.next()) {
                        if (resultSet.getString("type").equals("Deposit")) {
                            b += Integer.parseInt(resultSet.getString("balance"));
                        } else if (resultSet.getString("type").equals("Withdrawal")) {
                            b -= Integer.parseInt(resultSet.getString("balance"));
                        }
                    }
                    if (b < Integer.parseInt(a)) {
                        JOptionPane.showMessageDialog(null, "Insuffient Balance");
                        return;
                    }

                    c.str.executeUpdate("insert into amount values('" + y + "', '" + date + "', 'Withdrawal', '" + a + "' )");
                    JOptionPane.showMessageDialog(null, "Rs. " + a + " Debited Successfully");
                    setVisible(false);
                    new main(y);

                }
            } catch (Exception E) {
                E.printStackTrace();
            }

        }else if (e.getSource()==back) {
            setVisible(false);
            new main(y);
        }
    }

    public static void main(String[] args){
        new with("");
    }
}
