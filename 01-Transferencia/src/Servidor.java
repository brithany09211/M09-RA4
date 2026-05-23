import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    private static final int PORT = 9999;
    private static final String HOST = "localhost";
    
    private ServerSocket serverSocket;
    
    public Socket connectar() throws IOException {
        serverSocket = new ServerSocket(PORT);
        System.out.println("Acceptant connexions en -> " + HOST + ":" + PORT);
        System.out.println("Esperant connexio...");
        
        Socket socket = serverSocket.accept();
        System.out.println("Connexio acceptada: /" + socket.getInetAddress().getHostAddress());
        
        return socket;
    }
    
    public void tancarConnexio(Socket socket) throws IOException {
        if (socket != null && !socket.isClosed()) {
            System.out.println("Tancant connexió amb el client: /" + socket.getInetAddress().getHostAddress());
            socket.close();
        }
        if (serverSocket != null && !serverSocket.isClosed()) {
            serverSocket.close();
        }
    }
    
    public void enviarFitxers(Socket socket) throws IOException, ClassNotFoundException {
        ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream());
        ObjectOutputStream sortida = new ObjectOutputStream(socket.getOutputStream());
        
        while (true) {
            System.out.println("Esperant el nom del fitxer del client...");
            
            String nomFitxer = (String) entrada.readObject();
            System.out.println("Nomfitxer rebut: " + nomFitxer);
            
            if (nomFitxer == null || nomFitxer.equals("sortir")) {
                System.out.println("Nom del fitxer buit o nul. Sortint...");
                break;
            }
            
            try {
                Fitxer fitxer = new Fitxer(nomFitxer);
                byte[] contingut = fitxer.getContingut();
                
                System.out.println("Contingut del fitxer a enviar: " + contingut.length + " bytes");
                
                sortida.writeObject(contingut);
                sortida.flush();
                
                System.out.println("Fitxer enviat al client: " + nomFitxer);
                
            } catch (FileNotFoundException e) {
                System.out.println("Error llegint el fitxer del client: null");
                sortida.writeObject(new byte[0]);
                sortida.flush();
            }
        }
    }
    
    public static void main(String[] args) {
        Servidor servidor = new Servidor();
        Socket socket = null;
        
        try {
            socket = servidor.connectar();
            servidor.enviarFitxers(socket);
            servidor.tancarConnexio(socket);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}