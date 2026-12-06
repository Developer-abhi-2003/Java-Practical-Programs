import javax.swing.*;
import java.awt.*;

public class InterestCalculator {
    public static void main(String[] args) {

        JFrame f1 = new JFrame("Interest Calculator");


        JLabel jlb = new JLabel("Principal Amount");
        JLabel jlb1 = new JLabel("Rate of Interest");
        JLabel jlb2 = new JLabel("Time");
        jlb.setBounds(50, 50, 100, 30);
        jlb1.setBounds(50, 80, 100, 30);
        jlb2.setBounds(50, 110, 100, 30);
        f1.add(jlb);
        f1.add(jlb1);
        f1.add(jlb2);

        JTextField jtf = new JTextField();
        JTextField jtf1 = new JTextField();
        JTextField jtf2 = new JTextField( );
        jtf.setBounds(200, 50, 200, 30);
        jtf1.setBounds(200, 80, 200, 30);
        jtf2.setBounds(200, 110, 200, 30);
        f1.add(jtf);
        f1.add(jtf1);
        f1.add(jtf2);


        JLabel jlb3 = new JLabel("Simple Interest");
        jlb3.setBounds(150, 300, 150, 30);
        f1.add(jlb3);


        JButton jbt = new JButton("Calculate");
        jbt.setBounds(150, 150, 100, 30);
        f1.add(jbt);
        jbt.addActionListener(e ->{
            double p,r,t,si;
            try {
                p = Double.parseDouble(jtf.getText());
                r = Double.parseDouble(jtf1.getText());
                t = Double.parseDouble(jtf2.getText());
                si = (p * r * t)/100;
                jlb3.setText("Simple Interest : " + si);
            }
            catch (NumberFormatException i){
                JOptionPane.showMessageDialog(null,"Please Enter only Numerics");
            }

        });




        f1.setSize(800, 600);
        f1.setLayout(null);
        f1.setVisible(true);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}