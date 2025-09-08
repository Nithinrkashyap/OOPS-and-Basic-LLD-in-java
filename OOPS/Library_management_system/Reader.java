package Library_management_system;

class Reader {
    String name;
    EBook Which_Book_read_reader;
    Reader(String name, EBook book){
        this.name = name;
        this.Which_Book_read_reader =book;
    }

    public void readBook(Book book){
      System.out.println(this.name+" is reading a book");
      book.read();
    }

    

}
