import java.util.ArrayList;
import java.util.List;


void main() {




    Graf g = new Graf();
    Vrchol a = g.pridejVrchol("A");
    Vrchol b = g.pridejVrchol("B");
    Vrchol c = g.pridejVrchol("C");
    Vrchol d = g.pridejVrchol("D");
    Vrchol e = g.pridejVrchol("E");

    g.pridejHranu(a, b);
    g.pridejHranu(a, c);
    g.pridejHranu(b, c);
    g.pridejHranu(b, d);
    g.pridejHranu(c, d);
    g.pridejHranu(c, e);
    g.pridejHranu(d, e);

    g.vypisVrcholy();
    g.vypisHrany();

    g.vypisSouseda("C");







}


public class Vrchol {
    private String nazev;

    public Vrchol(String nazev) {
        this.nazev = nazev;
    }

    public String getNazev() {
        return nazev;
    }

}

public class Hrana {
    private Vrchol u;
    private Vrchol v;

    public Hrana(Vrchol u, Vrchol v) {
        this.u = u;
        this.v = v;
    }

    public Vrchol getU() {
        return u;
    }
    public Vrchol getV() {
        return v;
    }
}

public class Graf {
    private List<Vrchol> vrcholy = new ArrayList<>();
    private List<Hrana> hrany = new ArrayList<>();

    public Vrchol pridejVrchol(String nazev) {
        Vrchol v = new Vrchol(nazev);
        vrcholy.add(v);
        return v;
    }

    public void pridejHranu(Vrchol a, Vrchol b) {
        hrany.add(new Hrana(a, b));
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
            if(h.getU().getNazev().equals(pismeno) ||  h.getV().getNazev().equals(pismeno)){
                if(!h.getU().getNazev().equals(pismeno)){
                    System.out.println(h.getU().getNazev());
                }else{
                    System.out.println(h.getV().getNazev());
                }

            }
        }

    }
}