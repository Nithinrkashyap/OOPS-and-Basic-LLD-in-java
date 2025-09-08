package Private_constructor;

//for a singleton pattern
//always use private constructor
//use static variables inside static method

class Singleton{
        

        //initially instance is null
        private static Singleton instance;
         //lets make the constructor private
        private  Singleton(){
            System.out.println("I am a singleton class");
        }

        //when u are calling Singleton.getInstance() method because Singleton class has only static method and attributes
         public static Singleton getInstance(){
            if(instance == null){
                instance = new Singleton();
            }
            return instance;
         }

}

public class main1 {
    public static void main(String[] args) {
        // Singleton s1 =new Singleton();
        // System.out.println(s1);
          Singleton s1 =Singleton.getInstance();
          Singleton s2 = Singleton.getInstance();
          System.out.println(s1 == s2);
    }
}
