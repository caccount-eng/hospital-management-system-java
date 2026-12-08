/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author CLIVE
 */
public class ClinicalDepartment {
    private final String departmentId;
    private String departmentName, specialization, description;
    private boolean status;
    
    public ClinicalDepartment(String departmentId, String departmentName, String specialization, String description, boolean status){
        if (departmentId == null || departmentId.trim().isEmpty()){
            throw new IllegalArgumentException("Department ID cannot be empty"); 
        }
        
        this.departmentId = departmentId;
        setDepartmentName(departmentName);
        setSpecialization(specialization);
        setDescription(description);
        this.status = status;
    }
    
    public String getDepartmentName(){
        return departmentName;
    }
       
    public void setDepartmentName(String departmentName){
        if (departmentName == null || departmentName.trim().isEmpty()){
            throw new IllegalArgumentException("Department Name cannot be empty"); 
        }
        
        this.departmentName = departmentName;
    }
    
    public String getSpecialization(){
        return specialization;
    }
    
    public void setSpecialization(String specialization){
        if (specialization == null || specialization.trim().isEmpty()){
            throw new IllegalArgumentException("Specialization cannot be empty"); 
        }
        
        this.specialization = specialization;
    }
    
    public String getDescription(){
        return description;
    }
    
    public void setDescription(String description){
        if (description == null || description.trim().isEmpty()){
            throw new IllegalArgumentException("Description cannot be empty"); 
        }
        this.description = description;
    }    
    
    public boolean isStatus(){
        return status;
    }    
    
    public void setStatus(boolean status){
        this.status = status;
    }
        

    public String toFileString(){
    
        String statusText;

        if (status == true) {
            statusText = "Active";
        } else {
            statusText = "Inactive";
        }

        return departmentId + "|" + departmentName + "|" + specialization + "|" + description + "|" + statusText;
    
    }
    
    @Override
    public String toString(){
        return departmentId + " - " + departmentName;
    }
}
