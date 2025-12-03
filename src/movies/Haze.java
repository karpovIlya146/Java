package movies;

import ru.ifmo.se.pokemon.*;

public final class Haze extends StatusMove {
    public Haze() {
        // Статусная атака, тип лед, мощность 0, точность 0, приоритет 0, использование 1
        super(Type.ICE, 0,0,0,1);
    }

    @Override
    protected void applySelfEffects(Pokemon p ){
        super.applyOppEffects(p);
        // Восстанавливает здоровье покемона
        p.restore();
    }

    @Override
    protected String describe() {
        return "использовал Haze";
    }
}
