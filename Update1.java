import javax.swing.*;

public class Update1 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Parking Fee Calculator - Update 1");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Only the Title – No input fields, no buttons, no calculations
        JLabel titleLabel = new JLabel("Parking Fee Calculator");
        titleLabel.setBounds(80, 70, 200, 30);
        frame.add(titleLabel);

        frame.setVisible(true);
    }
}
