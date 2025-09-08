package Copy_constructor;

class Movie {
    String title;
     int duration;

    Movie(String title, int duration){
       this.title = title;
       this.duration = duration;
    }

    Movie(Movie original){
        this.title = original.title;
        this.duration = original.duration;
    }

    public void displayDetails() {
        System.out.println("Title: " + title + ", Duration: " + duration + " mins");
      }
    
}


public class main {

    public static void main(String[] args) {
        Movie original =new Movie("a",90);
        Movie copy = new Movie(original);
        original.displayDetails();
        copy.displayDetails();
    }
    
}
