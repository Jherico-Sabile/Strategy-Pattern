import java.util.Arrays;

public class GameApp {
    public static void main(String[] args) {

        Character knight = new Character(
                new SwingSword(),
                Arrays.asList(new Shield(), new Dodge(), new CreateMagic())
        );

        Character wizard = new Character(
                new CastSpell(),
                Arrays.asList(new CreateMagic())
        );

        Character archer = new Character(
                new ShootArrow(),
                Arrays.asList(new Dodge())
        );

        knight.performAttack();
        knight.performDefense();

        wizard.performAttack();
        wizard.performDefense();

        archer.performAttack();
        archer.performDefense();
    }
}
