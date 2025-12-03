package pokemons;

import movies.*;
import ru.ifmo.se.pokemon.*;

public final class Shiftry extends Pokemon {
    public Shiftry(String name, int level) {
        super(name, level);
// Тип Травяной, Темный, Здоровье 90, Атака 100, Защита 60, Специальная атака 90, Специальная защита 60, Скорость 80
        setType(Type.GRASS,Type.DARK);
        setStats(90,100,60,90,60,80);

        this.addMove(new Facade());
    }
}
