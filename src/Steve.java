public class Steve
        extends CharacterBase
        implements fighter {
    private int peines;

    public Steve(String name, int age, int hp, int peines) {
        super(name, age, hp);
        this.peines = peines;
    }


    @Override
    public String getName() {
        return super.getName();
    }


    @Override
    public boolean isAlive() {
        return super.isAlive();
    }


    @Override
    public int attack() {
        return 11;
    }


    @Override
    public void battleCry() {
        System.out.println("Harrington´s got this");


    }


    public void swingBat() {
        System.out.println("Steve swings the bat!");
    }
}