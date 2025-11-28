import ru.ifmo.se.pokemon.*;

public final class OneShot extends SpecialMove {
    public OneShot() {
        super(Type.DARK, 1000000, 100);
    }

    @Override
    protected String describe() {
        return "использует OneShot, убивает с одного удара";
    }
}
