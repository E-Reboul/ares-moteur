package domain.entity;

public class Game {


    public static void main(String[] args){
        Robot r1 = new Robot(1, 1, 1, null, 100, 40, 5, 5, null, 100);
        Robot r2 = new Robot(2, 2, 2, null, 100, 98, 5, 5, null, 100);

        Team team1 = new Team(1, new Robot[] {r1}, null, null);
        Team team2 = new Team(2, new Robot[] {r2}, null, null);
        Match firstMatch = new Match(new Team[] {team1, team2}, 2);

        firstMatch.endTurn(java.util.Map.of(), java.util.Set.of());
        System.out.println("numéro du tour après endTurn : " + firstMatch.getTurn());
        System.out.println("énergie du robot 1 : "+r1.getEnergy());
        System.out.println("énergie du robot 2 : "+r2.getEnergy());
    }
}
