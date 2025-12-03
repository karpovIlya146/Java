package pokemons;

import movies.*;
import ru.ifmo.se.pokemon.*;

public class Seedot extends Pokemon {
    public Seedot(String name, int level) {
        super(name, level);
// Тип Травяной, Здоровье 40, Атака 40, Защита 50, Специальная атака 30, Специальная защита 30, Скорость 30
        setType(Type.GRASS);
        setStats(40,40,50,30,30,30);

        this.addMove(new ShadowBall());
        this.addMove(new Rest());
    }
}
