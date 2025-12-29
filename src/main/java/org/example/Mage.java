package org.example;

import org.example.interfaces.MagicAttacker;

public class Mage extends Character implements MagicAttacker {

    private int manaPoints;

    public Mage(String name, int baseDamage, int lifePoints, int level, int manaPoints) {
        super(name, baseDamage, lifePoints, level);
        this.manaPoints = manaPoints;
    }

    public int getManaPoints() {
        return manaPoints;
    }

    public void setManaPoints(int manaPoints) {
        this.manaPoints = manaPoints;
    }

    public void attack(Character target) {
        this.attackWithMagic(target);
    }

    @Override
    public void attackWithMagic(Character target) {
        if(manaPoints < 0) {
            System.out.println("Insufficient mana.");
        } else {
            target.takeDamage(this.getBaseDamage());
            this.manaPoints -= 1;
        }
    }
}
