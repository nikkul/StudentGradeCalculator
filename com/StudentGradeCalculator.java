package com;

import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        String studentNames;
        double studentMarks;
        System.out.println("Enter how many student for which the data is needed to needed to be stored");
        int num=scanner.nextInt();
        String[] studentNameArray=new String[num];
        double[] studentMarksArray=new double[num];
        for(int i=0;i<num;i++){
            System.out.println("\n Enter the name of the Student ");
            studentNameArray[i]=scanner.next();
            System.out.println("\n Enter the marks of the Students out of 100 ");
            studentMarksArray[i]=scanner.nextDouble();

        }

        System.out.println("\n --------- Student Report -------------");
        for(int i=0;i<num;i++){
            String grade;
            if (studentMarksArray[i] > 90){
                grade="A+";
            }
            else if(studentMarksArray[i]<90 && studentMarksArray[i]>60){
                grade="B";
            }
            else if (studentMarksArray[i]<60){
                grade="C";
            }
            else {
                grade="fail";
            }
            System.out.println("Student  "+studentNameArray[i] +"  Got  "+grade);
        }
    }
}
