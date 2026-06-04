package Hero;

public class HealPotion implements Item{
    @Override
    public void useItem() {
        IO.println("Heal Potion used!");
    }
}
