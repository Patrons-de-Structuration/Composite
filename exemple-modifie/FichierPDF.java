public class FichierPDF extends Element {
    public FichierPDF(String nom) {
        super(nom, "pdf");
    }

    public void decrire(String indent) {
        System.out.println(indent + nom + " (" + type + ")");
    }
}