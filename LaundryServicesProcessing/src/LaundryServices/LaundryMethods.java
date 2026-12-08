package LaundryServices;

import javax.swing.JButton;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class LaundryMethods {

    public static String searchTransaction(
            String id,
            LaundryServicesFrame.LaundryOrder[] records,
            int totalRecords) {

        for (int i = 0; i < totalRecords; i++) {

            if (records[i].transactionID.equalsIgnoreCase(id)) {

                LaundryServicesFrame.LaundryOrder order = records[i];

                return "TRANSACTION FOUND!\n\n"
                        + "Transaction ID: " + order.transactionID
                        + "\nCustomer Name: " + order.customerName
                        + "\nWeight: " + order.weight + " kg"
                        + "\nStatus: " + order.status;
            }
        }

        return "Transaction ID not found.";
    }

    // SORTING: Insertion Sort by weight (lightest to heaviest)
    public static LaundryServicesFrame.LaundryOrder[] sortByWeight(
            LaundryServicesFrame.LaundryOrder[] records,
            int totalRecords) {

        // Copy manually so the original records keep their order
        LaundryServicesFrame.LaundryOrder[] sorted =
                new LaundryServicesFrame.LaundryOrder[totalRecords];

        for (int i = 0; i < totalRecords; i++) {
            sorted[i] = records[i];
        }

        for (int i = 1; i < sorted.length; i++) {
            LaundryServicesFrame.LaundryOrder current = sorted[i];
            int j = i - 1;

            // Shift heavier orders to the right
            while (j >= 0 && sorted[j].weight > current.weight) {
                sorted[j + 1] = sorted[j];
                j--;
            }
            sorted[j + 1] = current;
        }
        return sorted;
    }

    public static void showSorted(LaundryServicesFrame frame) {

        if (frame.totalRecords == 0) {
            JOptionPane.showMessageDialog(frame, "No laundry orders to sort.");
            return;
        }

        String result = "ORDERS SORTED BY WEIGHT\n\n";

        for (LaundryServicesFrame.LaundryOrder order
                : sortByWeight(frame.records, frame.totalRecords)) {
            result += order.transactionID + " | " + order.customerName
                    + " | " + order.weight + " kg | " + order.status + "\n";
        }

        JTextArea area = new JTextArea(result, 15, 40);
        area.setEditable(false);
        JOptionPane.showMessageDialog(frame, new JScrollPane(area));
    }

    // LOG OUT: confirm, close this window, return to LogIn
    public static void logOut(LaundryServicesFrame frame) {

        int choice = JOptionPane.showConfirmDialog(
                frame, "Are you sure you want to log out?",
                "Log Out", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            frame.dispose();
            new LogIn().setVisible(true);
        }
    }

    // Adds the two new buttons at the top of the main window
    public static void addExtraButtons(LaundryServicesFrame frame) {

        JButton sortButton = new JButton("Sort by Weight");
        sortButton.addActionListener(e -> showSorted(frame));

        JButton logOutButton = new JButton("Log Out");
        logOutButton.addActionListener(e -> logOut(frame));

        JMenuBar bar = new JMenuBar();
        bar.add(sortButton);
        bar.add(javax.swing.Box.createHorizontalGlue());
        bar.add(logOutButton);

        frame.setJMenuBar(bar);
        frame.pack();
    }
}