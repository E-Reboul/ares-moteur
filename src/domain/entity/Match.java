package domain.entity;

public class Match {
    private Robot r1;
    private Robot r2;
    private int energyMax;
    private int tour;

    Match(Robot r1, Robot r2, int energyMax, int tour){
        this.energyMax = 100;
        this.tour = 1;
        //int id, int x, int y, Color color, int hp, int energy, double vision, double range, Cargo cargo, int energyMax)
        this.r1 = r1;
        this.r2 = r2;
        
    }

    public int getTour(){
        return this.tour;
    }

    public void endTour(){ 
        r1.recoverEnergy(5);
        r2.recoverEnergy(5);
        tour++;
    }


}