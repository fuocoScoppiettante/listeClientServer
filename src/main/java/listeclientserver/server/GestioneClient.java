package listeclientserver.server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;

public class GestioneClient extends Thread {

    Socket s;

    public GestioneClient(Socket s) {
        this.s = s;
    }

    private ArrayList<String> lista1 = new ArrayList<>(Arrays.asList(
            "Marco Rossi", "Ivan Bruno", "Giulia Neri", "Luca Bianchi", "Sara Galli"));

    private ArrayList<String> lista2 = new ArrayList<>(Arrays.asList(
            "Ciccio Bello", "Francesca Pini", "Giorgio Verdi", "Marta Lodi", "Claudio Benvenuti", "Pippo Baudo"));

    private ArrayList<String> lista3 = new ArrayList<>(Arrays.asList(
            "Anna Rosa", "Paolo Conti", "Davide Leone", "Chiara Valli", "Elisa Greco"));

    private ArrayList<ArrayList<String>> liste = new ArrayList<>(
            Arrays.asList(lista1, lista2, lista3));

    public void run() {

        try {

            BufferedReader in = new BufferedReader(new InputStreamReader(this.s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);

            String richiesta = in.readLine();
            String nominativo = in.readLine();
            
            out.println("CasteServer v1.0");

            do {
                
                if (richiesta.equals("!")){
                    s.close();
                    break;
                }

                if(liste.contains(richiesta)){
                    out.println("OK");
                    if(liste.get(Integer.parseInt(richiesta)-1).contains(nominativo)){
                        out.println("OK");
                        out.print(liste.get(Integer.parseInt(richiesta)-1).indexOf(nominativo)+1);
                    } else {
                        out.println("KO");
                    }      
                } else {
                    out.println("KO");
                }

            } while (true);

        } catch (Exception e) {
            
        }
    }
}
