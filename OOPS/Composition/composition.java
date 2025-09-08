package Composition;

class Room{
    String Room_name;
    
    Room(String Room_name){
      this.Room_name = Room_name;
    }
}

class House{

       Room livingRoom;
       Room DrawingRoom;
       Room Kitchen;
       
       House(){
        livingRoom = new Room("livingRoom");
        DrawingRoom = new Room("DrawingRoom");
        Kitchen = new Room("Kitchen");
       }

       void ShowHouse(){
        System.out.println("House consists of Rooms");
        System.out.println(livingRoom.Room_name);
        System.out.println(DrawingRoom.Room_name);
        System.out.println(Kitchen.Room_name);

       }


}

public class composition {
      public static void main(String[] args) {
          
        House house = new House();
        house.ShowHouse();
      }
}
