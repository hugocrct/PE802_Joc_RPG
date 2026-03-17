package POO.Practiques.PE8_Joc_RPG;

public class arma {
    private String nom;
    private String tipus;
    private int dany;
    private boolean esMagica;
    public arma(String nom, String tipus, int dany, boolean esMagica){
        this.nom=nom;
        this.tipus=tipus;
        this.dany=dany;
        this.esMagica=esMagica;
    }
    public boolean esMagica() {
        return esMagica;
    }
    public String getNom(){return nom;}
    public String getTipus(){return tipus;}
    public int getDany(){return dany;}
    @Override
    public String toString() {
        return "Arma{Nom='" + nom + "', Tipus='" + tipus + "', Dany=" + dany + ", esMagica=" + esMagica + "}";
    }
}

