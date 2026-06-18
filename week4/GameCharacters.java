package week4;

class GameCharacter {
    String n;

    GameCharacter(String n) {
        this.n = n;
    }

    void attack() {
        System.out.println("Attack");
    }
}

class Warrior extends GameCharacter {

    Warrior(String n) {
        super(n);
    }

    @Override
    void attack() {
        System.out.println(n + " attacks with sword");
    }
}

class Archer extends GameCharacter {
    int ac;

    Archer(String n, int ac) {
        super(n);
        this.ac = ac;
    }

    @Override
    void attack() {
        System.out.println(n + " shoots arrow");
    }
}

class Mage extends GameCharacter {
    int m;

    Mage(String n, int m) {
        super(n);
        this.m = m;
    }

    @Override
    void attack() {
        System.out.println(n + " casts spell");
    }
}

public class GameCharacters {
    public static void main(String[] args) {

        GameCharacter g1 = new Warrior("Arlon");
        GameCharacter g2 = new Archer("Wasd", 30);
        GameCharacter g3 = new Mage("kaiser", 100);

        g1.attack();
        g2.attack();
        g3.attack();
    }
}