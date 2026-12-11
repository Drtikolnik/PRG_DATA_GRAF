package Neorientovany.Ukol1;

import java.util.ArrayList;
import java.util.List;

public class GrafNeorientovany {
    private List<Vrchol> vrcholy = new ArrayList<>();
    private List<Hrana> hrany = new ArrayList<>();

    public Vrchol pridejVrchol(String nazev) {
        Vrchol v = new Vrchol(nazev);
        vrcholy.add(v);
        return v;
    }

    public void pridejHranu(String a, String b) {
        Vrchol vA = null;
        Vrchol vB = null;
        for(Vrchol v : vrcholy) {
            if(v.getNazev().equalsIgnoreCase(a)) {
                vA =  v;
            }
            if(v.getNazev().equalsIgnoreCase(b)) {
                vB = v;
            }
        }
        if (vA != null && vB != null){
            hrany.add(new Hrana(vA, vB));
        }else{
            System.err.println("Vrcholy nenalezeny");
        }


    }



    public void vypisVrcholy(){
        for (Vrchol v : vrcholy) {
            System.out.println(v.getNazev());
        }
    }

    public void vypisHrany(){
        for (Hrana h : hrany) {
            System.out.println(h.getU().getNazev() + " + " + h.getV().getNazev());
        }
    }

    public void vypisSouseda(String pismeno){
        for (Hrana h : hrany) {
            if(h.getU().getNazev().equalsIgnoreCase(pismeno) ||  h.getV().getNazev().equalsIgnoreCase(pismeno)){
                if(!h.getU().getNazev().equalsIgnoreCase(pismeno)){
                    System.out.println(h.getU().getNazev());
                }else{
                    System.out.println(h.getV().getNazev());
                }

            }
        }

    }
}