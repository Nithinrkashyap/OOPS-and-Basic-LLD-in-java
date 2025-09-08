//& It is a generic list like [1,1.1,"hi ...."]

class MyArraylist<T>{
      private Object[] elements;
      private int size;
      private int capacity;
      MyArraylist(){
        this.capacity =10;
        this.elements = new Object[capacity];
        this.size =0;

      }

       public void add(T val){
            
            if(size == this.elements.length)
               resize();
            elements[size]=val;
            size++;
        }  

       private void resize(){
           Object[] newElements = new Object[this.elements.length*2];
           System.arraycopy(this.elements,0, newElements,0,this.elements.length);
           this.elements = newElements;
       }

       public T get(int index){
           if(index >=this.size || index <0 ){
              throw new IndexOutOfBoundsException("Accessing the index in arraylist which is outof index");
           }

        return (T) elements[index];
       }



}


public class generic_list {
       public static void main(String[] args) {
        
        MyArraylist ArrayList =new MyArraylist();
        ArrayList.add(10);
        ArrayList.add("hello");
        String s1 = (String) ArrayList.get(0);
        String s2 = (String) ArrayList.get(1);
       }
}
