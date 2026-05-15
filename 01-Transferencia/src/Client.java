import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class Client {
    private static final String DIR_ARRIBADA = "/tmp/";
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private Socket socket;

    public void connectar() {

    }

    public void rebreFitxers() {}

    public void tancarConnexio() {
    }

    public static void main(String[] args) {
        Client client = new Client();
        
        try {
            client.connectar();
            client.rebreFitxers();
            client.tancarConnexio();
            System.out.println("Connexió tancada");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
