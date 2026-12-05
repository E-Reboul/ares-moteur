package domain.entity;

public class Game {


    public static void main(String[] args){
        Robot r1 = new Robot(1, 1, 1, null, 100, 40, 5, 5, null, 100);
        Robot r2 = new Robot(2, 2, 2, null, 100, 98, 5, 5, null, 100);

        Match firstMatch= new Match(r1, r2, 100, 1);

        firstMatch.endTour();
        System.out.println("numéro du tour à la fin du match :"+firstMatch.getTour());
        System.out.println("énergie du robot 1 : "+r1.getEnergy());
        System.out.println("énergie du robot 2 : "+r2.getEnergy());
    }
}