import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class RaceStateAtomic {
    public static final AtomicBoolean raceOver = new AtomicBoolean(false);
    public static final AtomicReference<String> winner = new AtomicReference<>(null);
}
