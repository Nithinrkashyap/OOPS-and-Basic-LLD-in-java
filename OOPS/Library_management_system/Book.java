package Library_management_system;

//Book is written by an author
//Book has-a author
class Book implements Readable {
    String title;
    Author author;
    Book(String title, Author author){
        this.title = title;
        this.author =author;
    }
    
    @Override
    public void read(){
       System.out.println("of title "+this.title);
    }
}
