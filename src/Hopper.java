public class Hopper
        extends CharacterBase
        implements fighter{
    private int extraAmmo;
    public Hopper(String name, int age, int hp, int extraAmmo) {
        super(name,age,hp);
        this.extraAmmo = extraAmmo;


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
        return 10;
    }


    @Override
    public void battleCry() {
        System.out.println("Stay behind me");


    }


    @Override
    public String toString() {
        return "Hopper{" +
                "extraAmmo=" + extraAmmo +
                "} " + super.toString();
    }


}
