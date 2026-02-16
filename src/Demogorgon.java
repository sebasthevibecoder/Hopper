public class Demogorgon
        extends CharacterBase
        implements fighter{
    private int dientes;


    public Demogorgon(String name, int age, int hp,int dientes) {
        super(name, age, hp);
        this.dientes = dientes;
    }


    @Override
    public int attack() {
        return 19;
    }


    @Override
    public void battleCry() {
        System.out.println("SCREEEEECH");
    }


    @Override
    public String getName() {
        return super.getName();
    }


    @Override
    public boolean isAlive() {
        return super.isAlive();
    }
}
