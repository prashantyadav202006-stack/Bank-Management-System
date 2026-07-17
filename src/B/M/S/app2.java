package B.M.S;

import com.mysql.cj.protocol.Resultset;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;



public class app2 extends JFrame implements ActionListener {

    JLabel head, page, reg, cat, income, edu, occ, pan, aad, sen, existing;

    JTextField tpan, taad;

    Choice treg, tcat ,tincome, tedu, tocc;

    JRadioButton tsen, texisting;

    String sformno;
    JRadioButton s1, s2, e1, e2;
    JButton b1;

    public app2(String sformno) {
        this.sformno = sformno;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l1 = new JLabel(i3);
        l1.setBounds(15, 3, 100, 100);
        add(l1);

        head = new JLabel("Additonal Details");
        head.setFont(new Font("Times New Roman", Font.BOLD, 25));
        head.setBounds(250, 5, 310, 50);
        add(head);









        reg = new JLabel("Religion:");
        reg.setFont(new Font("Times New Roman", Font.BOLD, 20));
        reg.setBounds(130, 70, 150, 50);
        add(reg);

        treg = new Choice();
        treg.add("Hindu");
        treg.add("Muslim");
        treg.add("Sikh");
        treg.add("Christian");
        treg.add("Other");
        treg.setBounds(300, 85, 200, 30);
        add(treg);

        cat = new JLabel("Category:");
        cat.setFont(new Font("Times New Roman", Font.BOLD, 20));
        cat.setBounds(130, 120, 150, 50);
        add(cat);

        tcat = new Choice();
        tcat.add("General");
        tcat.add("OBC");
        tcat.add("SC");
        tcat.add("ST");
        tcat.add("Other");
        tcat.setBounds(300, 135, 200, 30);
        add(tcat);

        income = new JLabel("Income:");
        income.setFont(new Font("Times New Roman", Font.BOLD, 20));
        income.setBounds(130, 170, 150, 50);
        add(income);

        tincome = new Choice();
        tincome.add("Null");
        tincome.add("<1,50,000");
        tincome.add("<2,50,000");
        tincome.add("<5,00,000");
        tincome.add("<10,00,000");
        tincome.add("Above 10,00,000");
        tincome.setBounds(300, 185, 200, 30);
        add(tincome);

        edu = new JLabel("Education:");
        edu.setFont(new Font("Times New Roman", Font.BOLD, 20));
        edu.setBounds(130, 220, 150, 50);
        add(edu);

        tedu = new Choice();
        tedu.add("Non-Graduate");
        tedu.add("Graduate");
        tedu.add("Post-Graduate");
        tedu.add("Doctrate");
        tedu.add("PHD");
        tedu.add("Other");
        tedu.setBounds(300, 235, 200, 30);
        add(tedu);

        occ = new JLabel("Occupation:");
        occ.setFont(new Font("Times New Roman", Font.BOLD, 20));
        occ.setBounds(130, 270, 150, 50);
        add(occ);

        tocc = new Choice();
        tocc.add("Salaried");
        tocc.add("Self-Employed");
        tocc.add("Business");
        tocc.add("Student");
        tocc.add("Other");
        tocc.setBounds(300, 285, 200, 30);
        add(tocc);

        pan = new JLabel("PAN Number:");
        pan.setFont(new Font("Times New Roman", Font.BOLD, 20));
        pan.setBounds(130, 320, 150, 50);
        add(pan);

        tpan = new JTextField();
        tpan.setBounds(300, 320, 200, 30);
        add(tpan);

        aad = new JLabel("Aadhar Number:");
        aad.setFont(new Font("Times New Roman", Font.BOLD, 20));
        aad.setBounds(130, 370, 310, 50);
        add(aad);

        taad = new JTextField();
        taad.setBounds(300, 370, 200, 30);
        add(taad);

        sen = new JLabel("Senior Citizen:");
        sen.setFont(new Font("Times New Roman", Font.BOLD, 20));
        sen.setBounds(130, 420, 310, 50);
        add(sen);

        s1 =  new JRadioButton("Yes");
        s1.setBounds(300, 420, 50, 50);
        s1.setOpaque(false);
        add(s1);

        s2 =  new JRadioButton("no");
        s2.setBounds(400, 420, 50, 50);
        s2.setOpaque(false);
        add(s2);

        existing = new JLabel("Existing Citizen:");
        existing.setFont(new Font("Times New Roman", Font.BOLD, 20));
        existing.setBounds(130, 470, 310, 50);
        add(existing);

        e1 =  new JRadioButton("Yes");
        e1.setBounds(300, 470, 50, 50);
        e1.setOpaque(false);
        add(e1);
         e2 =  new JRadioButton("No");
        e2.setBounds(400, 470, 50, 50);
        e2.setOpaque(false);
        add(e2);

//        ButtonGroup bg = new ButtonGroup();
//        bg.add(e1);
//        bg.add(e2);


        b1 = new JButton("Next");
        b1.setBounds(500, 500, 60, 30);
        b1.setFocusable(false);
        b1.addActionListener(this);
        add(b1);


        page= new JLabel("Page 2");
        page.setFont(new Font("Times New Roman", Font.BOLD, 20));
        page.setBounds(600, 650, 330, 30);
        add(page);

        JLabel F = new JLabel("Form No:");
        F.setFont(new Font("Times New Roman", Font.BOLD, 20));
        F.setBounds(230, 35, 100, 50);
        add(F);

        JLabel F1 = new JLabel();
        F1.setBounds(350, 35, 100, 50);
        F1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(F1);


        String query = "select * from signup";
        try{
            conn c = new conn();
            ResultSet rs = c.str.executeQuery(query);
            while(rs.next()){
                F1.setText(rs.getString("form_no"));

            }
        }catch(Exception e){
            e.printStackTrace();
        }
        getContentPane().setBackground(new Color(252, 208, 76));
        setSize(700, 650);
        setLayout(null);
        setLocation(200, 100);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String sreg = treg.getSelectedItem();
        String scat = tcat.getSelectedItem();
        String income = tincome.getSelectedItem();
        String edu = tedu.getSelectedItem();
        String occ = tocc.getSelectedItem();
        String pan = tpan.getText();
        String saad = taad.getText();
        String tsen = null;
        if (s1.isSelected()) {
            tsen = "yes";
        } else if (s2.isSelected()) {
            tsen = "no";
        }
        String texi = null;
        if (e1.isSelected()) {
            texi = "Yes";
        } else if (e2.isSelected()) {
            texi = "noo";
        }


        if (e.getSource() == b1) {
        try {
            conn c = new conn();
            String query_2 = "insert into additonal_d values('"+sformno+"','" + sreg + "', '" + scat + "' ,'" + income + "', '" + edu + "', '" + occ + "', '" + pan + "', '" + saad + "', '" + tsen + "', '" + texi + "' )  ";
            c.str.executeUpdate(query_2);
            JOptionPane.showMessageDialog(null, "Page 2 Insertion is Completed");
        }catch (Exception E){
            E.printStackTrace();
        }
        new app3(sformno);
        setVisible(false);
        }

    }
    public static void main(String[] args){
        new app2("");
    }
}
