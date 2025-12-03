package movies;

import ru.ifmo.se.pokemon.*;

public final class DrillRun extends PhysicalMove {
    public DrillRun() {
        // Физическая атака, тип земля, мощность 80, точность 95, приоритет 0, использование 1
        super(Type.GROUND, 80, 95, 0, 1);
    }

    @Override
    protected double calcCriticalHit(Pokemon att, Pokemon def) {
        return 1.0/8.0;
    }

    @Override
    protected String describe() {
        return "использует DrillRun";
    }
}
