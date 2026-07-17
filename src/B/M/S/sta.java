package B.M.S;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import net.proteanit.sql.DbUtils;

public class sta extends JFrame implements ActionListener {
    JLabel head, da, ty, am, to;
    JButton exit;
    String y;
    JTable table;


    sta(String y) {

        getContentPane().setBackground(new Color(255,204,204));
        this.y = y;

        head = new JLabel("Yadav Bank");
        head.setBounds(100, 10, 150, 30);
        head.setFont(new Font("Times New Roman", Font.BOLD, 25));
        add(head);

        table = new JTable();
        try{
            conn c = new conn();
            ResultSet rs = c.str.executeQuery("select * from amount  where pin = '"+y+"'   ");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            e.printStackTrace();
        }
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 50, 300, 400);
        scroll.setBackground(new Color(255,204,204));
        add(scroll);

        exit = new JButton("Exit");
//        exit.setForeground(Color.WHITE);
        exit.setFont(new Font("Times New Roman", Font.BOLD, 25));
        exit.setBounds(20, 500, 100, 30);
        exit.addActionListener(this);
        add(exit);




        setSize(400, 600);
        setLocation(20, 20);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == exit){
            setVisible(false);
            new main(y);
        }
    }

    public static void main(String[] args) {
    new sta("");
}
}


