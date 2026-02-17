public class Spiller extends Thread {

    private Ball ball;
    private boolean erSpiller1;


    public Spiller(Ball ball, boolean erSpiller1) {
        this.ball = ball;
        this.erSpiller1 = erSpiller1;
    }

    @Override
    public void run(){
            try{
               while (ball.serveBall(erSpiller1)) {
                   Thread.sleep(1000);
               }
            } catch (InterruptedException e){
                e.printStackTrace();
        }
        System.out.println(getName() + " avslutter.");
}
}

