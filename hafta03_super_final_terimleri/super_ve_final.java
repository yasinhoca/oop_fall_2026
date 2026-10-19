package hafta03_super_final_terimleri;

class Anasinif{ //superclass
    final int b= 3;
    int a=8;
    void  yaz (){
        a = 5;
        //b=8; //final olduğu için yeni değer atanamaz
        System.out.println("Ben ana sınıftan yazdırıldım");
    }
}

class Altsinif extends Anasinif{ //subclass
    void yaz(){
        super.yaz();
        System.out.println(this.a);
        System.out.println("Ben de alt sınıftan yazdırıldım");
    }
}


public class super_ve_final {
    public static void main(String[] args) {
        Altsinif as = new Altsinif();
        as.yaz();
    }
}
