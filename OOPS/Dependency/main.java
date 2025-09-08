package Dependency;

class Printer{
      void print(String msg){
         System.out.println("The message "+msg+"in the document is printed");
      }
}


class Document{
    String content;
    
    Document(String content){
       this.content = content;
    }
    
    void  PrintDoc(Printer printer){
      printer.print(this.content);
    }



}


public class main {
    public static void main(String[] args) {
        
        Document d1= new Document("Hi .....");
        Printer printer = new Printer();
        d1.PrintDoc(printer);
    }
}
