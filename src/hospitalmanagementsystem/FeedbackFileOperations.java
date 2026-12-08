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

public class FeedbackFileOperations {

    private static final String FILE_NAME = "feedback.txt";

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

    public static boolean addFeedback(Feedback feedback) {
        try {
            if (fileNeedsNewLineBeforeAppend()) {
                FileWriter fixWriter = new FileWriter(FILE_NAME, true);
                fixWriter.write(System.lineSeparator());
                fixWriter.close();
            }

            FileWriter fileWriter = new FileWriter(FILE_NAME, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write(feedback.toString());
            bufferedWriter.newLine();

            bufferedWriter.close();
            fileWriter.close();
            return true;

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error adding feedback.", "File Error", JOptionPane.PLAIN_MESSAGE);
            return false;
        }
    }

    public static ArrayList<Feedback> getAllFeedback() {
        ArrayList<Feedback> feedbackList = new ArrayList<>();

        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(FILE_NAME));

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if (!line.isEmpty()) {
                    Feedback f = createFeedbackFromLine(line);
                    if (f != null) {
                        feedbackList.add(f);
                    }
                }
            }
            bufferedReader.close();

        } catch (FileNotFoundException e) {
            // No file yet - return empty list.
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error reading feedback.txt.", "File Error", JOptionPane.PLAIN_MESSAGE);
        }

        return feedbackList;
    }

    public static ArrayList<Feedback> getFeedbackByPatientId(String patientId) {
        ArrayList<Feedback> all = getAllFeedback();
        ArrayList<Feedback> result = new ArrayList<>();

        for (Feedback f : all) {
            if (f.getPatientId().equals(patientId)) {
                result.add(f);
            }
        }
        return result;
    }

    // Useful for the Medical Manager / Admin reports later -
    // average rating for one doctor.
    public static ArrayList<Feedback> getFeedbackByDoctorId(String doctorId) {
        ArrayList<Feedback> all = getAllFeedback();
        ArrayList<Feedback> result = new ArrayList<>();

        for (Feedback f : all) {
            if (f.getDoctorId().equals(doctorId)) {
                result.add(f);
            }
        }
        return result;
    }

    public static String generateFeedbackId() {
        return "FB" + System.currentTimeMillis();
    }

    // Converts one line of text back into a Feedback object.
    // Supports two line formats so old data still loads correctly:
    //   - 5 fields (old):  feedbackId|patientId|doctorId|rating|comment
    //   - 6 fields (new):  feedbackId|patientId|doctorId|appointmentId|rating|comment
    private static Feedback createFeedbackFromLine(String line) {
        String[] data = line.split("\\|");

        if (data.length == 5) {
            try {
                int rating = Integer.parseInt(data[3]);
                // No appointmentId was stored in the old format, so leave it blank.
                return new Feedback(data[0], data[1], data[2], "", rating, data[4]);
            } catch (NumberFormatException e) {
                return null;
            }
        }

        if (data.length >= 6) {
            try {
                int rating = Integer.parseInt(data[4]);
                return new Feedback(data[0], data[1], data[2], data[3], rating, data[5]);
            } catch (NumberFormatException e) {
                return null;
            }
        }

        return null;
    }
}