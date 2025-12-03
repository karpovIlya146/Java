package pokemons;

import movies.*;
import ru.ifmo.se.pokemon.*;

public class Nuzleaf extends Seedot {
    public Nuzleaf(String name, int level) {
        super(name, level);
// Тип Травяной, Темный, Здоровье 70, Атака 70, Защита 40, Специальная атака 60, Специальная защита 40, Скорость 60
        setType(Type.GRASS,Type.DARK);
        setStats(70,70,40,60,40,60);

        this.addMove(new LeafBlade());
    }
}