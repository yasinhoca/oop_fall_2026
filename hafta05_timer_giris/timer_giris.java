package hafta05_timer_giris;

import java.util.Timer;
import java.util.TimerTask;

public class timer_giris {
    static Timer t;
    static TimerTask gorev,gorev2;
    static int sayac;



    public static void main(String[] args) {
        t = new Timer();
        sayac = 30;

        gorev = new TimerTask() {
            @Override
            public void run() {
                System.out.println("G1 "+sayac);
                sayac--;
                if(sayac<=0) t.cancel();
            }
        };

        gorev2 = new TimerTask() {
            @Override
            public void run() {
                System.out.println("G2 "+sayac);
                sayac+=5;
            }
        };

        t.schedule(gorev,0,100);
        t.schedule(gorev2,1000,1000);


    }
}
