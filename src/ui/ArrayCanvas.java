package ui;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class ArrayCanvas extends Canvas {

    public ArrayCanvas(){
        setWidth(900);
        setHeight(500);
    }

    public void drawArray(int[] arr,int active,int mid,boolean swap,boolean found){

        GraphicsContext gc = getGraphicsContext2D();

        gc.setFill(Color.web("#020617"));
        gc.fillRect(0,0,getWidth(),getHeight());

        double barWidth = getWidth()/arr.length;

        for(int i=0;i<arr.length;i++){

            double height = arr[i]*3;

            if(found && i==active){
                gc.setFill(Color.web("#22c55e"));
            }

            else if(i==active){
                gc.setFill(Color.web("#ef4444"));
            }

            else if(i==mid){
                gc.setFill(Color.web("#f59e0b"));
            }

            else{
                gc.setFill(Color.web("#60a5fa"));
            }

            gc.fillRoundRect(
                    i*barWidth,
                    getHeight()-height,
                    barWidth-4,
                    height,
                    10,
                    10
            );

            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(10));

            gc.fillText(
                    String.valueOf(arr[i]),
                    i*barWidth+barWidth/3,
                    getHeight()-height-5
            );
        }
    }

    public void drawBinaryPointers(int left,int mid,int right,int size){

        GraphicsContext gc = getGraphicsContext2D();

        double barWidth = getWidth()/size;

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(14));

        gc.fillText("L",left*barWidth+barWidth/3,20);
        gc.fillText("M",mid*barWidth+barWidth/3,35);
        gc.fillText("R",right*barWidth+barWidth/3,50);
    }
}