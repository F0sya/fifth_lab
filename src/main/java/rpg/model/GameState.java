package rpg.model;

import java.io.Serializable;
import rpg.model.EnvironmentDir.World;
import rpg.model.PlayerDir.Player;

public class GameState implements Serializable {
    private static final long serialVersionUID = 1L;

    private World world;
    private Player player;
    private double cameraX;
    private double cameraY;
    private boolean isCameraLockedToPlayer;

    public GameState(World world, Player player, double cameraX, double cameraY, boolean isCameraLockedToPlayer) {
        this.world = world;
        this.player = player;
        this.cameraX = cameraX;
        this.cameraY = cameraY;
        this.isCameraLockedToPlayer = isCameraLockedToPlayer;
    }

    public World getWorld() {
        return world;
    }

    public Player getPlayer() {
        return player;
    }

    public double getCameraX() {
        return cameraX;
    }

    public double getCameraY() {
        return cameraY;
    }

    public boolean isCameraLockedToPlayer() {
        return isCameraLockedToPlayer;
    }
}
