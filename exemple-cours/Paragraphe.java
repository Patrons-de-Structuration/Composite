public class Paragraphe extends Texte {
    public Paragraphe(String titre, String preambule) {
        super(titre, preambule);
    }

    public int longueur() {
        return longueurPropre();
    }
}