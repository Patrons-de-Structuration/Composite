public class FichierTXT extends Element {
    public FichierTXT(String nom) {
        super(nom, "txt");
    }

    public void decrire(String indent) {
        System.out.println(indent + nom + " (" + type + ")");
    }
}