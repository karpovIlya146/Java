package Game;

import pokemons.*;
import ru.ifmo.se.pokemon.*;

public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();

        // Первая команда
        b.addAlly(new Cosmog("boris",1));
        b.addAlly(new Fearow("dima", 1));
        b.addAlly(new Spearow("Leonid", 1));

        // Вторая команда
        b.addFoe(new Seedot("pwasha", 1));
        b.addFoe(new Fearow("dima", 1));
        b.addFoe(new Spearow("Leonid", 1));

        b.go();
    }
}