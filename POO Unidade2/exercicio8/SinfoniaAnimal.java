package exercicio8;

import java.util.ArrayList;

public class SinfoniaAnimal {
    public static void main(String[] args) {
        ArrayList<Animal> animais = new ArrayList<>();

        animais.add(new Mamifero("Leão", 36, "carnívoro", "Rugido"));
        animais.add(new Ave("Papagaio", 24, true, "Gralha"));
        animais.add(new Peixe("Baleia", 120, "Salgada", "Canto"));
        animais.add(new Mamifero("Elefante", 180, "Herbívoro", "Barrito"));
        animais.add(new Ave("Coruja", 48, false, "Piado"));
        animais.add(new Peixe("Salmão", 36, "Doce", "Splash"));
        animais.add(new Mamifero("Cachorro", 60, "Onívoro", "Latido"));
        animais.add(new Ave("Pato", 18, true, "Quack"));
        System.out.println("Sinfonia dos animais:");
        for (Animal a : animais) {
            a.emitirSom();
        }
    }
}

