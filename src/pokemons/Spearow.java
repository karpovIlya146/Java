package pokemons;

import movies.*;
import ru.ifmo.se.pokemon.*;

public class Spearow extends Pokemon {
    public Spearow(String name, int level) {
        super(name, level);
// Тип Нормальный, Летающий, Здоровье 40, Атака 60, Защита 30, Специальная атака 31, Специальная защита 31, Скорость 70
        setType(Type.NORMAL,Type.FLYING);
        setStats(40,60,30,31,31,70);

        this.addMove(new Facade());
        this.addMove(new Rest());
        this.addMove(new FuryAttack());
    }
}
