import java.io.Serializable;
import java.util.Scanner;

public class Employee implements Serializable {
    public   String name;

    public String gender;
    public String nationality;
    public int phoneNumber;
    public String email;
    public int id;
    public String position;
    public String  employmentType;
    public double salary;


    public Employee() {
    }

    public Employee(String name, String gender, String nationality,
                    int phoneNumber, String email, int id, String position,
                    String employmentType, double salary
                    ) {
        this.name = name;
        this.gender = gender;
        this.nationality = nationality;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.id = id;
        this.position = position;
        this.employmentType = employmentType;
        this.salary = salary;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }



    public String toString(){
        return" FirstName:  "+ name +  " ,Gender : " + gender + ", Nationality:  " + nationality + ", Phone Number:   " + phoneNumber + ", Email Address:  "
                +email+  " , Employee ID:  " + id + ", Employee's Position:   " + position +  ", Employment Type:  "
                + employmentType + ", Salary:   " + salary ;
    }




}


