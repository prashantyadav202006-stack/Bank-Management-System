package B.M.S;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

public class app1 extends JFrame implements ActionListener {

    JLabel head, page, head0, name, fname, gender, dob, email, status, add, city, state, pin, no;

    JTextField tname, tfname, tdob, temail, tadd, tcity, tstate, tpin;

    JButton next;

    JDateChooser dateChooser;

    JRadioButton g1,g2, m2,m3, m1;

    app1(){



        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l1 = new JLabel(i3);
        l1.setBounds(15, 3, 100, 100);
        add(l1);

        head = new JLabel("APPLICATION FORM NO.");
        head.setFont(new Font("Times New Roman", Font.BOLD, 25));
        head.setBounds(150, 3, 310, 50);
        add(head);

        no =  new JLabel("");
        no.setBounds(465, 3, 100, 50);
        no.setFont(new Font("Times New Roman", Font.BOLD, 25));
        add(no);

        Random ran = new Random();
        long num = ran.nextLong() % 10000;
        no.setText(""+ Math.abs(num));


        head0 = new JLabel("Personal Details");
        head0.setFont(new Font("Times New Roman", Font.BOLD, 20));
        head0.setBounds(210, 50, 330, 50);
        add(head0);

        name = new JLabel("Name:");
        name.setFont(new Font("Times New Roman", Font.BOLD, 20));
        name.setBounds(120, 150, 330, 30);
        add(name);

        tname = new JTextField();
        tname.setBounds(300, 150, 250, 30);
        add(tname);


        fname= new JLabel("Father Name");
        fname.setFont(new Font("Times New Roman", Font.BOLD, 20));
        fname.setBounds(120, 200, 330, 30);
        add(fname);

        tfname = new JTextField();
        tfname.setBounds(300, 200, 250, 30);
        add(tfname);

        gender= new JLabel("Gender");
        gender.setFont(new Font("Times New Roman", Font.BOLD, 20));
        gender.setBounds(120, 250, 330, 30);
        add(gender);

        g1 = new JRadioButton("Male");
        g1.setFont(new Font("Times New Roman", Font.BOLD, 15));
        g1.setBounds(300, 250, 100, 30);
        g1.setOpaque(false);
        add(g1);

        g2 = new JRadioButton("Female");
        g2.setFont(new Font("Times New Roman", Font.BOLD, 15));
        g2.setBounds(400, 250, 100, 30);
        g2.setOpaque(false);
        add(g2);


        dob= new JLabel("Date Of Birth");
        dob.setFont(new Font("Times New Roman", Font.BOLD, 20));
        dob.setBounds(120, 300, 330, 30);
        add(dob);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 300, 250, 30);
        add(dateChooser);

        email= new JLabel("Email");
        email.setFont(new Font("Times New Roman", Font.BOLD, 20));
        email.setBounds(120, 350, 330, 30);
        add(email);

        temail = new JTextField();
        temail.setBounds(300, 350, 250, 30);
        add(temail);

        status= new JLabel("Marital Status");
        status.setFont(new Font("Times New Roman", Font.BOLD, 20));
        status.setBounds(120, 400, 330, 30);
        add(status);

        m1 = new  JRadioButton("Married");
        m1.setFont(new Font("Times New Roman", Font.BOLD, 15));
        m1.setBounds(290, 400, 100, 30);
        m1.setOpaque(false);
        add(m1);

        m2 = new JRadioButton("Unmarried");
        m2.setFont(new Font("Times New Roman", Font.BOLD, 15));
        m2.setBounds(390, 400, 100, 30);
        m2.setOpaque(false);
        add(m2);

        m3 = new JRadioButton("Other");
        m3.setFont(new Font("Times New Roman", Font.BOLD, 15));
        m3.setBounds(490, 400, 100, 30);
        m3.setOpaque(false);
        add(m3);


        add= new JLabel("Address");
        add.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add.setBounds(120, 450, 330, 30);
        add(add);

        tadd = new JTextField();
        tadd.setBounds(300, 450, 250, 30);
        add(tadd);

        city= new JLabel("City");
        city.setFont(new Font("Times New Roman", Font.BOLD, 20));
        city.setBounds(120, 500, 330, 30);
        add(city);

        tcity = new JTextField();
        tcity.setBounds(300, 500, 250, 30);
        add(tcity);

        state= new JLabel("State");
        state.setFont(new Font("Times New Roman", Font.BOLD, 20));
        state.setBounds(120, 550, 330, 30);
        add(state);

        tstate = new JTextField();
        tstate.setBounds(300, 550, 250, 30);
        add(tstate);

        pin= new JLabel("Pin");
        pin.setFont(new Font("Times New Roman", Font.BOLD, 20));
        pin.setBounds(120, 600, 330, 30);
        add(pin);

        tpin = new JTextField();
        tpin.setBounds(300, 600, 250, 30);
        add(tpin);

        next= new JButton("Next");
        next.setFont(new Font("Times New Roman", Font.BOLD, 20));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(450, 650, 100, 30);
        next.addActionListener(this);
        add(next);

        page= new JLabel("Page 1");
        page.setFont(new Font("Times New Roman", Font.BOLD, 20));
        page.setBounds(600, 700, 330, 30);
        add(page);













        getContentPane().setBackground(new Color(222,255,228));


        setSize(700, 800);
        setLocation(300, 50);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String sformno = no.getText();
        String sname = tname.getText();
        String sfname = tfname.getText();
        String sdob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String semail = temail.getText();
        String sadd = tadd.getText();
        String scity = city.getText();
        String sstate = state.getText();
        String spin = tpin.getText();
        String gender = null;
        if(g1.isSelected()){
            gender = "Male";
        }else if(g2.isSelected()){
            gender = "Female";
        }
        String marital = null;
        if(m1.isSelected()){
            marital = "Married";
        }else if(m2.isSelected()){
            marital = "Unmarried";
        }else if(m3.isSelected()){
            marital = "Other";
        }

        if(e.getSource()==next){


            String query_1 = "insert into signup values('"+sformno+"', '"+sname+"','"+sfname+"', '"+gender+"', '"+sdob+"', '"+semail+"','"+marital+"', '"+sadd+"', '"+scity+"', '"+sstate+"', '"+spin+"')";
            try{
                conn c = new  conn();
                c.str.executeUpdate(query_1);

            }catch(Exception E){
            E.printStackTrace();
            }
            new app2(sformno);
            setVisible(false);
        }
    }

    public static void main(String[] args){
        new app1();
    }
}
