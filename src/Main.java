//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        //TIP 캐럿을 강조 표시된 텍스트에 놓고 <shortcut actionId="ShowIntentionActions"/>을(를) 누르면
        // IntelliJ IDEA이(가) 수정을 제안하는 것을 확인할 수 있습니다.
        Champion aatrox = new Aatrox();
        Champion irelia = new Irelia();
        System.out.println("시작");



        while(true) {
            double r = Math.random();
            double c = Math.random();
           if(!aatrox.isDead() && aatrox.canMove()) {
               if (r < 0.1) {
                   aatrox.passive(irelia);
               }else if (r < 0.5) {
                   aatrox.basicAttack(irelia);
               } else if (r < 0.63) {
                   aatrox.useQ(irelia);
               } else if (r < 0.76) {
                   aatrox.useW(irelia);
               } else if (r < 0.89) {
                   aatrox.useE(irelia);
               } else if (r < 0.9) {
                   aatrox.useR(irelia);
               }

           }
           if(!irelia.isDead() && irelia.canMove()) {
               if (c < 0.1) {
                   irelia.passive(aatrox);
               } else if (c < 0.5) {
                   irelia.basicAttack(aatrox);
               } else if (c < 0.63) {
                   irelia.useQ(aatrox);
               } else if (c < 0.76) {
                   irelia.useW(aatrox);
               } else if (c < 0.89) {
                   irelia.useE(aatrox);
               } else if (c < 0.9) {
                   irelia.useR(aatrox);
               }


           }

            if (aatrox.isDead()) {
                if (!aatrox.resurrect()) break;
            }
            if (irelia.isDead()) {
                if (!irelia.resurrect()) break;
            }
            System.out.println("총 전투 발생 횟수: " + Champion.getBattleCount());

        }
    }
}