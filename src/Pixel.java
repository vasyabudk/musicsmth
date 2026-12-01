import java.awt.*;
import java.util.ArrayList;

public class Pixel {
    int x;
    int y;

    ArrayList<Double> color= new ArrayList<>();
    double colorPlayer=0;
    double light = 0;
    double AttackRed=0;

    // size=5x5

    Pixel(int gx,int gy){
        x=gx;
        y=gy;

        if(40<=gx   &&  1500>=gx && 70<=gy && 860>=gy){
                    //rgb(64, 75, 98);

                color.add( Math.random()*5+69);
                color.add(Math.random()*5   +70);
                color.add(Math.random()*5   +94);
        }
        else {

            color.add(0.0);
            color.add(0.0);
            color.add(0.0);
        }



    }

    Color Compute(){
                    //rgb(237, 87, 97);
            return new Color((int) Math.floor(Math.min(255, color.get(0) + light*1.1+colorPlayer/100*237+AttackRed)),
                    (int) Math.floor(Math.min(255, color.get(1) + light+colorPlayer/100*87)),
                    (int) Math.floor(Math.min(255, color.get(2) + light+colorPlayer/100*97)));


    }
    void Update(){
        light*=0.85;
        light=Math.max(0,light-2);
        AttackRed=0;
        if(light<0){light=0;}
        colorPlayer*=0.75;
        colorPlayer=Math.max(0,colorPlayer-1);
        if(colorPlayer<0){colorPlayer=0;}

    }



}
