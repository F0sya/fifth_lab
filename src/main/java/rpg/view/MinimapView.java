package rpg.view;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import rpg.model.EnemyDir.SkeletonWarrior;
import rpg.model.EnvironmentDir.DungeonRoom;
import rpg.model.EnvironmentDir.World;
import rpg.model.PlayerDir.Player;
import java.util.function.DoubleConsumer;

public class MinimapView extends Pane {
    private World world;
    private Player player;
    private DoubleConsumer onCameraXChanged;
    
    private final double mapWidth = 300.0;
    private final double mapHeight = 60.0;
    private final double worldWidth = 5000.0;
    private final double worldHeight = 600.0;
    
    private final double scaleX = mapWidth / worldWidth;
    private final double scaleY = mapHeight / worldHeight;

    public MinimapView(World world, Player player, DoubleConsumer onCameraXChanged) {
        this.world = world;
        this.player = player;
        this.onCameraXChanged = onCameraXChanged;

        setPrefSize(mapWidth, mapHeight);
        setMinSize(mapWidth, mapHeight);
        setMaxSize(mapWidth, mapHeight);
        setStyle("-fx-background-color: #1e1e1e; -fx-border-color: #444444; -fx-border-width: 2;");

        setOnMousePressed(this::handleMouse);
        setOnMouseDragged(this::handleMouse);
    }

    public void setWorld(World world) {
        this.world = world;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    private void handleMouse(MouseEvent event) {
        double mx = event.getX();
        if (mx < 0) mx = 0;
        if (mx > mapWidth) mx = mapWidth;
        double targetWorldX = mx / scaleX;
        double targetCameraX = targetWorldX - 400;
        onCameraXChanged.accept(targetCameraX);
    }

    public void update(double cameraX, double cameraY) {
        getChildren().clear();

        if (world == null || player == null) {
            return;
        }

        for (DungeonRoom room : world.getRooms()) {
            double rx = room.getX() * scaleX;
            double ry = room.getY() * scaleY;
            double rw = room.getWidth() * scaleX;
            double rh = room.getHeight() * scaleY;

            Rectangle r = new Rectangle(rx, ry, rw, rh);
            r.setFill(Color.web("#2c2c2c", 0.8));
            r.setStroke(Color.web("#555555"));
            r.setStrokeWidth(1);
            getChildren().add(r);

            String shortName = room.getName().length() > 3 ? room.getName().substring(0, 3) : room.getName();
            Text t = new Text(rx + 2, ry + 12, shortName);
            t.setFill(Color.GRAY);
            t.setFont(javafx.scene.text.Font.font("System", 8));
            getChildren().add(t);
        }

        for (SkeletonWarrior enemy : world.getAllEnemies()) {
            double ex = enemy.getX() * scaleX;
            double ey = enemy.getY() * scaleY;
            Circle c = new Circle(ex, ey, 2.5);
            if (enemy.isActive()) {
                c.setFill(Color.RED);
            } else {
                c.setFill(Color.ORANGE);
            }
            getChildren().add(c);
        }

        double px = player.getX() * scaleX;
        double py = player.getY() * scaleY;
        Circle p = new Circle(px, py, 3.5);
        p.setFill(Color.web("#1e88e5"));
        p.setStroke(Color.WHITE);
        p.setStrokeWidth(0.5);
        getChildren().add(p);

        double vx = cameraX * scaleX;
        double vy = cameraY * scaleY;
        double vw = 800 * scaleX;
        double vh = 600 * scaleY;

        Rectangle viewRect = new Rectangle(vx, vy, vw, vh);
        viewRect.setFill(Color.TRANSPARENT);
        viewRect.setStroke(Color.web("#e53935"));
        viewRect.setStrokeWidth(1.5);
        viewRect.getStrokeDashArray().addAll(4.0, 2.0);
        getChildren().add(viewRect);
    }
}
