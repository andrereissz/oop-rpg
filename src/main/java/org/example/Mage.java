package org.example;

import org.example.interfaces.MagicAttacker;

import java.util.HashMap;

public class Mage extends Character implements MagicAttacker {

    private HashMap<String, Integer> skills;

    public Mage(String name, int lifePoints, int level) {
        super(name, lifePoints, level);
        this.skills = new HashMap<String, Integer>();
    }

    public HashMap<String, Integer> getSkills() {
        return skills;
    }

    public void learnSkill(String skillName, int skillDamage) {
        this.skills.put(skillName, skillDamage);
    }

    @Override
    public void attackWithMagic(Character target, String skillName) {
        if(!this.skills.containsKey(skillName)) {
            System.out.println("This character does not know how to cast " + skillName);
        } else {
            int skillDamage = this.skills.get(skillName);
            target.takeDamage(skillDamage);
        }
    }
}
