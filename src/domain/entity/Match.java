package domain.entity;

import java.util.Map;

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

    public void endTurn(Map<Integer, Move> moves) {
        if (isFinished()) {
            return;
        }

        for (Team team : teams) {
            for (Robot robot : team.getRobots()) {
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

}
