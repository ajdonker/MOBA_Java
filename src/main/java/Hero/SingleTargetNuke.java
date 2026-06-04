package Hero;

public class SingleTargetNuke implements Spell{
    @Override
    public void cast(Hero target) {
        IO.println("You just used your spell on the Hero " + target + "!");
    }
    @Override
    public int manaCost() {
        return 75;
    }
    @Override
    public int cooldown() {
        return 5;
    }
}
