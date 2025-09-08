package Constructor_chaning;

class Person{

    private String name;
    private int age;

    Person(String name){
        this(name,20);
    }

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    void display() {

        System.out.println("Name: " + name + ", Age: " + age);
    }


}


public class main {
    public static void main(String[] args) {
        Person p =new Person("NRK");
        p.display();
    }
}
