import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class EcoTrackGUI extends JFrame implements ActionListener {

    // Input fields
    JTextField electricityField, fuelField, wasteField;
    JTextArea resultArea;

    // Emission factors
    static final double ELECTRICITY_FACTOR = 0.85;
    static final double FUEL_FACTOR = 2.31;
    static final double WASTE_FACTOR = 0.5;

    public EcoTrackGUI() {
        setTitle("EcoTrack: Carbon Footprint Estimator");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Labels and fields
        add(new JLabel("Electricity (kWh/month):"));
        electricityField = new JTextField(10);
        add(electricityField);

        add(new JLabel("Fuel (liters/month):"));
        fuelField = new JTextField(10);
        add(fuelField);

        add(new JLabel("Waste (kg/week):"));
        wasteField = new JTextField(10);
        add(wasteField);

        // Button
        JButton calculateBtn = new JButton("Calculate");
        calculateBtn.addActionListener(this);
        add(calculateBtn);

        // Result area
        resultArea = new JTextArea(10, 30);
        resultArea.setEditable(false);
        add(new JScrollPane(resultArea));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double electricity = Double.parseDouble(electricityField.getText());
            double fuel = Double.parseDouble(fuelField.getText());
            double waste = Double.parseDouble(wasteField.getText());

            double electricityEmissions = electricity * ELECTRICITY_FACTOR;
            double fuelEmissions = fuel * FUEL_FACTOR;
            double wasteEmissions = waste * 4 * WASTE_FACTOR;

            double total = electricityEmissions + fuelEmissions + wasteEmissions;

            String feedback;
            if (total < 200) {
                feedback = "🌱 Low carbon footprint. Great job!";
            } else if (total < 500) {
                feedback = "⚖️ Moderate footprint. Try reducing energy use.";
            } else {
                feedback = "⚠️ High carbon footprint. Take action!";
            }

            resultArea.setText(
                "---- Carbon Report ----\n" +
                "Electricity: " + electricityEmissions + " kg CO2\n" +
                "Transport: " + fuelEmissions + " kg CO2\n" +
                "Waste: " + wasteEmissions + " kg CO2\n\n" +
                "TOTAL: " + total + " kg CO2\n\n" +
                feedback
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers only!");
        }
    }

    public static void main(String[] args) {
        new EcoTrackGUI().setVisible(true);
    }
}