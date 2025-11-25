class Engine {
    String type;
    Engine(String type){
        this.type = type;
    }
    void start(){
        System.out.println(type + " Ignited");
    }
}
class Car{
    String name;
    private Engine e;
    Car(String name){
        this.e= new Engine("V8");
        this.name = name;
    }
    void go(){
        e.start();
    }
}
public class CarEngine {
    public static void main(String[] args){
        Car c1 = new Car("BMW");
        c1.go();
    }    
}
