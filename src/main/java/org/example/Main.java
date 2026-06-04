package org.example;

import Hero.HealPotion;
import Hero.HeroImpl;
import Hero.SingleTargetNuke;
import Hero.Hero;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Hero hero = new HeroImpl.Builder(100, 50)
                .armor(2)
                .magicRes(2)
                .addSpell(new SingleTargetNuke())
                .addItem(new HealPotion())
                .build();

        IO.print(hero);
    }
}
