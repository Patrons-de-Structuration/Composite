import java.util.ArrayList;
import java.util.List;

public class Section extends Texte {
    protected List<Texte> sousSection = new ArrayList<>();

    public Section(String titre, String preambule) {
        super(titre, preambule);
    }

    public int longueur() {
        int total = longueurPropre();
        for (Texte t : sousSection) {
            total += t.longueur();
        }
        return total;
    }

    public void ajout(Texte txt) {
        sousSection.add(txt);
    }

    public void retrait(int index) {
        sousSection.remove(index);
    }
}