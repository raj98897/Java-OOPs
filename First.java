    public class First {
    public static void main(String[] args){
         Student s1 = new Student("Aryan", 21, "R.R. Institute of Modern Technology");

        System.out.println("Student Name: " + s1.getName());
        System.out.println("Student Age: " + s1.getAge());

        s1.display();

    }
    
    }
class Student {
    
    private String name;
    private int age;
    private String dept;


    public Student(String name, int age, String dept) {
        this.name = name;
        this.age = age;
        this.dept = dept;
    }

    public String getName() {
        return name;
    }


    public int getAge() {
        return age;
    }


    public void display() {
    
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("College: " + dept);
    }
}

