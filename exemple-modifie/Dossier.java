import java.util.ArrayList;
import java.util.List;

public class Dossier extends Element {
    private List<Element> elements = new ArrayList<>();

    public Dossier(String nom) {
        super(nom, "dossier");
    }

    public void decrire(String indent) {
        System.out.println(indent + nom + " (" + type + ")");
        for (Element e : elements) {
            e.decrire(indent + "  ");
        }
    }

    public void ajouter(Element e) {
        elements.add(e);
    }

    public void supprimer(Element e) {
        elements.remove(e);
    }

    public Element obtenir(int i) {
        return elements.get(i);
    }
}