public class Jinx extends Champion implements AdChampion{
    public Jinx(){
        super(
                "징크스",
                GameConstants.JINX_LEVEL,
                GameConstants.JINX_BASE_HP,
                GameConstants.JINX_BASE_AD,
                GameConstants.JINX_BASE_DEF
        );
    }
    @Override
    public void useQ(Champion target) {
        System.out.println(getName() + "의 휘릭휘릭(Q)");
        target.takeDamage(getAttackDamage() * 2);
    }

    public void useW(Champion target) {
        System.out.println(getName() + "빠직(W)");
        target.takeDamage(getAttackDamage() + 15);
    }
    @Override
    public void useE(Champion target) {
        System.out.println(getName() + "의 와작 와작 뻥(E)");
        target.takeDamage(getAttackDamage() + 30);

    }
    @Override
    public void useR(Champion target) {
        System.out.println(getName() + "의 초강력 초토화 로켓(R)");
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
