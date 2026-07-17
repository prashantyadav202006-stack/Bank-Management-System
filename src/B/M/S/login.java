package B.M.S;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

//import static jdk.internal.agent.Agent.getText;

public class login extends JFrame implements ActionListener {

    JLabel head , card, pin;

    JTextField username;

    JPasswordField password;

    JButton signin , signup, back;

    login() {
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/backbg.png"));
        Image i2 = i1.getImage().getScaledInstance(900, 600, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l1 = new JLabel(i3);
        l1.setBounds(0, 0, 900, 600);
        add(l1);

        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image i5 = i4.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i6 = new ImageIcon(i5);
        JLabel l2 = new JLabel(i6);
        l2.setBounds(350, 10, 100, 100);
        l1.add(l2);

        head = new JLabel("Welcome To ATM");
        head.setFont(new Font("Times New Roman", Font.BOLD, 25));
        head.setBounds(300, 130, 200, 50);
        l1.add(head);

        card = new JLabel("Card NO:");
        card.setFont(new Font("Times New Roman", Font.BOLD, 25));
        card.setBounds(270, 230, 200, 50);
        l1.add(card);

        username = new JTextField();
        username.setBounds(400, 240, 200, 20);
        l1.add(username);

        pin = new JLabel("Pin:");
        pin.setFont(new Font("Times New Roman", Font.BOLD, 25));
        pin.setBounds(270, 300, 200, 50);
        l1.add(pin);

        password = new JPasswordField();
        password.setBounds(400, 320, 200, 20);
        l1.add(password);

        signup = new JButton("Signup");
        signup.setBounds(380, 450, 240, 35);
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.setFocusable(false);
        signup.addActionListener(this);
        l1.add(signup);

        back = new JButton("Back");
        back.setBounds(520, 400, 100, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFocusable(false);
        l1.add(back);

        signin = new JButton("Signin");
        signin.setFocusable(false);
        signin.setBounds(380, 400, 100, 30);
        signin.setBackground(Color.BLACK);
        signin.setForeground(Color.WHITE);
        signin.addActionListener(this);
        l1.add(signin);

        setTitle("Login");
        setLocation(300, 170);
        setSize(900, 600);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==signup){
            new app1();
            setVisible(false);
        }else if(e.getSource()==signin){
            try{
                conn c = new conn();
                String u= username.getText();
                String p =password.getText();
                String q = "select * from login where card_no = '"+u+"'and pin = '"+p+"' ";
                ResultSet rs = c.str.executeQuery(q);
                if (rs.next()){
                    JOptionPane.showMessageDialog(null, "Welcome To ATM");
                    setVisible(false);
                    new main(p);
                }else{
                    JOptionPane.showMessageDialog(null, "Invalid Card No or Pin no");
                }


            }catch(Exception E){
                E.printStackTrace();
            }
        }
    }

    public static void main(String[] args){
        new login();
    }

}
