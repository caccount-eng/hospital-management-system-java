# Hospital Management System (Java Swing)

A desktop hospital management system for a fictional medical centre, built with Java Swing in Apache NetBeans. It is a **group project** for my Object Oriented Development with Java module at APU. The system has four user types: Administrative Staff, Medical Managers, Doctors and Patients. All data is saved in text files.

## My contribution

I was the **Medical Manager**. I built these five screens:

- `MedicalManagerDashboard` (main screen for the Medical Manager)
- `ManageDoctorRoster` (manage the doctors under a manager)
- `ManageClinicalDepartment` (manage clinical departments)
- `ManageManagerProfile` (edit the manager's own profile)
- `ViewHospitalRecords` (view hospital records and reports)

The other roles (Administrative Staff, Doctor and Patient) were built by my groupmates. They are included here so the whole system runs.

## Technologies

- Java (Swing GUI)
- Apache NetBeans (Ant project)
- Text files for data storage

## How to run

1. Open **Apache NetBeans**.
2. Click **File > Open Project** and choose this folder (the one with `build.xml`).
3. The project is set to Java 26. If NetBeans shows an error, right-click the project, go to **Properties > Sources**, and set the source level to the JDK you have installed.
4. Right-click the project and choose **Clean and Build**, then **Run**.
5. Log in with the demo accounts in `users.txt`. The format is `ID|password|...`. For example, the Medical Manager is `M001` with password `manager123`.

All the people and records in the text files are fake demo data.

## Known limitations

- Passwords are saved as plain text.
- Data is kept in text files, not a database.

## Credits

Group project at Asia Pacific University (APU). Each member built one role:

- Administrative Staff: Chin Sie Yang
- Medical Manager: Clive Eng Yi Xun
- Doctor: Ye Jia Hao
- Patient: Choo Pin Khai
