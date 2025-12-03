package movies;



import ru.ifmo.se.pokemon.SpecialMove;
import ru.ifmo.se.pokemon.Type;

public final class WaterGun extends SpecialMove{
    public WaterGun() {
        // Специальная атака, тип вода, мощность 40, точность 100, приоритет 0, использование 1
        super(Type.WATER, 40, 100,0,1);
    }

    @Override
    protected String describe() {
        return "использовал WaterGun ";
    }
}
