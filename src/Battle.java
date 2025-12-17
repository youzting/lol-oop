import java.util.List;
import java.util.Random;

public class Battle {

    private static final Random random = new Random();

    public static void oneVSone(Team<Champion> t1, Team<Champion> t2) {

        Champion c1 = randomPick(t1.getMembers());
        Champion c2 = randomPick(t2.getMembers());

        System.out.println("\n===== 1:1 전투 시작 =====");
        System.out.println(t1.getName() + "의 " + c1.getName() + " vs " +
                t2.getName() + "의 " + c2.getName());

        while(true) {

            double r = Math.random();
            double c = Math.random();
            if(!c1.isDead() && c1.canMove()) {
                if (r < 0.1) {
                    c1.passive(c2);
                }else if (r < 0.5) {
                    c1.basicAttack(c2);
                } else if (r < 0.63) {
                    c1.useQ(c2);
                } else if (r < 0.76) {
                    c1.useW(c2);
                } else if (r < 0.89) {
                    c1.useE(c2);
                } else if (r < 0.9) {
                    c1.useR(c2);
                }

            }
            if(!c2.isDead() && c2.canMove()) {
                if (c < 0.1) {
                    c2.passive(c1);
                } else if (c < 0.5) {
                    c2.basicAttack(c1);
                } else if (c < 0.63) {
                    c2.useQ(c1);
                } else if (c < 0.76) {
                    c2.useW(c1);
                } else if (c < 0.89) {
                    c2.useE(c1);
                } else if (c < 0.9) {
                    c2.useR(c1);
                }


            }

            if (c1.isDead()) {
                if (!c1.resurrect()) break;
            }
            if (c2.isDead()) {
                if (!c2.resurrect()) break;
            }

        }
    }

    private static Champion randomPick(List<? extends Champion> list) {
        return list.get(random.nextInt(list.size()));
    }
}


