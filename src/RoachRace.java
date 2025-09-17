import java.util.concurrent.ThreadLocalRandom;

public class RoachRace implements Runnable{
    public RoachRace(String name, int lapsToWin) {
        this.name = name;
        this.lapsToWin = lapsToWin;
    }

    private final String name;
    private final int lapsToWin;
    static boolean raceOver = false;
    static String winner = null;

    @Override
    public void run() {
        int lap=0;
        while (!RaceStateAtomic.raceOver.get()){
            lap++;
            System.out.printf("[%s] lap %d/%d%n", name, lap, lapsToWin);
            if( lap>= lapsToWin){
                if(RaceStateAtomic.raceOver.compareAndSet(false, true)){
                    System.out.printf("[%s] tries fix win... %n", name);
                    try {Thread.sleep(10);}catch (InterruptedException ignored){}
                    RaceStateAtomic.winner.set(name) ;
                    System.out.printf(">>>> [%s] - WINNER!!!! %n", name);
                } else {
                    System.out.printf("WINNER ALREADY EXISTS");
                }
            } try {
                Thread.sleep(ThreadLocalRandom.current().nextInt(80,180));
            }catch (InterruptedException ignored){}
            if (RaceStateAtomic.raceOver.get() && !name.equals(RaceStateAtomic.winner.get())){
                System.out.printf("---- [%s] - loser! (%s) - WINNER %n", name, RaceStateAtomic.winner.get());
            }

        }
    }
}
