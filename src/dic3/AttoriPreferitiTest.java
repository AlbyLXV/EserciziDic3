package dic3;

public class AttoriPreferitiTest {
    public static void main(String[] args) {
        
        AttoriPreferiti mieiAttori = new AttoriPreferiti();

         
        mieiAttori.listaAttori.add("Leonardo DiCaprio");
        mieiAttori.listaAttori.add("Robert De Niro");
        mieiAttori.listaAttori.add("Al Pacino");
        mieiAttori.listaAttori.add("Meryl Streep");
        mieiAttori.listaAttori.add("Tom Hanks");

        
        mieiAttori.stampaLista( );

        
        mieiAttori.listaAttori.remove("Al Pacino");

        
        mieiAttori.listaAttori.add(0, "Al Pacino");

        
        mieiAttori.stampaLista();
    }
}
