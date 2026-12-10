package OOP;

import java.util.Scanner;

public class UserDefinedDatatype {
    public static class Student{
        String name;
        int rno;
        double sgpa;
    }
    static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();
        s1.name = "shivam";
        s1.rno = 45;
        s1.sgpa = 8.5;

        Student s2 = new Student();
        s2.name = "anu";
        s2.rno = sc.nextInt();
        s2.sgpa = 6.5;

        Student s3 = new Student();
        s3.name = "vedu";
        s3.rno = 55;
        s3.sgpa = 7.5;

        System.out.println(s1.name+" "+ s1.rno+" "+ s1.sgpa);
        System.out.println(s2.rno);

    }
}
