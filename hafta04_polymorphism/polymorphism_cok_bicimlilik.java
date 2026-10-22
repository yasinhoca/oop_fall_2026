package hafta04_polymorphism;

class Hayvan{
    void ses(){
        System.out.println("Bu method hayvanların çıkardığı sesleri çalsın/yazsın");
    }
}

class Kedi extends Hayvan{
    void ses(){// override
        System.out.println("miyav miyav");
    }
}

class Kopek extends Hayvan{
    void ses(){// override
        System.out.println("hav hav");
    }
}

class Kurbaga extends Hayvan{
    void ses(){// override
        System.out.println("vrak vrak");
    }
}

class Esek extends Hayvan{
    void ses(){// override
        System.out.println("ai ai");
    }
}

class HayvanSesi extends Hayvan{
    static void ses(Hayvan h){ //aynı işi yapan override edilmiş methodlar superclass üzerinden çağrılabilir polymorphism
        h.ses(); //method girişi hayvan sınıfının nesnesidir
    }
}

public class polymorphism_cok_bicimlilik {
    public static void main(String[] args) {
        Kedi kedi = new Kedi();
        kedi.ses();
        Kopek kopek = new Kopek();
        kopek.ses();

        HayvanSesi hs = new HayvanSesi();
        hs.ses(kedi);
        hs.ses(kopek);
        hs.ses(new Kurbaga());
        hs.ses(new Esek());

        //textField.setBackgroundColor(new Color(255,0,0));
    }
}
