import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Personaje TonyStark = new personaje1("Iron man", 100, 85, "Armadura Con alta tecnologia");
        Personaje SteveRogers = new personaje2("Capitan America", 80, 90, "Soldado Repotenciado");
        Personaje DrBaner = new personaje3("Hulk", 100, 10, "SuperBestia");

        ArrayList<Personaje> listaPeronajes = new ArrayList<>();
        listaPeronajes.add(TonyStark);
        listaPeronajes.add(SteveRogers);
        listaPeronajes.add(DrBaner);

        for(Personaje p : listaPeronajes){
            p.mostrarPersonaje();
            p.secreto();
            System.out.println(".------------.");
        }

    }
}
