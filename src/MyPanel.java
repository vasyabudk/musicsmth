import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferStrategy;
import java.util.ArrayList;

public class MyPanel extends JFrame implements MouseListener  ,KeyEventDispatcher{ // наследуемся от базовой панели

    ArrayList<ArrayList<Pixel>> wsq = new ArrayList<>();
    Pixel pixel = new Pixel(0,0);
    long ltime=0;
    long time;
    int keyCode;
    long  dtime;


    String typeOfEvent = new String();
    Player player=new Player();

    ArrayList<lineAttack> line = new ArrayList<>();
    public MyPanel(Player player2) {
        addMouseListener(this);

        player=player2;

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
        for(int i=0;i<line.size();i++){
        line.get(i).wsq=wsq;
        line.get(i).Update();
        }
        player.Move(keyCode,dtime,typeOfEvent);
        player.Draw(wsq);
        if(Math.random()>=0.8){line.add(new lineAttack(player,(int) (Math.random()*2+1),(int) (Math.random()*1000)));}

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
        if(e.getID() == KeyEvent.KEY_RELEASED)
        {typeOfEvent="0";}

        if (e.getID() == KeyEvent.KEY_PRESSED) {
            typeOfEvent = "pressed";
            keyCode = e.getKeyCode();

        }
        return false;
    }
}
