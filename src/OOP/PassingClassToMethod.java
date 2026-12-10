package OOP;

public class PassingClassToMethod {
    public static class Car{
        String name;
        int seats;
        int torque;
        String type;
        double length;

        void print(Car x){
            System.out.println(x.name+" "+x.type+" "+x.length+" "+x.torque+" "+x.seats);
        }
    }
    static void main(String[] args) {
        Car c = new Car();

        c.name = "Sonet";
        c.length = 3.95;
        c.seats = 5;
        c.torque = 178;
        c.type = "SUV";

        change(c);

        c.print(c);

    }
    public static void change(Car x){
        x.seats = 4;
    }
}
