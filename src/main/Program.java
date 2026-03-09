package main;

public class Program {

    public static void main(String[] args) {
        Fonix f1 = new Fonix(120, 230.0);
        Fonix f2 = new Fonix(13, 46.5);

        System.out.println("");

        haHiba(!(f1.egyforma(f2)), "HIBA!"); // ket kulon referencia -> true
        haHiba(!(f2.egyforma(f1)), "HIBA!");
        haHiba(!(f1.egyforma(f1)), "HIBA!");

        f1 = new Fonix(0, 0.0);
        haHiba(f1.getHomerseklet() > 0, "a homerseklet nem lehet 0");
        haHiba(f1.egyforma(f2), "HIBA");
        
        Fonix ujszulott = new Fonix(0, 36.5);
        haHiba(!ujszulott.allapot().equals("Újjászületés"), "HIBA: 0 évesen = Újjászületés");
        
        Fonix piheno = new Fonix(100, 36.5);
        piheno.setLangol(false);
        haHiba(!piheno.allapot().equals("Pihen"), "HIBA: 100 évesen, nem lángolva 'Pihen' állapot kellene!");
        
        f1.setLangol(true);
        haHiba(!f1.allapot().equals("Lángol"), "HIBA: Ha langol=true, az állapotnak 'Lángol'-nak kell lennie!");

    }

    private static void haHiba(boolean feltetel, String uzenet) {
        if (feltetel) {
            System.out.println(uzenet);
        }
    }
    
   

}
