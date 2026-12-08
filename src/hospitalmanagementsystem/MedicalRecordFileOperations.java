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

public class MedicalRecordFileOperations {

    private static final String FILE_NAME = "medicalrecords.txt";
    private static final String TEMP_FILE_NAME = "medicalrecords_temp.txt";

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

    public static boolean addRecord(MedicalRecord record) {
        try {
            if (fileNeedsNewLineBeforeAppend()) {
                FileWriter fixWriter = new FileWriter(FILE_NAME, true);
                fixWriter.write(System.lineSeparator());
                fixWriter.close();
            }

            FileWriter fileWriter = new FileWriter(FILE_NAME, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write(record.toString());
            bufferedWriter.newLine();

            bufferedWriter.close();
            fileWriter.close();
            return true;

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error adding medical record.", "File Error", JOptionPane.PLAIN_MESSAGE);
            return false;
        }
    }

    public static ArrayList<MedicalRecord> getAllRecords() {
        ArrayList<MedicalRecord> records = new ArrayList<>();

        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(FILE_NAME));

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if (!line.isEmpty()) {
                    MedicalRecord r = createRecordFromLine(line);
                    if (r != null) {
                        records.add(r);
                    }
                }
            }
            bufferedReader.close();

        } catch (FileNotFoundException e) {
            // No file yet - return empty list.
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error reading medicalrecords.txt.", "File Error", JOptionPane.PLAIN_MESSAGE);
        }

        return records;
    }

    // Only the records belonging to ONE patient - used by ViewMedicalRecords.java.
    public static ArrayList<MedicalRecord> getRecordsByPatientId(String patientId) {
        ArrayList<MedicalRecord> all = getAllRecords();
        ArrayList<MedicalRecord> result = new ArrayList<>();

        for (MedicalRecord r : all) {
            if (r.getPatientId().equals(patientId)) {
                result.add(r);
            }
        }
        return result;
    }

    public static MedicalRecord getRecordById(String recordId) {
        for (MedicalRecord r : getAllRecords()) {
            if (r.getRecordId().equals(recordId)) {
                return r;
            }
        }
        return null;
    }

    public static boolean updateRecord(String recordId, MedicalRecord updated) {
        try {
            File originalFile = new File(FILE_NAME);
            File tempFile = new File(TEMP_FILE_NAME);

            BufferedReader bufferedReader = new BufferedReader(new FileReader(originalFile));
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(tempFile));

            String line;
            boolean found = false;

            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split("\\|");

                if (data.length > 0 && data[0].equals(recordId)) {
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
                    "Error updating medical record.", "File Error", JOptionPane.PLAIN_MESSAGE);
        }

        return false;
    }

    public static String generateRecordId() {
        return "MR" + System.currentTimeMillis();
    }

    private static MedicalRecord createRecordFromLine(String line) {
        String[] data = line.split("\\|");
        if (data.length < 6) {
            return null;
        }
        return new MedicalRecord(data[0], data[1], data[2], data[3], data[4], data[5]);
    }
}