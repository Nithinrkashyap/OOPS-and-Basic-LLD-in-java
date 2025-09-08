class test {

     static <T> void genericDisplay(T val){
        System.out.println(val.getClass().getName()+"="+val);
      }
      public static void main(String[] args) {
        //   test t = new test();
        //   t.genericDisplay(11);
        //   t.genericDisplay(111.222);
        //   t.genericDisplay("hi ,,,..");
        genericDisplay(11);
        genericDisplay("generic display");
      }
}