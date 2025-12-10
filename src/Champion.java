public abstract class Champion {
    private String name;
    private int level;
    private int hp;
    private int attackDamage;
    private int defence;
    private boolean stun = false;
    private int stunturn = 0;
    private int buffTurn =0;
    private int buffDefence = 0;



    public Champion(String name, int level, int hp, int attackDamage, int defence) {
        this.name = name;
        this.level = level;
        this.hp = hp;
        this.attackDamage= attackDamage;
        this.defence = defence;
    }

    public String getName() {
        return name;
    }
    public int getLevel() {
        return level;
    }
    public int getHp() {
        return hp;
    }

    public int getDefence() {
        return defence;
    }

    public void addDefence(int amount) {
        defence += amount
        ;
        System.out.println(name+"의 방어력이"+amount+"만큼 상승");
    }

    public boolean isStun() {
        return stun;
    }

    public void stunTurn(int turn) {
        this.stun = true;
        this.stunturn = turn;
        System.out.println(name+"이(가)"+turn+"턴 만큼 기절");
    }

    public boolean cantMove(){
        if(!stun){
            return true;
        }
        System.out.println(name+"기절상태 입니다.");
        stunturn--;
        if(stunturn<=0){
            stun = false;
            System.out.println(name+"기절해제");
        }
        return false;
    }



    public int takeDamage(int damage) {
        int actualDamage = damage - defence;
        if (actualDamage < 0) {
            actualDamage = 0;
        }
        hp -= actualDamage;

        if (hp < 0)
            hp = 0;
        System.out.println(name+"이(가) " + actualDamage+ "데미지를 받았습니다.");
        System.out.println(name+" 현재 체력"+ hp);
        System.out.println("");
        if(hp == 0){
            System.out.println(name+"사망");
        }
        return actualDamage;
    }

    public void basicAttack(Champion target) {
        System.out.println(name+ "->"+ target.name+" 기본 공격!");
        target.takeDamage(attackDamage);
    }


    public int getAttackDamage() {
        return attackDamage;
    }

    public boolean isDead() {
        return hp <=0;
    }

    public void lifeSteal(int heal) {
        hp += heal;
        if(hp > 1320) {
            hp = 1320;
        }
        System.out.println(name+"이가"+heal+"흡혈");
        System.out.println("현재체력"+hp);
    }

    @Override
    public String toString() {
        return "Champion{" +
                "name='" + name + '\'' +
                ", level=" + level +
                ", hp=" + hp +
                ", attackDamage=" + attackDamage +
                ", defence=" + defence +
                '}';
    }

    public abstract void useQ(Champion target);
    public abstract void useW(Champion target);
    public abstract void useE(Champion target);
    public abstract void useR(Champion target);

    public abstract void passive(Champion target);


}
