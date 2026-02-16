import java.util.ArrayList;
import java.util.Objects;


public abstract class CharacterBase
implements  Ordenamiento{
    private String name;
    private int age;
    private int hp;
    private int danyo;
    protected String idPrimaryKey;

    public void setIdPrimaryKey(String idPrimaryKey){
        this.idPrimaryKey=idPrimaryKey;
    }

    public CharacterBase(String name, int age, int hp) {
        this.name = name;
        this.age = age;
        this.hp = hp;
    }

    public int getDanyo() {
        return danyo;
    }
    public void setDanyo(int danyo) {
        this.danyo = danyo;
    }

    @Override
    public String toString() {
        return "CharacterBase{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", hp=" + hp +
                '}';
    }


    public String getName(){
        return name;
    }


    public boolean isAlive(){
        return hp > 0;
    }


    public int receiveDmg(int dmg){
        int ñ;
        if((hp - dmg) <= 0){
            hp = 0;
            return hp;
        }
        else{
            ñ = (hp - dmg);
            hp = ñ;
            return hp;
        }
    }


    public void setName(String name) {
        this.name = name;
    }


    public int getAge() {
        return age;
    }


    public void setAge(int age) {
        this.age = age;
    }


    public int getHp() {
        return hp;
    }


    public void setHp(int hp) {
        this.hp = hp;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CharacterBase that = (CharacterBase) o;
        return age == that.age && Objects.equals(name, that.name);
    }


    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    public abstract String getIdPrimaryKey();
}
