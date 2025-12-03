package movies;

import ru.ifmo.se.pokemon.*;

public final class Facade extends PhysicalMove {
    public Facade() {
        // Физическая атака, тип нормальный, мощность 70, точность 100, приоритет 0, использование 1
        super(Type.NORMAL, 70, 100, 0, 1);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        switch (p.getCondition().toString()) {
            case "burned", "poisoned", "paralyzed" -> p.setMod(Stat.ATTACK,2);
            default -> p.setMod(Stat.ATTACK,1);
        }
    }

    @Override
    protected String describe() {
        return "использует Facede";
    }
}
