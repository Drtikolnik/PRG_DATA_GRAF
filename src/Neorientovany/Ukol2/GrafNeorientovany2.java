package Neorientovany.Ukol2;

import Neorientovany.Ukol2.Hrana2;
import Neorientovany.Ukol2.Vrchol2;

import java.util.ArrayList;
import java.util.List;

public class GrafNeorientovany2 {
    private List<Vrchol2> vrcholy = new ArrayList<>();
    private List<Hrana2> hrany = new ArrayList<>();

    public Vrchol2 pridejVrchol(String nazev) {
        Vrchol2 v = new Vrchol2(nazev);
        vrcholy.add(v);
        return v;
    }

    public void pridejHranu(String a, String b) {
        Vrchol2 vA = null;
        Vrchol2 vB = null;
        for(Vrchol2 v : vrcholy) {
            if(v.getNazev().equalsIgnoreCase(a)) {
                vA =  v;
            }
            if(v.getNazev().equalsIgnoreCase(b)) {
                vB = v;
            }
        }
        if (vA != null && vB != null){
            hrany.add(new Hrana2(vA, vB));
        }else{
            System.err.println("Vrcholy nenalezeny");
        }


    }



    public void vypisVrcholy(){
        for (Vrchol2 v : vrcholy) {
            System.out.println(v.getNazev());
        }
    }

    public void vypisHrany(){
        for (Hrana2 h : hrany) {
            System.out.println(h.getU().getNazev() + " + " + h.getV().getNazev());
        }
    }

    public void vypisSouseda(String pismeno){
        for (Hrana2 h : hrany) {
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