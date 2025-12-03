package movies;

import ru.ifmo.se.pokemon.*;

public final class MuddyWater extends SpecialMove{
    public MuddyWater() {
        // Специальная атака, тип вода, мощность 90, точность 85, приоритет 0, использование 1
        super(Type.WATER, 90, 85, 0 ,1);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        super.applyOppEffects(p);

        Effect e = new Effect().chance(0.3).stat(Stat.ACCURACY,-1);
        p.addEffect(e);
    }
    @Override
    protected String describe() {
        return "использовал Muddy Water ";
    }
}
