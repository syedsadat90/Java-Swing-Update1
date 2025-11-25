import javax.swing.*;
import java.awt.event.*;

public class ParkingFeeCalculator {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Parking Fee Calculator");
        frame.setSize(420, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);

        // ---------------- Vehicle Type (Radio Buttons) ----------------
        JLabel vehicleLabel = new JLabel("Select Vehicle Type:");
        vehicleLabel.setBounds(20, 20, 200, 25);
        frame.add(vehicleLabel);

        JRadioButton carRadio = new JRadioButton("Car");
        carRadio.setBounds(180, 20, 70, 25);

        JRadioButton bikeRadio = new JRadioButton("Bike");
        bikeRadio.setBounds(250, 20, 70, 25);

        ButtonGroup vehicleGroup = new ButtonGroup();
        vehicleGroup.add(carRadio);
        vehicleGroup.add(bikeRadio);

        frame.add(carRadio);
        frame.add(bikeRadio);

        // ---------------- Hours Parked (Drop-down) ----------------
        JLabel hourLabel = new JLabel("Hours Parked:");
        hourLabel.setBounds(20, 70, 200, 25);
        frame.add(hourLabel);

        String[] hours = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        JComboBox<String> hourDropdown = new JComboBox<>(hours);
        hourDropdown.setBounds(180, 70, 150, 25);
        frame.add(hourDropdown);

        // ---------------- Calculate Button ----------------
        JButton calculateButton = new JButton("Calculate Fee");
        calculateButton.setBounds(130, 130, 150, 35);
        frame.add(calculateButton);

        // ---------------- Output Label ----------------
        JLabel outputLabel = new JLabel("Your parking fee will appear here.");
        outputLabel.setBounds(20, 200, 350, 25);
        frame.add(outputLabel);

        // ---------------- Button Click Action ----------------
        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // Check if vehicle type is selected
                if (!carRadio.isSelected() && !bikeRadio.isSelected()) {
                    outputLabel.setText("Please select a vehicle type.");
                    return;
                }

                // Get selected hour
                int hours = Integer.parseInt((String) hourDropdown.getSelectedItem());

                // Calculate fee
                int fee = 0;
                if (carRadio.isSelected()) {
                    fee = hours * 50;  // Car fee rate
                } else if (bikeRadio.isSelected()) {
                    fee = hours * 20;  // Bike fee rate
                }

                // Show output
                outputLabel.setText("Total Parking Fee: " + fee + " Taka");
            }
        });

        frame.setVisible(true);
    }
}
