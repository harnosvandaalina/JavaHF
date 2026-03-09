package main;

public class Fonix {

    //adattagok
    private int kor;
    private double homerseklet;
    private boolean langol;

    //tagfuggvenyek
    public Fonix(int kor, double homerseklet) {
        setKor(kor);
        setHomerseklet(homerseklet);
    }

    /* egy fonix altalaban 500 ev utan epit feszket, majd a nap sugaraitol 
    kigyulladva elegeti magat, hogy hamvaibol ujjaszulessen*/
    //metodusok
    public void ujjaszuletes() {
        if (this.kor >= 500) {
            this.langol = true;
        } else {
            this.langol = false;
        }
    }

    public boolean egyforma(Fonix masik) {
        return this.kor == masik.kor && this.homerseklet == masik.homerseklet;
    }

    public int getKor() {
        return kor;
    }

    public void setKor(int kor) {
        if (kor < 0) {
            kor = 0;
        }
        this.kor = kor;
    }

    public boolean isLangol() {
        return langol;
    }

    public void setLangol(boolean langol) {
        this.langol = langol;
        if (langol == true) {
            this.homerseklet = 100.0;
        } else {
            this.homerseklet = 36.5;
        }
    }

    public double getHomerseklet() {
        return homerseklet;
    }

    public void setHomerseklet(double homerseklet) {
        if (homerseklet <= 0) {
            homerseklet = 1;
        }
        this.homerseklet = homerseklet;
    }

    public String allapot() {
        if (this.langol == true) {
            return "Lángol";
        } else if (this.kor == 0) {
            return "Újjászületés";
        } else {
            return "Pihen";
        }
    }
}
