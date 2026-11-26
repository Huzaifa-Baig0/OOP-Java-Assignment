package Week06.PatientDemo;

import java.util.Objects;

public class Patient {
    private String firstName;
    private String lastName;
    private int healthCardNumber;

    public Patient(){
        this.firstName = "Unknown";
        this.lastName = "Unknown";
        this.healthCardNumber = -1;
    }

    public Patient(String firstName, String lastName, int healthCardNumber){
        this.firstName = firstName;
        this.lastName = lastName;
        this.healthCardNumber = healthCardNumber;
    }

    @Override 
    public boolean equals(Object obj){
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Patient)) {
            return false;
        }
        Patient other = (Patient) obj;
        return Objects.equals(this.firstName, other.firstName) && 
               Objects.equals(this.lastName, other.lastName) && 
               this.healthCardNumber == other.healthCardNumber;
    }

    @Override 
    public int hashCode(){
        return Objects.hash(this.firstName, this.lastName, this.healthCardNumber);
    }

}
