public class Main {
    public static void main(String[] args) throws InterruptedException {
            final int ROACH_COUNT = 15;
            final int LAPS_TO_WIN = 10;

        System.out.println("======START!!!====== (bugs expected)");
        Thread[] threads = new Thread[ROACH_COUNT];
        for ( int i=0; i<ROACH_COUNT; i++){
            String name = "Roach-" + (i+1);
            threads[i] = new Thread(new RoachRace(name, LAPS_TO_WIN), name);
            threads[i].start();
        }
        for (Thread t: threads) t.join();
        System.out.println("\nFinal!!! WINNER" + RoachRace.winner);
        System.out.println("raceOver " + RoachRace.raceOver);
        System.out.println("FINISH");
    }
}