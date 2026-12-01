import javax.xml.crypto.dsig.keyinfo.KeyValue;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class Player {
    int x=90;
    int y=70;
    int hp=3;

    String key = new String();



    void Draw(ArrayList<ArrayList<Pixel>> w){
        for(int i=x;i<=x+3;i++){
            for(int j=y;j<=y+3;j++){

                w.get(i).get(j).colorPlayer+=255 ;
            }
        }
    }
    void Move(int keyCode,long dtime,String type){




            if(keyCode==KeyEvent.VK_A){x-=2;}
            if(keyCode==KeyEvent.VK_D){x+=2;}
            if(keyCode==KeyEvent.VK_S){y+=2;}
            if(keyCode==KeyEvent.VK_W){y-=2;}
        if(y<=14){y=14;}//        if(40<=gx   &&  1500>=gx && 70<=gy && 860>=gy){
        if(y>= 169){y=169;}
        if(x<=8){x=8;}
        if(x>= 297){x=297;}






    }


}
