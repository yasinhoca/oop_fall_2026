package hafta05_timer_ornek;

import java.util.Timer;
import java.util.TimerTask;

public class timer_ornek {
    static Timer t = new Timer();
    static TimerTask g1,g2;
    static int sayac;

    public static void main(String[] args) {
        t = new Timer();
        sayac=0;

        g1 = new TimerTask() {
            @Override
            public void run() {
                System.out.print("G1 ");
                sayac+=3;
                if(sayac>=10) t.cancel();
            }
        };

        g2 = new TimerTask() {
            @Override
            public void run() {
                System.out.print("G2 ");
                sayac-=2;
            }
        };

        t.schedule(g1,0,100);
        t.schedule(g2,50,200);

    }
}
