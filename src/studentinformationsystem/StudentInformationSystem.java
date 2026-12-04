
package studentinformationsystem;

/****************************************************************************
*Author: Mey A/P Lian
*Program Name: StudentProfile.java
*Description: To create a studentinformationsystem in git
*Date: 4 November 2026
*Modified Date: None
*Version: 1.0
****************************************************************************/

public class StudentInformationSystem {

    public static void main(String[] args) {
        //student information
        String studentName = "Mey Lian";
        String studentID = "S88902";
        
        //store two marks
        double mark1 = 85;
        double mark2 = 90;
        
        //calculate total mark
        double total = mark1 + mark2;
        
        //display student information
        System.out.println("Student Information System");
        System.out.println("---------------------------");
        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID: " + studentID);
        System.out.println("Mark 1 : " + mark1);
        System.out.println("Mark 2 : " + mark2);
        System.out.println("Total Mark: " + total);
        
        //display result message
        if (total >= 160){
            System.out.println("Result: Excellent");
        }else if (total >= 100){
            System.out.println("Result: Good");
        }else{
            System.out.println("Result: Needs Improvement");
        }
    }
    
}
