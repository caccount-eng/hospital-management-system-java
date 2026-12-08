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

public class PrescriptionFileOperations {

    private static final String FILE_NAME = "prescriptions.txt";

    // Checks whether the file already ends with a new line, so a new record
    // never gets glued onto the last line in the file.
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

    public static boolean addPrescription(Prescription prescription) {
        try {
            if (fileNeedsNewLineBeforeAppend()) {
                FileWriter fixWriter = new FileWriter(FILE_NAME, true);
                fixWriter.write(System.lineSeparator());
                fixWriter.close();
            }

            FileWriter fileWriter = new FileWriter(FILE_NAME, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write(prescription.toString());
            bufferedWriter.newLine();

            bufferedWriter.close();
            fileWriter.close();
            return true;

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error adding prescription.", "File Error", JOptionPane.PLAIN_MESSAGE);
            return false;
        }
    }

    public static ArrayList<Prescription> getAllPrescriptions() {
        ArrayList<Prescription> prescriptions = new ArrayList<>();

        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(FILE_NAME));

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if (!line.isEmpty()) {
                    Prescription p = createPrescriptionFromLine(line);
                    if (p != null) {
                        prescriptions.add(p);
                    }
                }
            }
            bufferedReader.close();

        } catch (FileNotFoundException e) {
            // No file yet - return empty list.
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error reading prescriptions.txt.", "File Error", JOptionPane.PLAIN_MESSAGE);
        }

        return prescriptions;
    }

    // Used by ViewMedicalRecords.java - only this patient's prescriptions.
    public static ArrayList<Prescription> getPrescriptionsByPatientId(String patientId) {
        ArrayList<Prescription> all = getAllPrescriptions();
        ArrayList<Prescription> result = new ArrayList<>();

        for (Prescription p : all) {
            if (p.getPatientId().equals(patientId)) {
                result.add(p);
            }
        }
        return result;
    }

    // Used if you want to show only the prescriptions tied to ONE
    // specific medical record (e.g. when a doctor is viewing one visit).
    public static ArrayList<Prescription> getPrescriptionsByRecordId(String recordId) {
        ArrayList<Prescription> all = getAllPrescriptions();
        ArrayList<Prescription> result = new ArrayList<>();

        for (Prescription p : all) {
            if (p.getRecordId().equals(recordId)) {
                result.add(p);
            }
        }
        return result;
    }

    public static String generatePrescriptionId() {
        return "PR" + System.currentTimeMillis();
    }

    private static Prescription createPrescriptionFromLine(String line) {
        String[] data = line.split("\\|");
        if (data.length < 7) {
            return null;
        }
        return new Prescription(data[0], data[1], data[2], data[3], data[4], data[5], data[6]);
    }
}