package OOP;

import java.util.Scanner;

class Students{
    String name;
    int rno;
    private double cgpa;

    void setCgpa(double x){
        cgpa=x;
    }

    double getCgpa(){
        return cgpa;
    }


    private void print(){
        System.out.println(name+" "+rno+" "+cgpa);
    }
    void p(){
        print();
    }

}

public class PrivateKeyword {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Students s1 = new Students();
        s1.name = "shiv";
        s1.rno = 67;
//        s1.cgpa;
//        s1.print();
        s1.p();
        s1.setCgpa(7.5);
        System.out.println(s1.getCgpa());

        StringBuilder sb = new StringBuilder(sc.nextLine());

    }
}
