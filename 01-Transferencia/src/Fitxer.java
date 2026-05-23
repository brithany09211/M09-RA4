import java.io.*;
import java.nio.file.Files;

public class Fitxer {
    private String nom;
    private byte[] contingut;
    
    public Fitxer(String nom) {
        this.nom = nom;
    }
    
    public byte[] getContingut() throws IOException {
        File fitxer = new File(nom);
        
        if (!fitxer.exists()) {
            throw new FileNotFoundException("Fitxer no trobat: " + nom);
        }
        
        this.contingut = Files.readAllBytes(fitxer.toPath());
        return contingut;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public void setContingut(byte[] contingut) {
        this.contingut = contingut;
    }
}
