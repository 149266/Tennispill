import java.util.Random;

public class Ball {

    private int slag = 0;
    private boolean ballHosSpiller1 = true;
    private boolean gameOver = false;

    private Random random = new Random();

    public synchronized boolean serveBall(boolean erSpiller1) throws InterruptedException {
        while(!gameOver && ballHosSpiller1 != erSpiller1){
            wait();
        }

        if( gameOver){
            return false;
        }

        if (random.nextInt(100) < 20) {
            System.out.println(Thread.currentThread().getName() + " misset ballen");
            gameOver = true;
            notifyAll();
            return false;
        }
        slag++;
        System.out.println(Thread.currentThread().getName() + " slo ballen. Slag nr; " + slag);
        ballHosSpiller1 = !ballHosSpiller1;
        notify();

        return true;
    }
}
