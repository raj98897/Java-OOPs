public class StudentClass {
    // data type creation 
    public static class Student{  // class are blueprints
        String name;
        int rno;
        double percent;
    }
    public static class Car{
        String name;
        String type;
        int price;
    }
    public static void main(String[] args) {
        Student x = new Student(); // object creation
        x.name = "Raaz";
        x.rno = 43;
        x.percent = 92.5;

        Student y = new Student(); // object creation -> objects are real life entities
        y.name = "Lily";
        y.rno = 43;
        y.percent = 92.5;

        Car c1 = new Car();
        c1.name = "Alto";
        c1.type = "Hatchback";
        c1.price = 400000;


        System.out.println("Name"+" "+"Rollno"+" "+"Percentage");
        System.out.println(x.name + " " + x.rno + " " + x.percent);
        System.out.println(y.name + " " + y.rno + " " + y.percent);
        System.out.println(c1.name + " " + c1.type + " " + c1.price);
    }
}
