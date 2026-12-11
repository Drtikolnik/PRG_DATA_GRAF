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


    public boolean jeSouvisly() {
        List<Vrchol2> zkontrolovane = new ArrayList<>(); // zkontrolovane
        List<Vrchol2> keKontrole = new ArrayList<>(); // co se bude kontrolovat

        Vrchol2 start = vrcholy.getFirst(); // zacne se prvim vrcholem   listu vrcholy
        keKontrole.add(start);
        zkontrolovane.add(start); // start se kontrolovat nemusi

        while(!keKontrole.isEmpty()) { // když kekntrole neni prazdne - porad mame
            Vrchol2 aktualni = keKontrole.getFirst(); // ulozi se prvni v keKontrole
            keKontrole.removeFirst(); // dstani se prvni(aktualni) z keKntrole
            for(Hrana2 h : hrany) { // projde vsechyn hrany
                Vrchol2 soused = null; // zalozi se soused, ktery je zatim null
                if(h.getU().equals(aktualni)){ // pokud je U hrany h aktualni, ma souseda V
                    soused = h.getV();
                }

                else if(h.getV().equals(aktualni)){ // pokud je V hrany h aktualni vrchol, ma souseda U
                    soused = h.getU();
                }

                if (soused != null && !zkontrolovane.contains(soused)) {
                    zkontrolovane.add(soused);
                    keKontrole.add(soused);
                }
            }
        }
        return zkontrolovane.size() == vrcholy.size();

    }



}