package movies;


import ru.ifmo.se.pokemon.*;

public final class ShadowBall extends SpecialMove {
    public ShadowBall() {
        // Специальная атака, тип призрак, мощность 80, точность 100, приоритет 0, использование 1
        super(Type.GHOST, 80, 100, 0, 1);
    }
    @Override
    protected void applyOppEffects(Pokemon p) {
        super.applyOppEffects(p);

        Effect e = new Effect().chance(0.2).stat(Stat.SPECIAL_DEFENSE,-1);
        p.addEffect(e);
    }


    @Override
    protected String describe() {
        return "использует Shadow Ball";
    }
}
