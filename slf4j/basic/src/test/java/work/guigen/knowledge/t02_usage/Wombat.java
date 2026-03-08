package work.guigen.knowledge.t02_usage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 用法
 */
public class Wombat {

    final Logger logger = LoggerFactory.getLogger(Wombat.class);
    Integer t;
    Integer oldT;

    public void setTemperature(Integer temperature) {

        oldT = t;
        t = temperature;

        logger.debug("Temperature set to {}. Old value was {}.", t, oldT);

        if (temperature.intValue() > 50) {
            logger.info("Temperature has risen above 50 degrees.");
        }
    }

    public static void main(String[] args) {
        Wombat wombat = new Wombat();
        wombat.setTemperature(12);
        wombat.setTemperature(51);
    }


}