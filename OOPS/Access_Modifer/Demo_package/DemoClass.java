package Demo_package ;
import javax.xml.stream.FactoryConfigurationError;

// import UtilityClasses.ProtectedClass;
import UtilityClasses.DefaultClass;
public class DemoClass 
// extends ProtectedClass  
{
    public static void main(String[] args) {
        
    //*When we use ProtectedClass and access the display method we cannot access through object reference
    //~ If we want to access the protected display()  use subclass
        // DemoClass ProtC = new DemoClass();
        // ProtC.display();
        DefaultClass example = new DefaultClass();
        example.display();

    }
}