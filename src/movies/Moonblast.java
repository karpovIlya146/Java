package movies;

import ru.ifmo.se.pokemon.*;

public final class Moonblast extends SpecialMove {
    public Moonblast() {
        // Специальная атака, тип фея, мощность 95, точность 100, приоритет 0, использование 1
        super(Type.FAIRY, 95, 100, 0 ,1);
    }

    @Override
    protected void applyOppEffects(Pokemon p ) {
        super.applyOppEffects(p);

        Effect e = new Effect().chance(0.3).stat(Stat.SPECIAL_ATTACK,-1);
        p.addEffect(e);
        }

    @Override
    protected String describe() {
        return "использовал Moonblast";
    }
}
