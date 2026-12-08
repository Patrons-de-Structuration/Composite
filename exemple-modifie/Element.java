public abstract class Element {
    protected String nom;
    protected String type;

    public Element(String nom, String type) {
        this.nom = nom;
        this.type = type;
    }

    public String getNom() { return nom; }
    public String getType() { return type; }

    public void decrire() {
        decrire("");
    }

    public abstract void decrire(String indent);

    // comportement par défaut : un fichier ne peut pas contenir d'éléments
    public void ajouter(Element e) {
        throw new UnsupportedOperationException();
    }

    public void supprimer(Element e) {
        throw new UnsupportedOperationException();
    }

    public Element obtenir(int i) {
        throw new UnsupportedOperationException();
    }
}