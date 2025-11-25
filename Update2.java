import javax.swing.*;

public class ParkingFeeCalculator {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Parking Fee Calculator");
        frame.setSize(400, 280); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        frame.setLocationRelativeTo(null);

        JLabel vehicleLabel = new JLabel("Vehicle Type (Car/Bike):");
        vehicleLabel.setBounds(20, 20, 200, 25);
        frame.add(vehicleLabel);

        JTextField vehicleField = new JTextField();
        vehicleField.setBounds(180, 20, 150, 25);
        frame.add(vehicleField);

        JLabel hourLabel = new JLabel("Hours Parked:");
        hourLabel.setBounds(20, 70, 200, 25);
        frame.add(hourLabel);

        JTextField hourField = new JTextField();
        hourField.setBounds(180, 70, 150, 25);
        frame.add(hourField);

      

        frame.setVisible(true);
    }
}
