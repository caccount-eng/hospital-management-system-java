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
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AppointmentFileOperations {
    private static final String FILE_NAME = "appointments.txt";
    private static final String TEMP_FILE_NAME = "appointments_temp.txt";

    // Checks whether the file already ends with a new line. If the file was
    // created by hand (or by an older version of the program) without a
    // blank line at the end, the very next record we append would get
    // joined onto the last line instead of starting its own line. This
    // method reads through the file once and remembers the last character.
    private static boolean fileNeedsNewLineBeforeAppend() {
        File file = new File(FILE_NAME);

        if (!file.exists() || file.length() == 0) {
            return false; // nothing written yet, nothing to fix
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

    // Adds one new appointment as a new line at the end of the file.
    public static boolean addAppointment(Appointment appointment) {
        try {
            if (fileNeedsNewLineBeforeAppend()) {
                FileWriter fixWriter = new FileWriter(FILE_NAME, true);
                fixWriter.write(System.lineSeparator());
                fixWriter.close();
            }

            FileWriter fileWriter = new FileWriter(FILE_NAME, true); // true = append
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write(appointment.toString());
            bufferedWriter.newLine();

            bufferedWriter.close();
            fileWriter.close();
            return true;

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error adding appointment.", "File Error", JOptionPane.PLAIN_MESSAGE);
            return false;
        }
    }

    // Reads every appointment from the text file into an ArrayList.
    public static ArrayList<Appointment> getAllAppointments() {
        ArrayList<Appointment> appointments = new ArrayList<>();

        try {
            FileReader fileReader = new FileReader(FILE_NAME);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if (!line.isEmpty()) {
                    Appointment a = createAppointmentFromLine(line);
                    if (a != null) {
                        appointments.add(a);
                    }
                }
            }

            bufferedReader.close();
            fileReader.close();

        } catch (FileNotFoundException e) {
            // File doesn't exist yet (first time running the program) -
            // just return the empty list, no need to show an error.
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error reading appointments.txt.", "File Error", JOptionPane.PLAIN_MESSAGE);
        }

        return appointments;
    }

    // Returns only the appointments belonging to one patient.
    // This is what ManageAppointments.java will use, so a patient only
    // ever sees their own appointments, never anyone else's.
    public static ArrayList<Appointment> getAppointmentsByPatientId(String patientId) {
        ArrayList<Appointment> all = getAllAppointments();
        ArrayList<Appointment> result = new ArrayList<>();

        for (Appointment a : all) {
            if (a.getPatientId().equals(patientId)) {
                result.add(a);
            }
        }
        return result;
    }

    // Finds ONE appointment using its ID.
    public static Appointment getAppointmentById(String appointmentId) {
        ArrayList<Appointment> all = getAllAppointments();

        for (Appointment a : all) {
            if (a.getAppointmentId().equals(appointmentId)) {
                return a;
            }
        }
        return null;
    }

    // Replaces an existing appointment record with an updated version.
    // Used after reschedule() or cancel() is called on an Appointment object.
    // How it works: copy every line into a temp file, but swap out the
    // one line that matches the ID with the new (updated) data - then
    // rename the temp file so it replaces the original.
    public static boolean updateAppointment(String appointmentId, Appointment updated) {
        try {
            File originalFile = new File(FILE_NAME);
            File tempFile = new File(TEMP_FILE_NAME);

            BufferedReader bufferedReader = new BufferedReader(new FileReader(originalFile));
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(tempFile));

            String line;
            boolean found = false;

            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split("\\|");

                if (data.length > 0 && data[0].equals(appointmentId)) {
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
                JOptionPane.showMessageDialog(null,
                        "Appointment ID not found!", "Update Error", JOptionPane.PLAIN_MESSAGE);
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error updating appointment.", "File Error", JOptionPane.PLAIN_MESSAGE);
        }

        return false;
    }

    // Creates a simple unique ID for a new appointment,
    // e.g. "AP1736412345678" (AP + current time in milliseconds).
    public static String generateAppointmentId() {
        return "AP" + System.currentTimeMillis();
    }

    // Converts one line of text ("field|field|field...") back into
    // an Appointment object. Used internally by this class only.
    private static Appointment createAppointmentFromLine(String line) {
        String[] data = line.split("\\|");
        if (data.length < 6) {
            return null;
        }
        try {
            LocalDate date = LocalDate.parse(data[3].trim());
            // Support the old status format too.
            Appointment.AppointmentStatus status = Appointment.AppointmentStatus.valueOf(
                    data[5].trim().toUpperCase(Locale.ROOT));
            return new Appointment(data[0], data[1], data[2], date, data[4], status);
        } catch (DateTimeParseException | IllegalArgumentException e) {
            System.out.println("Invalid date or status for appointment " + data[0] + ": " + e.getMessage());
            return null;
        }
    }

}