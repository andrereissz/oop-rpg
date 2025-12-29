package org.example;

import org.example.interfaces.MeleeAttacker;

public class Warrior extends Character implements MeleeAttacker {

    private int baseDamage;
    private Weapon weapon;

    public Warrior(String name, int lifePoints, int level, int baseDamage) {
        super(name, lifePoints, level);
        this.baseDamage = baseDamage;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public void setBaseDamage(int baseDamage) {
        this.baseDamage = baseDamage;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void attack(Character target) {
        this.attackWithWeapon(target);
    }

    @Override
    public void attackWithWeapon(Character target) {
        if (this.weapon != null) {
            System.out.println(this.getName() + " attacks " + target.getName() + " using a " + this.weapon.getName());
            target.takeDamage(this.baseDamage + this.weapon.getDamage());
        } else {
            System.out.println(this.getName() + " attacks " + target.getName() + " using it's bare hands");
            target.takeDamage(this.baseDamage);
        }
    }
}
