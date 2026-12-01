/*
 * Crie a classe Animal com o método falar() e as subclasses Cachorro e Gato,
 * cada uma com sua própria fala. Coloque vários animais numa lista e faça
 * todos falarem.
 */

import java.util.List;

public class Ex49 {
    public static void main(String[] args) {
        List<Animal> animais = List.of(
            new Cachorro("Rex"), new Gato("Mimi"), new Cachorro("Bidu"), new Gato("Frajola"));
        for (Animal animal : animais) {
            System.out.println(animal.nome + ": " + animal.falar());
        }
    }
}

class Animal {
    final String nome;

    Animal(String nome) {
        this.nome = nome;
    }

    String falar() {
        return "...";
    }
}

class Cachorro extends Animal {
    Cachorro(String nome) {
        super(nome);
    }

    @Override
    String falar() {
        return "Au au!";
    }
}

class Gato extends Animal {
    Gato(String nome) {
        super(nome);
    }

    @Override
    String falar() {
        return "Miau!";
    }
}
