public class Main {
    public static void main(String[] args) {
        Champion aatrox = new Aatrox();
        Champion irelia = new Irelia();
        Champion ashe = new Ashe();
        Champion jinx = new Jinx();
        System.out.println("시작");

        Team<Champion> blue = new Team<>("블루");
        Team<Champion> red = new Team<>("레드");
        blue.addChampion(irelia);
        blue.addChampion(ashe);
        red.addChampion(aatrox);
        red.addChampion(jinx);


        Battle.oneVSone(blue, red);
        System.out.println("총 전투 발생 횟수: " + Champion.getBattleCount());


    }
}