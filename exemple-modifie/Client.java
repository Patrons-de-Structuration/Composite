public class Client {
    public static void main(String[] args) {
        Dossier racine = new Dossier("Racine");
        Dossier documents = new Dossier("Documents");
        Dossier cours = new Dossier("Cours");

        FichierTXT notes = new FichierTXT("notes");
        FichierPDF cv = new FichierPDF("cv");
        FichierTXT todo = new FichierTXT("todo");
        FichierPDF inf461 = new FichierPDF("INF461");

        racine.ajouter(documents);
        racine.ajouter(todo);
        documents.ajouter(notes);
        documents.ajouter(cv);
        documents.ajouter(cours);
        cours.ajouter(inf461);

        racine.decrire();

        System.out.println("Premier element de Racine : " + racine.obtenir(0).getNom());

        racine.supprimer(todo);
        System.out.println("Apres suppression de todo :");
        racine.decrire();
    }
}