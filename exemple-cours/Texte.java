public abstract class Texte {
    private String titre;
    private String preambule;

    public Texte(String titre, String preambule) {
        this.titre = titre;
        this.preambule = preambule;
    }

    protected int longueurPropre() {
        return titre.length() + preambule.length();
    }

    public abstract int longueur();

    // comportement par défaut : une feuille ne peut pas contenir d'autres textes
    public void ajout(Texte txt) {
        throw new UnsupportedOperationException();
    }

    public void retrait(int index) {
        throw new UnsupportedOperationException();
    }
}