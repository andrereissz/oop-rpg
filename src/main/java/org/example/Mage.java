package org.example;

import org.example.interfaces.MagicAttacker;

public class Mage extends Character implements MagicAttacker {

    private int baseDamage;
    private int manaPoints;

    public Mage(String name, int lifePoints, int level, int baseDamage, int manaPoints) {
        super(name, lifePoints, level);
        this.manaPoints = manaPoints;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public void setBaseDamage(int baseDamage) {
        this.baseDamage = baseDamage;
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
            target.takeDamage(this.baseDamage);
            this.manaPoints -= 1;
        }
    }
}
