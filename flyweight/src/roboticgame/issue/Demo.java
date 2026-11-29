package roboticgame.issue;

public class Demo {
    public static void main(String[] args) {
        int x = 0;
        int y = 0;

        // create 5 lakhs humanoid robots
        for(int i=0; i < 500000; i++) {
            Sprites humanoidSprite = new Sprites();
            Robot humanoidRobot = new Robot(x, y, "Humanoid", humanoidSprite);
        }

        // create 50 lakhs robotic dog robots
        for(int i=0; i < 5000000; i++) {
            Sprites roboticDogSprite = new Sprites();
            Robot roboticDogRobot = new Robot(x, y, "Robotic Dog", roboticDogSprite);
        }

        // A total of 10L robots created will result in 10L Sprite objects created
        // which will consume a lot of memory.
    }
}
