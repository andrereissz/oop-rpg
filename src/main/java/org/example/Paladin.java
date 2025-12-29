package org.example;

import org.example.interfaces.Healer;
import org.example.interfaces.MeleeAttacker;

public class Paladin extends Character implements Healer, MeleeAttacker {

    private Weapon weapon;

    public Paladin(String name, int baseDamage, int lifePoints, int level) {
        super(name, baseDamage, lifePoints, level);
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    @Override
    public void attack(Character target) {
        this.attackWithWeapon(target);
    }

    @Override
    public void heal() {
        this.setLifePoints(this.getLifePoints() + 5);
        System.out.println(this.getName() + "healed itself, current lifePoints: " + this.getLifePoints());
    }

    @Override
    public void attackWithWeapon(Character target) {
        if (this.weapon != null) {
            System.out.println(this.getName() + " attacks " + target.getName() + " using a " + this.weapon.getName());
            target.takeDamage(this.getBaseDamage() + this.weapon.getDamage());
        } else {
            System.out.println(this.getName() + " attacks " + target.getName() + " using it's bare hands");
            target.takeDamage(this.getBaseDamage());
        }
    }
}
