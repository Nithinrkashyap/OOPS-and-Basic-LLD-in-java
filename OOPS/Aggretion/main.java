package Aggretion;
import java.util.ArrayList;
import java.util.List;

class Player{
      
      String name;
      Player(String name){
         this.name = name;
      }

      
}

class Team{
     
    String teamName;
    List<Player> players = new ArrayList<>();
    Team(String teamName){
       this.teamName = teamName;
    }
    void addPlayer(Player player){
        players.add(player);
    }

    void ShowTeam(){
        System.out.println("Team name is "+this.teamName+" has a players:");
        for(var player : this.players){
            System.out.println(player.name);
        }
    }

}


public class main {
    public static void main(String[] args) {
        
        Team RCB = new Team("RCB");
        Player Virat = new Player("Virat");
        Player ABD = new Player("ABD");
        Player Gayle = new Player("Gayle");


        RCB.addPlayer(Virat);
        RCB.addPlayer(ABD);
        RCB.addPlayer(Gayle);

        RCB.ShowTeam();
    }
}
