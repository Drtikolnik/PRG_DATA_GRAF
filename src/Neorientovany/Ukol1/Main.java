import Neorientovany.Ukol1.GrafNeorientovany;
import Neorientovany.Ukol1.Vrchol;


void main() {
    Scanner sc = new Scanner(System.in);




    GrafNeorientovany g = new GrafNeorientovany();
    Vrchol a = g.pridejVrchol("A");
    Vrchol b = g.pridejVrchol("B");
    Vrchol c = g.pridejVrchol("C");
    Vrchol d = g.pridejVrchol("D");
    Vrchol e = g.pridejVrchol("E");

    g.pridejHranu("a", "b");
    g.pridejHranu("a", "c");
    g.pridejHranu("b", "c");
    g.pridejHranu("b", "d");
    g.pridejHranu("c", "d");
    g.pridejHranu("c", "e");
    g.pridejHranu("d", "e");

    g.vypisVrcholy();
    g.vypisHrany();

    g.vypisSouseda("C");

    boolean vypnout = false;
    while(!vypnout){
        System.out.println("GRAAF MENUUU");
        System.out.println("1 - Přidat vrchol");
        System.out.println("2 - Přidej vrchol");
        System.out.println("3 - Vypiš sousedy");
        System.out.println("4 - Vypnout");

        int choice = sc.nextInt();
        sc.nextLine();
        switch(choice){
            case 1:
                System.out.println("zadej jaky vrchol - velke pismeno");
                g.pridejVrchol(sc.nextLine());
                break;

            case 2:
                System.out.println("zadej postupně členy hrany");
                System.out.println("a :");
                String aZadano = sc.nextLine();
                System.out.println("b :");
                String bZadano = sc.nextLine();
                g.pridejHranu(aZadano, bZadano);
                break;

            case 3:
                System.out.println("zadej jaky vrchol - velke pismeno");
                g.vypisSouseda(sc.nextLine());
                break;

            case 4:
                vypnout = true;
                break;
        }

    }







}





