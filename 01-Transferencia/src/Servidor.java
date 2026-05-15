import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    private static final int PORT = 9999;
    private static final String HOST = "localhost";
    
    private ServerSocket serverSocket;
    
    public Socket connectar() {

    }

    public void tancarConnexio(Socket socket) {

    }

    public void enviarFitxers(Socket socket) {

    }

    public static void main(String[] args) {
        Servidor servidor = new Servidor();
        
        try {
            Socket socket = servidor.connectar();
            servidor.enviarFitxers(socket);
            servidor.tancarConnexio(socket);
            System.out.println("Connexió tancada");
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
