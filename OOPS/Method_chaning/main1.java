package Method_chaning;

class Person{

    private String name;
    Person setName(String name){
      this.name = name;
      return this;
    }

    void display() {
        System.out.println("Name: " + this.name);
    }


}

public class main1 {
    public static void main(String[] args) {
        Person p = new Person();
        p.setName("NRK").display();
    }
}
