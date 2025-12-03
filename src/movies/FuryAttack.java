package movies;

import ru.ifmo.se.pokemon.*;

public final class FuryAttack extends PhysicalMove {
    public FuryAttack() {
        // Физическая атака, тип нормальный, мощность 15, точность 85, приоритет 0, использование 1
        super(Type.NORMAL, 15, 85, 0, 1);
    }

    @Override
    protected void applySelfEffects(Pokemon p ){
        super.applySelfEffects(p);
    }

    @Override
    protected String describe() {
        return "использует Fury Attack";
    }
}
