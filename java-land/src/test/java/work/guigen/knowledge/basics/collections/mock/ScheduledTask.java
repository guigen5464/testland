package work.guigen.knowledge.basics.collections.mock;

import lombok.Data;

import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

@Data
public class ScheduledTask implements Delayed {
    private Long milliseconds;

    public ScheduledTask(Long milliseconds) {
        this.milliseconds = milliseconds;
    }

    @Override
    public long getDelay(TimeUnit unit) {
        return unit.convert(milliseconds - System.currentTimeMillis(), TimeUnit.NANOSECONDS);
    }

    public int compareTo(Delayed other) {
        if (other == this) { // compare zero ONLY if same object
            return 0;
        }
        if (other instanceof ScheduledTask) {
            ScheduledTask x = (ScheduledTask) other;
            long diff = milliseconds - x.getMilliseconds();
            if (diff < 0) {
                return -1;
            } else if (diff > 0) {
                return 1;
            } else if (milliseconds < x.getMilliseconds()) {
                return -1;
            } else {
                return 1;
            }
        }
        long d = (getDelay(TimeUnit.NANOSECONDS) -
                other.getDelay(TimeUnit.NANOSECONDS));
        return (d == 0) ? 0 : ((d < 0) ? -1 : 1);
    }

}
