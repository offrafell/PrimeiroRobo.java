import robocode.*;
import java.awt.Color;

public class PrimeiroRobo extends Robot {
  
  public void run() {
    setColors(Color.red, Color.blue, Color.green);
    
    while (true) {
      ahead(100);
      turnGunRight(360);
      turnRight(90);
      back(100);
      turnGunRight(360);
      turnLeft(90);
    }
  }

  public void onScannedRobot(ScannedRobotEvent e) {
    double potencia = Math.min(400 / e.getDistance(), 3);
    fire(potencia);
  }

  public void onHitByBullet(HitByBulletEvent e) {
    turnRight(90 - e.getBearing());
    ahead(100);
  }

  public void onHitWall(HitWallEvent e) {
    turnRight(180);
    ahead(100);
  }

  public void onHitRobot(HitRobotEvent e) {
    if (e.getBearing() > -90 && e.getBearing() < 90) {
      back(100);
    } else {
      ahead(100);
    }
    fire(3);
  }
}
