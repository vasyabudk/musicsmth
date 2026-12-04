import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferStrategy;
import java.util.ArrayList;
import java.util.List;

public class MyPanel extends JFrame implements MouseListener  ,KeyEventDispatcher{ // наследуемся от базовой панели

    ArrayList<ArrayList<Pixel>> wsq = new ArrayList<>();
    Pixel pixel = new Pixel(0,0);
    long ltime=System.currentTimeMillis();
    long time=System.currentTimeMillis();
    int keyCode;
    long  dtime=0;
    long ntime=0;


    String typeOfEvent = new String();
    Player player=new Player();

    ArrayList<lineAttack> line = new ArrayList<>();

    ArrayList<ArrayList<Integer>> attackPattern= new ArrayList<>(); // type cord time


    public MyPanel(Player player2) {
        addMouseListener(this);

        player=player2;
        attackPattern.add(new ArrayList<>(List.of(1,100,1000)));
        attackPattern.add(new ArrayList<>(List.of(1,200,1100)));
        attackPattern.add(new ArrayList<>(List.of(1,300,1200)));
        attackPattern.add(new ArrayList<>(List.of(1,400,1300)));
        attackPattern.add(new ArrayList<>(List.of(1,500,1400)));
        attackPattern.add(new ArrayList<>(List.of(1,600,1500)));
        attackPattern.add(new ArrayList<>(List.of(1,700,1600)));
        attackPattern.add(new ArrayList<>(List.of(1,800,1700)));
        attackPattern.add(new ArrayList<>(List.of(1,900,1800)));
        attackPattern.add(new ArrayList<>(List.of(1,160,2000)));
        attackPattern.add(new ArrayList<>(List.of(1,260,2100)));
        attackPattern.add(new ArrayList<>(List.of(1,360,2200)));
        attackPattern.add(new ArrayList<>(List.of(1,460,2300)));
        attackPattern.add(new ArrayList<>(List.of(1,560,2400)));
        attackPattern.add(new ArrayList<>(List.of(1,660,2500)));
        attackPattern.add(new ArrayList<>(List.of(1,760,2600)));
        attackPattern.add(new ArrayList<>(List.of(1,860,2700)));
        attackPattern.add(new ArrayList<>(List.of(1,960,2800)));
        attackPattern.add(new ArrayList<>(List.of(1,100,3000)));
        attackPattern.add(new ArrayList<>(List.of(1,200,3100)));
        attackPattern.add(new ArrayList<>(List.of(1,300,3200)));
        attackPattern.add(new ArrayList<>(List.of(1,400,3300)));
        attackPattern.add(new ArrayList<>(List.of(1,500,3400)));
        attackPattern.add(new ArrayList<>(List.of(1,600,3500)));
        attackPattern.add(new ArrayList<>(List.of(1,700,3600)));
        attackPattern.add(new ArrayList<>(List.of(1,800,3700)));
        attackPattern.add(new ArrayList<>(List.of(1,900,3800)));
    }
    public void setAttackPattern(){
        //System.out.println(ntime);
        if(attackPattern.size()>0 ){
            if(attackPattern.get(0).get(2)<=ntime){
          line.add(new lineAttack(player,attackPattern.get(0).get(0),attackPattern.get(0).get(1)));
          attackPattern.remove(0);
      }}
    }


    @Override
    public void paint(Graphics g) {
        BufferStrategy bufferStrategy = getBufferStrategy();        // Обращаемся к стратегии буферизации
        if (bufferStrategy == null) {                               // Если она еще не создана
            createBufferStrategy(2);                                // то создаем ее
            bufferStrategy = getBufferStrategy();                   // и опять обращаемся к уже наверняка созданной стратегии
        }
        g = bufferStrategy.getDrawGraphics();                       // Достаем текущую графику (текущий буфер)
        g.clearRect(0, 0, getWidth(), getHeight());


        time = System.currentTimeMillis();
        dtime = time-ltime;
        ltime = time;
        ntime+=dtime;
        setAttackPattern();
        for(int i=0;i<line.size();i++){
        line.get(i).wsq=wsq;
        line.get(i).Update();
        }
        player.Move(keyCode,dtime,typeOfEvent);
        player.Draw(wsq);

        for(int i=1;i<=player.hp;i++){
            for(int x=5+i*5;x<=10+i*5;x++){
                for(int y=5;y<=10;y++){
                    wsq.get(x).get(y).colorPlayer=200+Math.random()*100;
                }
            }
        }
        for(int i=0;i<=380;i++){

            for(int j=0;j<=200;j++){

                pixel=wsq.get(i).get(j);
                g.setColor(pixel.Compute());
                if(pixel.light+pixel.colorPlayer>0 ){

                pixel.Update();}


                g.fillRect(pixel.x,pixel.y,5,5);


            }
        }

        g.dispose();                // Освободить все временные ресурсы графики (после этого в нее уже нельзя рисовать)
        bufferStrategy.show();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        for(int i=0;i<=380;i++){

            for(int j=0;j<=200;j++){
                pixel=wsq.get(i).get(j);

                if((pixel.x-e.getX())*(pixel.x-e.getX())+(pixel.y-e.getY())*(pixel.y-e.getY())<=10000){
                    pixel.light+=255-((pixel.x-e.getX())*(pixel.x-e.getX())+(pixel.y-e.getY())*(pixel.y-e.getY()))/40;
                }

            }}
    }

    @Override
    public void mousePressed(MouseEvent e) {


    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }


    @Override
    public boolean dispatchKeyEvent(KeyEvent e) {
        keyCode=e.getKeyCode();
        if(e.getID() == KeyEvent.KEY_RELEASED)
        {if(keyCode==KeyEvent.VK_A){player.a=false;}
            if(keyCode==KeyEvent.VK_S){player.s=false;}
            if(keyCode==KeyEvent.VK_W){player.w=false;}
            if(keyCode==KeyEvent.VK_D){player.d=false;}}

        if (e.getID() == KeyEvent.KEY_PRESSED) {

            if(keyCode==KeyEvent.VK_A){player.a=true;}
            if(keyCode==KeyEvent.VK_S){player.s=true;}
            if(keyCode==KeyEvent.VK_W){player.w=true;}
            if(keyCode==KeyEvent.VK_D){player.d=true;}

        }
        return false;
    }
}
