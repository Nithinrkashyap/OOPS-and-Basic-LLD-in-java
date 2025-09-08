package Interface;
interface Payment{
    void pay();
}

class CreditCard implements Payment{

    public void pay(){
        System.out.println("Credit card ");
    }
}

class Cash implements Payment{
    public void pay(){
        System.out.println("Cash ");
    }
}
public class main {
     public static void main(String[] args) {
        Payment p1 = new CreditCard();
        Payment p2 = new Cash();
        p1.pay();
        p2.pay();
     }
}
