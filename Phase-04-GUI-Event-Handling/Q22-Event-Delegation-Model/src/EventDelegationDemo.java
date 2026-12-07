import javax.swing.*;

public class EventDelegationDemo {
    public static void main(String[] args) {

        JFrame jfr = new JFrame("Event Delegation Model");

        JLabel jlb = new JLabel("Click any button");
        jlb.setBounds(100, 100, 250, 30);
        jfr.add(jlb);

        JButton jbt = new JButton("Submit");
        JButton jbt1 = new JButton("Clear");

        jbt.setBounds(80, 160, 100, 30);
        jbt1.setBounds(200, 160, 100, 30);

        jfr.add(jbt);
        jfr.add(jbt1);

        var listener = (java.awt.event.ActionListener) e -> {
            if (e.getSource() == jbt) {
                jlb.setText("Submit Button Clicked");
            } else if (e.getSource() == jbt1) {
                jlb.setText("Form Cleared");
            }
        };

        jbt.addActionListener(listener);
        jbt1.addActionListener(listener);

        jfr.setSize(400, 300);
        jfr.setLayout(null);
        jfr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfr.setLocationRelativeTo(null);
        jfr.setVisible(true);
    }
}