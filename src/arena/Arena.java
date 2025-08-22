package arena;

import roboTanque.RoboTanque;
import roboTanque.CoresRGB;

public class Arena {
    public static void main(String[] args) {
        RoboTanque robo1 = new RoboTanque(0,0,CoresRGB.GREEN,CoresRGB.RED);
    robo1.moveNorte();
    robo1.moveNorte();
    robo1.moveLeste();
        System.out.println(robo1);
        robo1.atirar();
        robo1.atirar(1);

    }
}