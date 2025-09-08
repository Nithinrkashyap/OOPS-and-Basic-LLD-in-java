class Test<T>{
      T obj;
      Test(T obj){
        this.obj = obj;
      }

      public T  getObject(){
         return obj;
      }
}

public class generic_methds {
     public static void main(String[] args) {
        
        Test<Integer> iobj = new Test<Integer>(15);
        System.out.println(iobj.getObject());
        Test<String> sobj = new Test<String>("string is ...");
        System.out.println(sobj.getObject());
        // iobj = sobj;
     }
}
