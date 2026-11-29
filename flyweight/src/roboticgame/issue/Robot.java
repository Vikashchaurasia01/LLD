
// Robot class - Used to create Humanoid and Robotic Dog robots

public class Robot {
    // extrinsic data
    int xCoordinate;
    int yCoordinate;

    // intrinsic data
    String type;
    Sprites body;

    Robot(int xCoordinate, int yCoordinate, String type, Sprites body) {
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
        this.type = type;
        this.body = body;
    }

    // getters and setters
}
