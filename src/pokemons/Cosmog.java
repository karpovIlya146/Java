package pokemons;

import movies.*;
import ru.ifmo.se.pokemon.*;

public final class Cosmog extends Pokemon {
    public Cosmog(String name, int level) {
        super(name, level);
// Тип Физический, Здоровье 43, Атака 29, Защита 31, Специальная атака 29, Специальная защита 31, Скорость 37
        setType(Type.PSYCHIC);
        setStats(43,29,31,29,31,37);

        this.addMove(new WaterGun());
        this.addMove(new MuddyWater());
        this.addMove(new Moonblast());
        this.addMove(new Haze());
    }
}
