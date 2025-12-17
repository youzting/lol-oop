public class Ashe extends Champion implements AdChampion{
    public Ashe(){
        super(
                       "애쉬",
        GameConstants.ASHE_LEVEL,
        GameConstants.ASHE_BASE_HP,
        GameConstants.ASHE_BASE_AD,
        GameConstants.ASHE_BASE_DEF
                );
    }
    @Override
    public void useQ(Champion target) {
            System.out.println(getName() + "의 궁사의 집중(Q)");
            target.takeDamage(getAttackDamage() * 2);
    }

    public void useW(Champion target) {
        System.out.println(getName() + "일제 사격(W)");
        target.takeDamage(getAttackDamage() + 15);
    }
    @Override
    public void useE(Champion target) {
        System.out.println(getName() + "의 매 날리기(E)");
        target.takeDamage(getAttackDamage() + 30);

    }
    @Override
    public void useR(Champion target) {
        System.out.println(getName() + "의 마법의 수정화살(R)");
        target.takeDamage(getAttackDamage() + 50);
        target.stunTurn(1);

    }
    @Override
    public void passive(Champion target) {
        doubleAt(target);
    }

    @Override
    public void doubleAt(Champion target){
        System.out.println(getName()+"평타 2대");
        target.takeDamage(getAttackDamage());
        target.takeDamage(getAttackDamage());
    }

}
