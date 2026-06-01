package Hero;

public interface Spell {
    void cast(Hero target);
    int manaCost();
    int cooldown();
}
