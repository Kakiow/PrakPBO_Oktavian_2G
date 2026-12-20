package Jobsheet9;

public class WalkingZombie extends Zombie {
    public WalkingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        switch (level) {
            case 1:
                health += health * 10 / 100;
                break;
            case 2:
                health += health * 30 / 100;
                break;
            case 3:
                health += health * 40 / 100;
                break;
        }
        health = Math.min(health, 100);
    }

    @Override
    public void destroyed() {
        health -= health * 20 / 100;
    }

    @Override
    public String getZombieInfo() {
        return "Walking Zombie Data =  " + super.getZombieInfo();
    }
}
