public class Aatrox extends Champion implements MeleeChampion{

    public Aatrox() {
        super(
                "아트록스",
                GameConstants.AATROX_LEVEL,
                GameConstants.AATROX_BASE_HP,
                GameConstants.AATROX_BASE_AD,
                GameConstants.AATROX_BASE_DEF
        );
    }
    public double crit = 0.2;
    @Override
    public void useQ(Champion target) {
        for(int i=1;i<4;i++)
        {
            boolean critck = Math.random() < crit;


            if (critck) {
                System.out.println(getName() + "의 다르킨의 검(Q" + i + ")");
                System.out.println("끝거리 치명타");
                target.takeDamage(getAttackDamage() + 20);
            } else {
                System.out.println(getName() + "의 다르킨의 검(Q" + i + ")");
                target.takeDamage(getAttackDamage() + 10);
            }

            if (isDead()) {
                return;
            }
            if (target.isDead()) {
                return;
            }
        }


    }
    @Override
    public void useW(Champion target) {
        crit += 0.1;
        System.out.println(getName() + "의 지옥사슬(W)");
        target.takeDamage(getAttackDamage() + 15);

    }
    @Override
    public void useE(Champion target) {
        System.out.println(getName() + "의 파멸의 돌진(E)");
        int heal = target.takeDamage(getAttackDamage() + 20);
        lifeSteal(heal /2);
    }
    @Override
    public void useR(Champion target) {
        System.out.println(getName() + "의 세계의 종결자(R)");

        int heal = target.takeDamage(getAttackDamage() + 80);
        lifeSteal(heal);

    }

    @Override
    public void passive(Champion target) {
        dash(target);
    }

    @Override
    public void dash(Champion target){
        System.out.println(getName()+"돌진");
        target.takeDamage(getAttackDamage()+40);
    }
}
