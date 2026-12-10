package OOP;

 class Students{
    String name;
    int rno;
    private double cgpa = 7.5;

    private void print(){
        System.out.println(name+" "+rno+" "+cgpa);
    }
    void p(){
        print();
    }

}

public class PrivateKeyword {
    static void main(String[] args) {

        Students s1 = new Students();
        s1.name = "shiv";
        s1.rno = 67;
//        s1.cgpa;
//        s1.print();
        s1.p();
    }
}
