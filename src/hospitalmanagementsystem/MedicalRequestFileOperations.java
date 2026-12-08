package hospitalmanagementsystem;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class MedicalRequestFileOperations {
    private static final String FILE_NAME = "medicalrequests.txt";

    public static boolean addMedicalRequest(MedicalRequest request) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(request.toString());
            writer.newLine();
            return true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error adding medical request.",
                    "File Error", JOptionPane.PLAIN_MESSAGE);
            return false;
        }
    }

    public static ArrayList<MedicalRequest> getRequestsByDoctorId(String doctorId) {
        ArrayList<MedicalRequest> requests = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return requests;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                MedicalRequest request = createRequestFromLine(line);
                if (request != null && request.getDoctorId().equals(doctorId)) {
                    requests.add(request);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading medical requests.",
                    "File Error", JOptionPane.PLAIN_MESSAGE);
        }
        return requests;
    }

    public static String generateRequestId() {
        return "MRQ" + System.currentTimeMillis();
    }

    private static MedicalRequest createRequestFromLine(String line) {
        String[] data = line.split("\\|", -1);
        if (data.length < 9) {
            return null;
        }
        return new MedicalRequest(data[0], data[1], data[2], data[3], data[4],
                data[5], data[6], data[7], data[8]);
    }
}
