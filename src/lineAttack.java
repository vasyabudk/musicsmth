import java.util.ArrayList;

public class lineAttack {
    Player player = new Player();
    int type;
    int cord;
    long time =System.currentTimeMillis();
    long ltime =System.currentTimeMillis();
    long timer =0 ;
    ArrayList<ArrayList<Pixel>> wsq = new ArrayList<>();

    lineAttack(Player player1 , int typed ,int cordd){
        type=typed;
        player=player1;
        cord=cordd;
    }

    void Update(){
        ltime=time;
        time=System.currentTimeMillis();
        timer-=ltime-time;
        if(timer>=1000&&type!=0){
            Attack();
        }
        if(type==1){
            //hor


            for(int i=8;i<=300;i++){
                for(int j = Math.max(14,cord/5-6); j<=Math.min(172,cord/5+6); j++){

                    wsq.get(i).get(j).AttackRed=Math.max(Math.min(100,0.1*(timer)),wsq.get(i).get(j).AttackRed);

                }
            }

        }
        if(type==2){
            //ver


            for(int i=14;i<=172;i++){
                for(int j = Math.max(8,cord/5-6); j<=Math.min(300,cord/5+6); j++){

                    wsq.get(j).get(i).AttackRed=Math.max(Math.min(100,0.1*(timer)),wsq.get(j).get(i).AttackRed);


                }
            }

        }

            }
    void Attack(){
        if(type==1){
        for(int i=8;i<=300;i++){
            for(int j=Math.max(14,cord/5-6);j<=Math.min(860/5,cord/5+6);j++){
                type=0;
                wsq.get(i).get(j).light+= Math.sqrt(7-Math.abs(cord / 5 - j))*355;



            }}
            if(player.y+3>=Math.max(14,cord/5-6) && player.y<=Math.min(860/5,cord/5+6)){player.hp-=1;
                System.out.println(player.hp);}}




        if(type==2){
            for(int i=14;i<=172;i++){
                for(int j=Math.max(8,cord/5-6);j<=Math.min(300,cord/5+6);j++){
                    type=0;
                    wsq.get(j).get(i).light+= Math.sqrt(7-Math.abs(cord / 5 - j))*355;
                }}
            if(player.x+3>=Math.max(8,cord/5-6) && player.x<=Math.min(300,cord/5+6)){player.hp-=1;
                System.out.println(player.hp);}}
    }
}
