package Side_side_association;

//Person has-a Car
class Car{
     private String model;
     Car(String model){
        this.model = model;
     }

     void drive(){
       System.out.print("Driving "+this.model);
     }

}

class Person{
    private String name;
    private Car car;
    
    Person(String name, Car car){
        this.name = name;
        this.car = car;
    }
    void goForDrive(){
       System.out.print("Person of name :"+ this.name+" is ");
       car.drive();
    }
    

}

public class Association {
    public static void main(String[] args) {
        
        Car hyndai = new Car("HYNDAI");
        Person Nithin = new Person("Nithin", hyndai);
        Nithin.goForDrive();
    }
}
