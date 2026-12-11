import Neorientovany.Ukol2.GrafNeorientovany2;
import Neorientovany.Ukol2.Vrchol2;

import java.util.*;


void main() {
    Scanner sc = new Scanner(System.in);




    GrafNeorientovany2 g = new GrafNeorientovany2();
    Vrchol2 podkomoly = g.pridejVrchol("Podkomoly");
    Vrchol2 plzen = g.pridejVrchol("Plzeň");
    Vrchol2 hradek = g.pridejVrchol("Hrádek");
    Vrchol2 brasy = g.pridejVrchol("Břasy");
    Vrchol2 rokycany = g.pridejVrchol("Rokycany");
    Vrchol2 myto = g.pridejVrchol("Mýto");

    g.pridejHranu("Podkomoly", "Plzeň");
    g.pridejHranu("Plzeň", "Hrádek");
    g.pridejHranu("Hrádek", "Břasy");
    g.pridejHranu("Podkomoly", "Břasy");
    g.pridejHranu("Rokycany", "Mýto");

    g.vypisVrcholy();
    g.vypisHrany();

    g.vypisSouseda("Rokycany");

    boolean vypnout = false;
    while(!vypnout){
        System.out.println("");
        System.out.println("GRAAF MENUUU");
        System.out.println("1 - Přidat vrchol");
        System.out.println("2 - Přidej vrchol");
        System.out.println("3 - Vypiš sousedy");
        System.out.println("4 - Vypiš souvislost grafu");
        System.out.println("10 - Vypnout");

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
                if (g.jeSouvisly()){
                    System.out.println("GRAF JE SOUVISLÝ");
                }else{
                    System.out.println("GRAF JE NESOUVISLÝ");
                }
                break;

            case 10:
                vypnout = true;
                break;
        }

    }







}





