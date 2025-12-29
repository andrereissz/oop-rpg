package org.example;

public abstract class Character {
    private String name;
    private int baseDamage;
    private int lifePoints;
    private int level;

    public Character (String name, int baseDamage, int lifePoints, int level) {
        this.name = name;
        this.baseDamage = baseDamage;
        this.lifePoints = lifePoints;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public void setBaseDamage(int baseDamage) {
        this.baseDamage = baseDamage;
    }

    public int getLifePoints() {
        return lifePoints;
    }

    public void setLifePoints(int lifePoints) {
        this.lifePoints = lifePoints;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public abstract void attack(Character target);

    public final void takeDamage(int damage) {
        this.lifePoints -= damage;
        if(this.lifePoints <= 0) {
            System.out.println(this.name + " has been defeated.");
        } else {
            System.out.println(this.name + "'s remaining life points: " + this.lifePoints);
        }
    }
}
