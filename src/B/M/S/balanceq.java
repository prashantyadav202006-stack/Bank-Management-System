package B.M.S;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class balanceq extends JFrame {
    JLabel head, t1;

    JButton back;
    String y;

     balanceq(String y) {
         this.y = y;

         ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
         Image i2 = i1.getImage().getScaledInstance(1380, 900, Image.SCALE_SMOOTH);
         ImageIcon i3 = new ImageIcon(i2);
         JLabel l1 = new JLabel(i3);
         l1.setBounds(0, 0, 1380, 900);
         add(l1);

         head = new JLabel("Your Current Balance IS \n  Rs:");
         head.setFont(new Font("Times New Roman", Font.BOLD, 19));
         head.setBounds(400, 180, 300, 50);
         head.setForeground(Color.white);
         l1.add(head);

         t1 = new JLabel();
         t1.setBounds(400, 250, 300, 30);
         t1.setFont(new Font("Times New Roman", Font.BOLD, 23));
         t1.setForeground(Color.white);
         l1.add(t1);



         try{
             int b = 0;
             conn c = new conn();
             ResultSet rs = c.str.executeQuery("select * from amount where pin = '"+y+"'");
             while(rs.next()){
                 if(rs.getString("type").equals("Deposit")){
                     b += Integer.parseInt(rs.getString("balance"));
                 }else if(rs.getString("type").equals("Withdrawal")){
                     b -= Integer.parseInt(rs.getString("balance"));
                 }
                 t1.setText(""+b);
             }
         }catch(Exception e){
             e.printStackTrace();
         }




         back = new JButton("Back");
         back.setBounds(650, 450, 100, 30);
         back.setFocusable(false);
         back.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 setVisible(false);
                 new main(y);
             }
         });
         l1.add(back);

         setSize(1380, 900);
         setLocation(50, 0);
         setLayout(null);
         setVisible(true);
    }
    public static void main(String[] args){
         new balanceq("");
    }
}
