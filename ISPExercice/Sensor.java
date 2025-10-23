package ISPExercice;

import java.util.Random;

public class Sensor {
    public void register(IProximitySensitive door) {
        while(true) {
            if(isPersonClose()) {
                door.proximityCallback();
                break;
            }
        }
    }

    private boolean isPersonClose() {
        return new Random().nextBoolean();
    }
}
