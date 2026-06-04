package Hero;
import java.util.ArrayList;
import java.util.List;
import java.lang.Comparable;
public class HeroImpl implements Hero,Comparable<HeroImpl>{
    private final int health;
    private final int mana;
    private final int armor;
    private final int magicRes;
    private final int attackDamage;
    private final List<Spell> spells;
    private final List<Item> items;

    public HeroImpl(Builder builder) { // this method makes it mutable
        this.health = builder.health;
        this.mana = builder.mana;
        this.armor = builder.armor;
        this.magicRes = builder.magicRes;
        this.attackDamage = builder.attackDamage;
        this.spells = builder.spells;
        this.items = builder.items;
    }
    private HeroImpl(
            int health,
            int mana,
            int armor,
            int magicRes,
            int attackDamage,
            List<Item> items,
            List<Spell> spells
    ) {
        this.health = health;
        this.mana = mana;
        this.armor = armor;
        this.magicRes = magicRes;
        this.attackDamage = attackDamage;

        this.items = List.copyOf(items);
        this.spells = List.copyOf(spells);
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
    public int getAttackDamage() {return this.attackDamage;}
    public List<Spell> getSpells() {return List.copyOf(this.spells);}
    public List<Item> getItems() {return List.copyOf(this.items);};
    public HeroImpl modifyArmor(int ArmorDiff) {return new HeroImpl(this.health, this.mana, this.armor + ArmorDiff, this.magicRes, this.attackDamage, this.items, this.spells );}

    @Override
    public int compareTo(HeroImpl h) {
        int result = Integer.compare(this.health, h.getHealth());
        if(result != 0) return result;
        result = Integer.compare(this.mana, h.getMana());
        if(result != 0) return result;
        result = Integer.compare(this.attackDamage, h.getAttackDamage());
        return result;
    }

    @Override
    public String toString() {
        return "Hero " + "health " + health + "mana " + mana + "armor " + armor + "magic resistance " + magicRes + "attack damage " + attackDamage;
    }
    @Override
    public boolean equals(Object o) {
        if(o == this) return true;
        if(!(o instanceof HeroImpl)) return false;
        HeroImpl hero = (HeroImpl)o;
        return hero.attackDamage == attackDamage && hero.armor == armor && hero.magicRes == magicRes;
    }
}
