public class Irelia extends Champion {
    public Irelia(){
        super( "이렐리아", 6,1205, 83, 60);
    }
    @Override
    public void useQ(Champion target) {
        double reset = 0.5;
        int i= 10;

        do {

            if(isDead()) {
                return;
            }
            if(target.isDead()) {
                return;
            }

            boolean resetck = Math.random() < reset;
            System.out.println(getName() + "의 칼날 쇄도(Q)");

            target.takeDamage(getAttackDamage() + i);
            if(!resetck){
                break;
            }
            else{
                System.out.println("Q초기화");
            }
            i += 3;//Q를 재사용할때 마다 공격력 증가
        }while(true);
    }

    public void useW(Champion target) {
        System.out.println(getName() + "저항의 춤(W)");
        target.takeDamage(getAttackDamage() + 15);
        addDefence(1);
    }
    @Override
    public void useE(Champion target) {
        System.out.println(getName() + "의 쌍검난무(E)");
        target.takeDamage(getAttackDamage() + 5);
        target.stunTurn(1);
    }
    @Override
    public void useR(Champion target) {
        System.out.println(getName() + "의 선봉진격검(R)");
        target.takeDamage(getAttackDamage() + 50);
        useQ(target);
    }


}
