/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author csy12
 */
import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class UserFileOperations {
    private static final String FILE_NAME = "users.txt";
    private static final String TEMP_FILE_NAME = "users_temp.txt";

    public static boolean addUser(User user) {
        try {
            // A pasted file may not end with a new line.
            // Check before appending so two users cannot join together.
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

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
                if (lastCharacter != -1 && lastCharacter != '\n' && lastCharacter != '\r') {
                    writer.newLine();
                }
                writer.write(user.toString());
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error adding user: " + e.getMessage(),
                "File Error", JOptionPane.PLAIN_MESSAGE);
            return false;
        }
    }

    public static ArrayList<User> getAllUsers() {
        ArrayList<User> users = new ArrayList<>();
        try {
            File file = new File(FILE_NAME);
            FileReader fileReader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    User user = createUserFromData(line);
                    if (user != null) {
                        users.add(user);
                    }
                }
            }

            bufferedReader.close();
            fileReader.close();
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "users.txt file not found!",
                "File Error", JOptionPane.PLAIN_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading users.txt: " + e.getMessage(),
                "File Error", JOptionPane.PLAIN_MESSAGE);
        }
        return users;
    }

    public static User getUserById(String userId) {
        try {
            File file = new File(FILE_NAME);
            FileReader fileReader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length > 0 && data[0].equals(userId)) {
                    User user = createUserFromData(line);
                    bufferedReader.close();
                    fileReader.close();
                    return user;
                }
            }

            bufferedReader.close();
            fileReader.close();
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "users.txt file not found!",
                "File Error", JOptionPane.PLAIN_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading users.txt: " + e.getMessage(),
                "File Error", JOptionPane.PLAIN_MESSAGE);
        }
        return null;
    }

    public static boolean userExists(String userId) {
        try {
            File file = new File(FILE_NAME);
            FileReader fileReader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length > 0 && data[0].equals(userId)) {
                    bufferedReader.close();
                    fileReader.close();
                    return true;
                }
            }

            bufferedReader.close();
            fileReader.close();
        } catch (IOException e) {
            System.out.println("Error checking user existence: " + e.getMessage());
        }
        return false;
    }

    public static boolean updateUser(String userId, User updatedUser) {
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
                if (data.length > 0 && data[0].equals(userId)) {
                    bufferedWriter.write(updatedUser.toString() + "\n");
                    found = true;
                } else {
                    bufferedWriter.write(line + "\n");
                }
            }

            bufferedReader.close();
            fileReader.close();
            bufferedWriter.close();
            fileWriter.close();

            if (found) {
                if (originalFile.delete()) {
                    if (tempFile.renameTo(originalFile)) {
                        return true;
                    } else {
                        JOptionPane.showMessageDialog(null, "Error renaming temporary file!",
                            "File Error", JOptionPane.PLAIN_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Error deleting original file!",
                        "File Error", JOptionPane.PLAIN_MESSAGE);
                }
            } else {
                tempFile.delete();
                JOptionPane.showMessageDialog(null, "User ID not found!",
                    "Update Error", JOptionPane.PLAIN_MESSAGE);
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "users.txt file not found!",
                "File Error", JOptionPane.PLAIN_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error updating user: " + e.getMessage(),
                "File Error", JOptionPane.PLAIN_MESSAGE);
        }
        return false;
    }

    public static boolean deleteUser(String userId) {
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
                if (data.length > 0 && data[0].equals(userId)) {
                    found = true;
                } else {
                    bufferedWriter.write(line + "\n");
                }
            }

            bufferedReader.close();
            fileReader.close();
            bufferedWriter.close();
            fileWriter.close();

            if (found) {
                if (originalFile.delete()) {
                    if (tempFile.renameTo(originalFile)) {
                        return true;
                    } else {
                        JOptionPane.showMessageDialog(null, "Error renaming temporary file!",
                            "File Error", JOptionPane.PLAIN_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Error deleting original file!",
                        "File Error", JOptionPane.PLAIN_MESSAGE);
                }
            } else {
                tempFile.delete();
                JOptionPane.showMessageDialog(null, "User ID not found!",
                    "Delete Error", JOptionPane.PLAIN_MESSAGE);
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "users.txt file not found!",
                "File Error", JOptionPane.PLAIN_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error deleting user: " + e.getMessage(),
                "File Error", JOptionPane.PLAIN_MESSAGE);
        }
        return false;
    }

    private static User createUserFromData(String line) {
        String[] data = line.split("\\|");
        if (data.length == 0) {
            return null;
        }

        String userId = data[0];
        String userType = userId.substring(0, 1);

        try {
            if (userType.equals("P")) {
                // Patient
                if (data.length >= 15) {
                    return new Patient(
                        data[0], data[1], data[2], data[3], data[4], data[5], data[6], data[7],
                        data[8], data[9], data[10], data[11], data[12], data[13], data[14]
                    );
                }
            } else if (userType.equals("D")) {
                // Doctor
                if (data.length >= 15) {
                    return new Doctor(
                        data[0], data[1], data[2], data[3], data[4], data[5], data[6], data[7],
                        data[8], data[9], data[10], data[11],
                        Integer.parseInt(data[12]), Double.parseDouble(data[13]),
                        Boolean.parseBoolean(data[14])
                    );
                }
            } else if (userType.equals("A")) {
                // AdministrativeStaff
                if (data.length >= 14) {
                    return new AdministrativeStaff(
                        data[0], data[1], data[2], data[3], data[4], data[5], data[6], data[7],
                        data[8], data[9], data[10], data[11], data[12],
                        Double.parseDouble(data[13])
                    );
                }
            } else if (userType.equals("M")) {
                // MedicalManager
                if (data.length >= 14) {
                    return new MedicalManager(
                        data[0], data[1], data[2], data[3], data[4], data[5], data[6], data[7],
                        data[8], data[9], data[10], data[11],
                        Integer.parseInt(data[12]), data[13]
                    );
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Error parsing user data: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid user data for " + userId + ": " + e.getMessage());
        }

        return null;
    }
}
