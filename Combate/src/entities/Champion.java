package entities;

public class Champion {

    private String name;
    private int life;
    private int attack;
    private int armor;

    public Champion() {

    }

    public Champion(String name, int life, int attack, int armor) {
        this.name = name;
        this.life = life;
        this.attack = attack;
        this.armor = armor;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setLife(int life) {
        this.life = life;
    }

    public int getLife() {
        return life;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getAttack() {
        return attack;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    public int getArmor() {
        return armor;
    }

    public void takeDamage(Champion enemy) {
        if (this.armor >= enemy.attack) {
            this.life -= 1;
        } else {
            this.life += armor - enemy.attack;
        }
        if (this.life < 0) {
            this.life = 0;
        }
    }

    public String status() {
        String mensage = String.format("%s: %d de vida", name, life);
        if (life == 0) {
            mensage = String.format("%s: %d de vida (morreu)", name, life);
        }
        return mensage;
    }
}
