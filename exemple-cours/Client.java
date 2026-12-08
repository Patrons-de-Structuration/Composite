public class Client {
    public static void main(String[] args) {
        Paragraphe p1 = new Paragraphe("P1", "Bonjour le monde");
        Paragraphe p2 = new Paragraphe("P2", "Design patterns");
        Paragraphe p3 = new Paragraphe("P3", "Fin");

        Section chap1 = new Section("Chapitre 1", "Debut");
        chap1.ajout(p1);
        chap1.ajout(p2);

        Section livre = new Section("Livre", "Intro");
        livre.ajout(chap1);
        livre.ajout(p3);

        System.out.println("Longueur de p1 : " + p1.longueur());
        System.out.println("Longueur de chap1 : " + chap1.longueur());
        System.out.println("Longueur du livre : " + livre.longueur());

        try {
            p1.ajout(p2);
        } catch (UnsupportedOperationException e) {
            System.out.println("Un paragraphe ne peut pas contenir d'autres textes");
        }

        livre.retrait(1);
        System.out.println("Longueur du livre apres retrait de p3 : " + livre.longueur());
    }
}