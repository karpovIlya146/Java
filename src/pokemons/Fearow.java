package pokemons;

import movies.*;
import ru.ifmo.se.pokemon.*;

public final class Fearow extends Spearow {
    public Fearow(String name, int level) {
        super(name, level);
// Тип Нормальный, Летающий, Здоровье 65, Атака 90, Защита 65, Специальная атака 61, Специальная защита 61, Скорость 100
        setType(Type.NORMAL,Type.FLYING);
        setStats(65,90,65,61,61,100);

        this.addMove(new DrillRun());
    }
}
