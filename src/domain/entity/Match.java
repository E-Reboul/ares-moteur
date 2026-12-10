package domain.entity;

import java.util.Map;
import java.util.Set;

public class Match {
    private int moveEnergyCost;
    private int energyRecoveryAmount;
    private int maxTurns;

    private int turn;
    private final Team[] teams;

    Match(Team[] teams, int maxTurns){
        this.teams = teams;
        this.turn = 0;
        this.maxTurns = maxTurns;
        this.moveEnergyCost = 10;
        this.energyRecoveryAmount = 5;
    }

    public int getTurn(){
        return turn;
    }

    public boolean isFinished(){
        return turn >= maxTurns;
    }

    public void endTurn(Map<Integer, Move> moves, Set<Integer> deposits) {
        if (isFinished()) {
            return;
        }

        for (Team team : teams) {
            for (Robot robot : team.getRobots()) {
                if (deposits.contains(robot.getId())) {
                    if (!moves.containsKey(robot.getId())) {
                        robot.deposit(team);
                    }
                    continue;
                }
                Move move = moves.get(robot.getId());
                if (move == null || !robot.canMove(move.getDistance())) continue;
                if (!robot.spendEnergy(moveEnergyCost)) continue;
                robot.setDirection(move.getDirection());
                robot.move(move.getDistance());
            }
        }

        for (Team team : teams) {
            for (Robot robot : team.getRobots()) {
                if (!robot.isDestroyed()) {
                    robot.recoverEnergy(energyRecoveryAmount);
                }
            }
        }
        turn++;
    }

    public void getWinner(){
        
    }
}
