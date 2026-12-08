/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author Admin
 */
import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class BillingFileOperations {

    private static final String FILE_NAME = "billing.txt";
    private static final String TEMP_FILE_NAME = "billing_temp.txt";

    // Checks whether the file already ends with a new line, so a new record
    // never gets glued onto the last line in the file. billing.txt was fine
    // when this was checked, but this keeps it protected the same way as
    // the other file-operations classes.
    private static boolean fileNeedsNewLineBeforeAppend() {
        File file = new File(FILE_NAME);

        if (!file.exists() || file.length() == 0) {
            return false;
        }

        char lastChar = '\n';

        try {
            FileReader fileReader = new FileReader(file);
            int current;

            while ((current = fileReader.read()) != -1) {
                lastChar = (char) current;
            }

            fileReader.close();

        } catch (IOException e) {
            return false;
        }

        return lastChar != '\n';
    }

    public static boolean addBilling(Billing billing) {
        try {
            if (fileNeedsNewLineBeforeAppend()) {
                FileWriter fixWriter = new FileWriter(FILE_NAME, true);
                fixWriter.write(System.lineSeparator());
                fixWriter.close();
            }

            FileWriter fileWriter = new FileWriter(FILE_NAME, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write(billing.toString());
            bufferedWriter.newLine();

            bufferedWriter.close();
            fileWriter.close();
            return true;

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error adding billing record.", "File Error", JOptionPane.PLAIN_MESSAGE);
            return false;
        }
    }

    public static ArrayList<Billing> getAllBilling() {
        ArrayList<Billing> billingList = new ArrayList<>();

        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(FILE_NAME));

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if (!line.isEmpty()) {
                    Billing b = createBillingFromLine(line);
                    if (b != null) {
                        billingList.add(b);
                    }
                }
            }
            bufferedReader.close();

        } catch (FileNotFoundException e) {
            // No file yet - return empty list.
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error reading billing.txt.", "File Error", JOptionPane.PLAIN_MESSAGE);
        }

        return billingList;
    }

    // Used by MakePayment.java - only this patient's bills.
    public static ArrayList<Billing> getBillingByPatientId(String patientId) {
        ArrayList<Billing> all = getAllBilling();
        ArrayList<Billing> result = new ArrayList<>();

        for (Billing b : all) {
            if (b.getPatientId().equals(patientId)) {
                result.add(b);
            }
        }
        return result;
    }

    public static Billing getBillingById(String billingId) {
        for (Billing b : getAllBilling()) {
            if (b.getBillingId().equals(billingId)) {
                return b;
            }
        }
        return null;
    }

    // Used when the patient clicks "Pay" - writes the updated
    // paymentStatus ("Paid") back into billing.txt.
    public static boolean updateBilling(String billingId, Billing updated) {
        try {
            File originalFile = new File(FILE_NAME);
            File tempFile = new File(TEMP_FILE_NAME);

            BufferedReader bufferedReader = new BufferedReader(new FileReader(originalFile));
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(tempFile));

            String line;
            boolean found = false;

            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split("\\|");

                if (data.length > 0 && data[0].equals(billingId)) {
                    bufferedWriter.write(updated.toString());
                    bufferedWriter.newLine();
                    found = true;
                } else {
                    bufferedWriter.write(line);
                    bufferedWriter.newLine();
                }
            }

            bufferedReader.close();
            bufferedWriter.close();

            if (found) {
                originalFile.delete();
                tempFile.renameTo(originalFile);
                return true;
            } else {
                tempFile.delete();
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error updating billing record.", "File Error", JOptionPane.PLAIN_MESSAGE);
        }

        return false;
    }

    public static String generateBillingId() {
        return "BI" + System.currentTimeMillis();
    }

    private static Billing createBillingFromLine(String line) {
        String[] data = line.split("\\|");
        if (data.length < 5) {
            return null;
        }
        try {
            double amount = Double.parseDouble(data[3]);
            return new Billing(data[0], data[1], data[2], amount, data[4]);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}