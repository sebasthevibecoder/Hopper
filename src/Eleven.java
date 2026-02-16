public class Eleven
        extends CharacterBase
        implements fighter{
    private int tomates;
    public Eleven(String name, int age, int hp,int tomates) {
        super(name, age, hp);
        this.tomates = tomates;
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
        return 18;
    }
    @Override
    public String getIdPrimaryKey() {
       return super.idPrimaryKey()
    }


    @Override
    public void battleCry() {
        System.out.println("I can do it");


    }


    public void useTelekinesis(){
        System.out.println("Eleven uses Telekinesis!");
    }
}


