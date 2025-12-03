package movies;

import ru.ifmo.se.pokemon.*;

public final class Rest extends StatusMove{
    public Rest() {
        // Статусная атака, тип психик, мощность 0, точность 0, приоритет 0, использование 1
        super(Type.PSYCHIC, 0, 0, 0, 1);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        super.applySelfEffects(p);
        Effect.sleep(p);
        p.restore();
    }

    @Override
    protected String describe() {
        return "использует Rest";
    }
}
