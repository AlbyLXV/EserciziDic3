package dic3;

public class Vacanze {
    
    public int[] giorniVacanze;
    public int anniDiServizio;

    public void setVacanze() {
        
        giorniVacanze = new int[7];

        
        giorniVacanze[0] = 10; 
        giorniVacanze[1] = 15; 
        giorniVacanze[2] = 15;
        giorniVacanze[3] = 15;
        giorniVacanze[4] = 20; 
        giorniVacanze[5] = 20;
        giorniVacanze[6] = 25; 
    }

    public void mostraGiorniVacanze() {
        if (anniDiServizio < 0) {
            System.out.println("Errore: anni di servizio non validi.");
        } else if (anniDiServizio > 5) {
            System.out.println("Giorni di vacanza spettanti: " + giorniVacanze[6]);
        } else {
            System.out.println("Giorni di vacanza spettanti: " + giorniVacanze[anniDiServizio]);
        }
    }
}
