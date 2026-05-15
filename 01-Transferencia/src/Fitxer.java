import java.io.*;

public class Fitxer {
    private String nom;
    private byte[] contingut;
    
    public Fitxer(String nom) {
        this.nom = nom;
    }
    
    public byte[] getContingut() throws IOException {
        File fitxer = new File(nom);
        
        if (!fitxer.exists() || !fitxer.isFile()) {
            throw new FileNotFoundException("Fitxer no trobat: " + nom);
        }
        
        FileInputStream fis = new FileInputStream(fitxer);
        contingut = fis.readAllBytes();
        fis.close();
        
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
