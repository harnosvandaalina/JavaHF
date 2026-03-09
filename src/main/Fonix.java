package main;


public class Fonix {

    //adattagok
    private String nev;
    private int kor;
    private double homerseklet;
    private boolean langol; 
    private int meter;

    //tagfuggvenyek
    public Fonix(String nev, int kor, double homerseklet, boolean langol, int meter){
        setNev(nev);
        setKor(kor);
        setHomerseklet(homerseklet);
        setLangol(langol);
        setMeter(meter);
        
    }
    
    /* egy fonix altalaban 500 ev utan epit feszket, majd a nap sugaraitol 
    kigyulladva elegeti magat, hogy hamvaibol ujjaszulessen*/
    
    //metodusok
    public void ujjaszuletes(){
        if (this.kor >= 500){
            this.langol = true;
        }else{
            this.langol = false;
        }
    }
    
    public void repules(){
        if (this.kor > 0){
            if(this.meter < 10000){
                this.meter += 100;
            }else{
                this.meter = 10000;
            }
        }else{
            this.meter = 0;
        }
    }
    
    
    //konstruktor
    public String getNev(){
        return nev;
    }
    
    public void setNev(String newNev){
        this.nev = newNev;
    }
    
    public int getKor(){
        return kor;
    }
    
    public void setKor (int kor){
        this.kor = kor;
    }
    
    public boolean isLangol(){
        return langol;
    }
    
    public void setLangol(boolean langol){
        this.langol = langol;
        if (langol == true){
            this.homerseklet = 100.0;
        }else{
            this.homerseklet = 36.5;
        }
    }
    
    public double getHomerseklet(){
        return homerseklet;
    }
    
    public void setHomerseklet(double homerseklet){
        if (homerseklet <= 0){
            homerseklet = 1;
        }
        this.homerseklet = homerseklet;
    }
    
    public int getMeter(){
        return meter;
    }
    
    public void setMeter(int meter){
        if (meter <= 0){
            meter = 1;
        }
        this.meter = meter;
    }
    
    public String allapot(){
        if (this.langol == true){
            return "Lángol";
        }else if (this.kor == 0){
            return "Újjászületés";
        }else{
            return "Pihen";
        }
    }
}
