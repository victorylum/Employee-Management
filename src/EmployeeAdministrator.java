
import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeAdministrator {

    public static void main(String[] args) {
        ArrayList<Employee> employees=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        Employee employee=new Employee();


     while(true) {
         System.out.println("Welcome to Luxury Bags Employee's Management System");
         System.out.println("1.Add Employee");
         System.out.println("2.Update Employee");
         System.out.println("3.Delete Employee");
         System.out.println("4.View Employees");
         System.out.println("5.Exit");
         System.out.println("Choose an option :");
         int choice = sc.nextInt();
         sc.nextLine();

         switch (choice ) {
             case 1:
                 System.out.println("Enter  FirstName:");
                 employee.name= sc.nextLine();
                 System.out.println("Enter  Gender (M/F) :");
                 employee.gender= sc.nextLine();
                 System.out.println("Enter  Nationality :");
                 employee.nationality= sc.nextLine();

                 System.out.println("Enter  Phone Number:");
                 employee.phoneNumber= sc.nextInt();
                 sc.nextLine();
                 System.out.println("Enter  Email Address:");
                 employee.email= sc.nextLine();

                 System.out.println("Enter  ID:");
                 employee.id= sc.nextInt();
                 sc.nextLine();
                 System.out.println("Enter  position :");
                 employee.position= sc.nextLine();
                 System.out.println("Enter  Employment Type :");
                 employee.employmentType= sc.nextLine();
                 System.out.println("Enter  Salary :");
                 employee.salary= sc.nextDouble();

                 sc.nextLine();

      employees.add(new Employee(employee.name, employee.gender, employee.nationality, employee.phoneNumber, employee.email, employee.id, employee.position, employee.employmentType, employee.salary));
                 System.out.println("Employee added successfully !");

        break;
             case 2:
                 System.out.println("Enter Employee ID to Update :");
                 sc.nextLine();
                 int updateId = sc.nextInt();
                 sc.nextLine();

                     if(employee.id== updateId){
                         sc.nextLine();
                         System.out.println("Enter New  FullName :");
                         employee.name= sc.nextLine();

                         System.out.println("Enter New Gender (M/F) :");
                         employee.gender= sc.nextLine();
                         System.out.println("Enter New Nationality :");
                         employee.nationality= sc.nextLine();

                         System.out.println("Enter new Phone Number :");
                         employee.phoneNumber= sc.nextInt();
                         sc.nextLine();
                         System.out.println("Enter  New Email Address :");
                         employee.email= sc.nextLine();

                         System.out.println("Enter New  ID :");
                         employee.id= sc.nextInt();
                         sc.nextLine();
                         System.out.println("Enter New  position :");
                         employee.position= sc.nextLine();
                         System.out.println("Enter New Employment Type :");
                         employee.employmentType= sc.nextLine();
                         System.out.println("Enter New Salary :");
                         employee.salary= sc.nextDouble();
                         sc.nextLine();
                         System.out.println("Employee Updated");


                     }else{

                             System.out.println("Employee not found");
                         }



                 sc.nextLine();
                 break;
             case 3:
                 System.out.println("Enter Employee Id To Delete");
                 int deleteId =sc.nextInt();
                 for(int i=0;i<employees.size();i++) {
                     if (employees.get(i).id == deleteId) {
                         employees.remove(i);
                         System.out.println("Employee Deleted ");
                     } else {
                         System.out.println("Employee Not Found");
                     }

                 }
                     sc.nextLine();
                     break;
                     case 4:
                         if(employees.isEmpty()){
                             System.out.print("No Employee Found");
                         }else {

                                 System.out.println(employees);


                         }
                         sc.nextLine();

                         break;
                     case 5:
                         System.out.println("EXITED");
                         return;


                 }
     }

    }
}