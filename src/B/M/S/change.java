package B.M.S;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class change extends JFrame implements ActionListener {

    JLabel head ,newp, re;

    JTextField t1,t2 ;
    JButton depo, back;
    String y;

    change(String y){
        this.y = y;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1380, 900, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l1 = new JLabel(i3);
        l1.setBounds(0, 0, 1380, 900);
        add(l1);

        head = new JLabel("Change Your Pin");
        head.setFont(new Font("Times New Roman", Font.BOLD, 19));
        head.setBounds(400, 180, 300, 50);
        head.setForeground(Color.white);
        l1.add(head);


        newp = new JLabel("Enter Pin:");
        newp.setFont(new Font("Times New Roman", Font.BOLD, 19));
        newp.setBounds(400, 230, 300, 50);
        newp.setForeground(Color.white);
        l1.add(newp);

        t1  = new JTextField();
        t1.setBounds(560, 240, 130, 30);
        t1.setBackground(new Color(65,125,128));
        l1.add(t1);


        re = new JLabel("Re-Enter New Pin");
        re.setFont(new Font("Times New Roman", Font.BOLD, 19));
        re.setBounds(400, 300, 300, 50);
        re.setForeground(Color.white);
        l1.add(re);

        t2 = new JTextField();
        t2.setBounds(560, 310, 130, 30);
        t2.setBackground(new Color(65,125,128));
        l1.add(t2);

        depo = new JButton("Conform");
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
                conn c = new conn();
                c.str.executeUpdate("update login set pin = '"+t1.getText()+"' where pin = '"+y+"' ");
                c.str.executeUpdate("update amount set pin = '"+t1.getText()+"' where pin = '"+y+"' ");
                JOptionPane.showMessageDialog(null, "Pin Change Successfully");
            } catch (Exception E) {
                E.printStackTrace();
            }
        }else if(e.getSource()==back) {
            setVisible(false);
            new main("");
        }
    }

    public static void main(String[] args){
        new change("");
    }
}
