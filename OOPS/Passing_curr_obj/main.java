package Passing_curr_obj;

class Person extends Object{
     
      void greet(Person person){
        System.out.println("Hello, " + person);
       }


      void introduce(){
        greet(this);
       }

       
       @Override
       public String toString() {
           // TODO Auto-generated method stub
           return "I am a person";
       }

}

public class main {
    public static void main(String[] args) {
        Person p = new Person();
        p.introduce();
    }
}

