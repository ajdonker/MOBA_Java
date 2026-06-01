package Hero;
import java.util.ArrayList;
public class HeroImpl implements Hero{
    private final int health;
    private final int mana;
    private final int armor;
    private final int magicRes;
    private final int attackDamage;
    private final ArrayList<Spell> spells;
    private final ArrayList<Item> items;

    public HeroImpl(Hero.HeroImpl.Builder builder) {
        this.health = builder.health;
        this.mana = builder.mana;
        this.armor = builder.armor;
        this.magicRes = builder.magicRes;
        this.attackDamage = builder.attackDamage;
        this.spells = builder.spells;
        this.items = builder.items;
    }

    public static class Builder{
        private final int health;
        private final int mana;
        private int armor = 0;
        private int magicRes = 1;
        private int attackDamage = 50;
        private final ArrayList<Spell> spells = new ArrayList<>();
        private final ArrayList<Item> items = new ArrayList<>();
        private HeroImpl heroImpl;
        public Builder(int health, int mana){
            this.health = health;
            this.mana = mana;
        }
        public Builder armor(int armor){
            this.armor = armor;
            return this;
        }
        public Builder magicRes(int magicRes){
            this.magicRes = magicRes;
            return this;
        }
        public Builder attackDamage(int attackDamage){
            this.attackDamage = attackDamage;
            return this;
        }
        public Builder addSpell(Spell spell){
            this.spells.add(spell);
            return this;
        }
        public Builder addItem(Item item){
            this.items.add(item);
            return this;
        }
        public HeroImpl build() {
            return new HeroImpl(this);
        }

    }
    public void useWeapon() {
        IO.println("You just used your weapon!");
    }
    public void useItem() {
        IO.println("You just used your item!");
    }
    public int getHealth() {
        return this.health;
    }
    public int getMana() {
        return this.mana;
    }
    public void takeDamage(int dmg) {
        IO.println("You just took {dmg} damage!");
    }
}
