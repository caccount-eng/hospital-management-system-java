/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author csy12
 */
public class FacilityFileOperations {

    private static final String FILE_NAME = "facilities.txt";
    private static final String TEMP_FILE_NAME = "facilities_temp.txt";

    //Add a new facility into the text file
    public static boolean addFacility(HospitalFacility facility) {
        try {
            // Keep the new record separate if the file has no final newline.
            File file = new File(FILE_NAME);
            int lastCharacter = -1;
            if (file.exists()) {
                try (FileReader reader = new FileReader(file)) {
                    int character;
                    while ((character = reader.read()) != -1) {
                        lastCharacter = character;
                    }
                }
            }
            FileWriter fileWriter = new FileWriter(FILE_NAME, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            if (lastCharacter != -1 && lastCharacter != '\n' && lastCharacter != '\r') {
                bufferedWriter.newLine();
            }
            bufferedWriter.write(facility.toFileString());
            bufferedWriter.newLine();

            bufferedWriter.close();
            fileWriter.close();

            return true;

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error adding facility.",
                    "File Error",
                    JOptionPane.PLAIN_MESSAGE);

            return false;
        }
    }
    // Read all facilities from the text file
    public static ArrayList<HospitalFacility> getAllFacilities() {
        ArrayList<HospitalFacility> facilities = new ArrayList<>();
        if (!new File(FILE_NAME).exists()) {
            return facilities;
        }
        // Store all facilities in an ArrayList
        try {
            FileReader fileReader = new FileReader(FILE_NAME);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line;

            while ((line = bufferedReader.readLine()) != null) {
                if (!line.isEmpty()) {
                    HospitalFacility facility = createFacilityFromData(line);

                    if (facility != null) {
                        facilities.add(facility);
                    }
                }
            }

            bufferedReader.close();
            fileReader.close();

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "facilities.txt file not found!",
                    "File Error",
                    JOptionPane.PLAIN_MESSAGE);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error reading facilities.txt.",
                    "File Error",
                    JOptionPane.PLAIN_MESSAGE);
        }

        return facilities;
    }
// Search and return a facility using its ID
    public static HospitalFacility getFacilityById(String facilityId) {
        try {
            FileReader fileReader = new FileReader(FILE_NAME);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line;
            // Split the line into separate values
            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split("\\|");
                    // Check whether the facility ID matches
                if (data.length > 0 && data[0].equals(facilityId)) {
                    HospitalFacility facility = createFacilityFromData(line);
                    // Close the file
                    bufferedReader.close();
                    fileReader.close();

                    return facility;
                }
            }

            bufferedReader.close();
            fileReader.close();

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "facilities.txt file not found!",
                    "File Error",
                    JOptionPane.PLAIN_MESSAGE);
            // Show an error if facilities.txt cannot be found
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error reading facilities.txt.",
                    "File Error",
                    JOptionPane.PLAIN_MESSAGE);
        }

        return null;
    }
// Check if a facility ID already exists
    public static boolean facilityExists(String facilityId) {
        if (!new File(FILE_NAME).exists()) {
            return false;
        }
        try {
            FileReader fileReader = new FileReader(FILE_NAME);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line;
            // Read the facility record
            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split("\\|");

                if (data.length > 0 && data[0].equals(facilityId)) {
                    bufferedReader.close();
                    fileReader.close();

                    return true;
                }
            }

            bufferedReader.close();
            fileReader.close();
            // Show an error if the facility cannot be checked
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error checking facility.",
                    "File Error",
                    JOptionPane.PLAIN_MESSAGE);
        }

        return false;
    }
// Update an existing facility record
    public static boolean updateFacility(String facilityId,
            HospitalFacility updatedFacility) {
        // Create objects for the original and temporary files
        try {
            File originalFile = new File(FILE_NAME);
            File tempFile = new File(TEMP_FILE_NAME);
            // Open the original file for reading
            FileReader fileReader = new FileReader(originalFile);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            // Open the temporary file for writing
            FileWriter fileWriter = new FileWriter(tempFile);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            // Used to check whether the facility is found
            String line;
            boolean found = false;
            // Split the record into separate values
            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split("\\|");
                    // Replace the matching record with the updated facility
                if (data.length > 0 && data[0].equals(facilityId)) {
                    bufferedWriter.write(updatedFacility.toFileString());
                    bufferedWriter.newLine();
                    found = true;
                    // Copy all other records into the temporary file
                } else {
                    bufferedWriter.write(line);
                    bufferedWriter.newLine();
                }
            }

            bufferedReader.close();
            fileReader.close();
            bufferedWriter.close();
            fileWriter.close();
             // Replace the original file with the updated temporary file
            if (found) {
                return replaceFile(originalFile, tempFile);
                // Delete the temporary file if the ID is not found
            } else {
                tempFile.delete();

                JOptionPane.showMessageDialog(null,
                        "Facility ID not found!",
                        "Update Error",
                        JOptionPane.PLAIN_MESSAGE);
            }
            // Show a message if the facility ID cannot be found
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "facilities.txt file not found!",
                    "File Error",
                    JOptionPane.PLAIN_MESSAGE);
            // Show an error if the facility cannot be updated
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error updating facility: " + e.getMessage(),
                    "File Error",
                    JOptionPane.PLAIN_MESSAGE);
        }

        return false;
    }
    // Delete an existing facility record
    public static boolean deleteFacility(String facilityId) {
        try {
            File originalFile = new File(FILE_NAME);
            File tempFile = new File(TEMP_FILE_NAME);

            FileReader fileReader = new FileReader(originalFile);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            FileWriter fileWriter = new FileWriter(tempFile);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            String line;
            boolean found = false;

            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split("\\|");

                if (data.length > 0 && data[0].equals(facilityId)) {
                    found = true;

                } else {
                    bufferedWriter.write(line);
                    bufferedWriter.newLine();
                }
            }

            bufferedReader.close();
            fileReader.close();
            bufferedWriter.close();
            fileWriter.close();

            if (found) {
                return replaceFile(originalFile, tempFile);

            } else {
                tempFile.delete();

                JOptionPane.showMessageDialog(null,
                        "Facility ID not found!",
                        "Delete Error",
                        JOptionPane.PLAIN_MESSAGE);
            }

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "facilities.txt file not found!",
                    "File Error",
                    JOptionPane.PLAIN_MESSAGE);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error deleting facility: " + e.getMessage(),
                    "File Error",
                    JOptionPane.PLAIN_MESSAGE);
        }

        return false;
    }
    // Keep the original records until the temporary file is in place.
    private static boolean replaceFile(File originalFile, File tempFile)
        throws IOException {

    if (!originalFile.delete()) {
        throw new IOException("Cannot delete the original facilities file.");
    }

    if (!tempFile.renameTo(originalFile)) {
        throw new IOException("Cannot rename the temporary facilities file.");
    }

    return true;
}

    // Convert one line from facilities.txt into a facility object
    private static HospitalFacility createFacilityFromData(String line) {
        // Split the facility record using the pipe symbol
        String[] data = line.split("\\|", -1);
        // Return null if the line does not contain data
        if (data.length == 0) {
            return null;
        }
        // Get the facility ID to identify the facility type
        String facilityId = data[0];
        // Create an ImagingRoom object for IDs (IR No.)
        try {
            if (facilityId.startsWith("IR") && data.length >= 11) {
                return new ImagingRoom(
                        data[0],
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        Integer.parseInt(data[4]),
                        Boolean.parseBoolean(data[5]),
                        data[6],
                        data[7],
                        data[8],
                        data[9],
                        data[10]
                );
                // Create a ConsultationRoom object for IDs starting with CR
            } else if (facilityId.startsWith("CR") && data.length >= 10) {
                return new ConsultationRoom(
                        data[0],
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        Integer.parseInt(data[4]),
                        Boolean.parseBoolean(data[5]),
                        data[6],
                        data[7],
                        data[8],
                        data[9]
                );
                // Create a Ward object for IDs starting with W
            } else if (facilityId.startsWith("W") && data.length >= 11) {
                return new Ward(
                        data[0],
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        Integer.parseInt(data[4]),
                        Boolean.parseBoolean(data[5]),
                        data[6],
                        Integer.parseInt(data[7]),
                        data[8],
                        Integer.parseInt(data[9]),
                        data[10]
                );
                // Create a Laboratory object for IDs starting with L
            } else if (facilityId.startsWith("L") && data.length >= 11) {
                return new Laboratory(
                        data[0],
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        Integer.parseInt(data[4]),
                        Boolean.parseBoolean(data[5]),
                        data[6],
                        Integer.parseInt(data[7]),
                        data[8],
                        data[9],
                        data[10]
                );
            }
            // Show an error if a number in the record is invalid
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Invalid facility data.",
                    "Data Error",
                    JOptionPane.PLAIN_MESSAGE);
        }
        // Return null if the facility type or data is invalid
        return null;
    }
}
