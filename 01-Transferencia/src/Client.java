import java.io.*;
import java.net.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class Client {
    private static final String DIR_ARRIBADA = "/tmp";
    
    private ObjectOutputStream sortida;
    private ObjectInputStream entrada;
    private Socket socket;
    
    public void connectar() throws IOException {
        System.out.println("Connectant a -> localhost:9999");
        socket = new Socket("localhost", 9999);
        System.out.println("Connexio acceptada: " + socket.getInetAddress());

        sortida = new ObjectOutputStream(socket.getOutputStream());
        entrada = new ObjectInputStream(socket.getInputStream());
        
    }
    
    public void rebreFitxers() throws IOException, ClassNotFoundException {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.print("Nom del fitxer a rebre ('sortir' per sortir): ");
            String nomFitxer = scanner.nextLine();
            
            System.out.print("Nom del fitxer a guardar: " + DIR_ARRIBADA + "/");
            String nomGuardar = scanner.nextLine();
            
            sortida.writeObject(nomFitxer);
            sortida.flush();
            
            if (nomFitxer.equals("sortir")) {
                System.out.println("sortir");
                System.out.println("Sortint...");
                break;
            }
            
            byte[] contingut = (byte[]) entrada.readObject();
            
            if (contingut.length == 0) {
                System.out.println("Error: fitxer no trobat al servidor");
                continue;
            }
            
            String ruta = DIR_ARRIBADA + "/" + nomGuardar;
            Files.write(Paths.get(ruta), contingut);
            
            System.out.println("Fitxer rebut i guardat com: " + ruta);
        }
        
        scanner.close();
    }
    
    public void tancarConnexio() throws IOException {
        if (socket != null && !socket.isClosed()) {
            socket.close();
        }
        System.out.println("Connexio tancada.");
    }
    
    public static void main(String[] args) {
        Client client = new Client();
        
        try {
            client.connectar();
            client.rebreFitxers();
            client.tancarConnexio();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}