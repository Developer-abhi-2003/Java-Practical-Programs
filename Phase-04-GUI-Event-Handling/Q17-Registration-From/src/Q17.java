import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class Q17 {
    public static void main(String[] args) {

        JFrame jfr = new JFrame("Registration Form in Java");

        JLabel jlb1, jlb2, jlb3, jlb4, jlb5, jlb6, jlb7, jlb8, jlb9;
        JTextField jtf1, jtf2, jtf3, jtf4, jtf5;
        JPasswordField jpf1, jpf2;
        JComboBox<String> jbx1, jbx2;
        JButton jb1, jb2;

        jlb1 = new JLabel("Name :");
        jlb2 = new JLabel("Email-ID :");
        jlb3 = new JLabel("Create Password :");
        jlb4 = new JLabel("Confirm Password :");
        jlb5 = new JLabel("Country : ");
        jlb6 = new JLabel("State : ");
        jlb7 = new JLabel("Phone No :");
        jlb8 = new JLabel("Registration Form in Windows From : ");
        jlb9 = new JLabel();
        jlb1.setBounds(50, 150, 150, 20);
        jlb2.setBounds(50, 180, 150, 20);
        jlb3.setBounds(50, 210, 150, 20);
        jlb4.setBounds(50, 240, 150, 20);
        jlb5.setBounds(50, 270, 150, 20);
        jlb6.setBounds(50, 300, 150, 20);
        jlb7.setBounds(50, 330, 150, 20);
        jlb8.setBounds(80, 80, 600, 50);
        jlb8.setFont(new Font("TIMES NEW ROMAN", Font.BOLD, 30));
        jlb8.setForeground(new Color(44,44,250));
        jlb9.setBounds(200, 500, 200, 30);
        jfr.add(jlb1);
        jfr.add(jlb2);
        jfr.add(jlb3);
        jfr.add(jlb4);
        jfr.add(jlb5);
        jfr.add(jlb6);
        jfr.add(jlb7);
        jfr.add(jlb8);
        jfr.add(jlb9);


        jtf1 = new JTextField();
        jtf2 = new JTextField();

        jtf4 = new JTextField();

        jtf1.setBounds(250, 150, 200, 20);
        jtf2.setBounds(250, 180, 200, 20);
        jtf4.setBounds(250, 330, 200, 20);
        jfr.add(jtf1);
        jfr.add(jtf2);
        jfr.add(jtf4);

        jpf1 = new JPasswordField();
        jpf2 = new JPasswordField();
        jpf1.setBounds(250, 210, 200, 20);
        jpf2.setBounds(250, 240, 200, 20);
        jfr.add(jpf1);
        jfr.add(jpf2);

        jbx1 = new JComboBox<>();
        jbx2 = new JComboBox<>();
        jbx1.setBounds(250, 270, 200, 20);
        jbx2.setBounds(250, 300, 200, 20);
        jbx1.addItem("India");
        jbx1.addItem("USA");
        jbx1.addItem("UK");
        jbx1.addActionListener(e -> {
            jbx2.removeAllItems();
            jbx2.addItem("Select State");
            if ("India".equals(jbx1.getSelectedItem())){
                jbx2.addItem("UP");
                jbx2.addItem("MH");
                jbx2.addItem("MP");
                jbx2.addItem("CG");
            } else if ("USA".equals(jbx1.getSelectedItem())) {
                jbx2.addItem("NEW YORK");
                jbx2.addItem("Washington D.C.");
            } else if ("UK".equals(jbx1.getSelectedItem())) {
                jbx2.addItem("London");
                jbx2.addItem("NO");
            }
        });
        jfr.add(jbx1);
        jfr.add(jbx2);

        jb1 = new JButton("Submit");
        jb2 = new JButton("Clear");
        jb1.setBounds(100, 400, 80, 30);
        jb2.setBounds(200, 400, 80, 30);
        jb1.addActionListener(e -> {
            char p1[] = jpf1.getPassword();
            char p2[] = jpf2.getPassword();;
            if (Arrays.equals(p1, p2))
                jlb9.setText("Your form is submited");
            else
                jlb9.setText("Please Enter Same Password");

        });
        jb2.addActionListener(e -> {
            jtf1.setText("");
            jtf2.setText("");
            jtf4.setText("");
            jpf1.setText("");
            jpf2.setText("");
            jbx1.setSelectedIndex(0);
            jbx2.setSelectedIndex(0);
            jlb9.setText("");
        });
        jfr.add(jb1);
        jfr.add(jb2);


        jfr.setSize(800, 700);
        jfr.setLayout(null);
        jfr.setVisible(true);
        jfr.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
}