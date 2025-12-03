package movies;

import ru.ifmo.se.pokemon.*;

public final class LeafBlade extends PhysicalMove {
    public LeafBlade() {
        // Физическая атака, тип трава, мощность 90, точность 100, приоритет 0, использование 1
        super(Type.GRASS, 90, 100, 0 ,1);
    }

    @Override
    protected double calcCriticalHit(Pokemon att, Pokemon def) {
        return 1.0/8.0;
    }

    @Override
    protected String describe() {
        return "использует Leaf Blade";
    }
}
