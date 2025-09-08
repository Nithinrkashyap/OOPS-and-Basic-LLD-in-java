package Inheritence;

class Animal{
     
    String Animal_name;
    Animal(){
        System.out.println("I am animal");
    }

    Animal(String anm_name){
        System.out.println("Paramaterized constructor for Animal"+anm_name);
    }

    public void eat(){
        System.out.println("Animal eats");
    }
}

class Dog extends Animal{
    String name;
    Dog(String name){
        super(name);
        this.name = name;
        System.out.println("I am dog");
    }
   //overide
    public void eat(){
       System.out.println(this.name +" is eating");
    }
    
    public void bark(){
        System.out.println("Dog barks");
    }
}



public class Inheritence_is_rel {
    
    public static void main(String[] args) {
        
        Animal anm =new Animal();
        Dog dog =new Dog("dog");
        dog.eat();
        dog.bark();
    }
}