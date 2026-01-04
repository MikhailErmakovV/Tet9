package com.example.tet9;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;

import static com.example.tet9.Controller.current_fig;

//1 - o
//2 - j
//3 - s
//4 - l
//5 - t
//6 - i
//7 - z
public class Figure {
    public static String txtt = "Вы побили мировой рекорд! Но к сожалению на экране слишком мало места, чтобы он стал больше. \n" +
            "Играйте заново.";
    public static int type;
    public static int x_1, x_2, x_3, x_4, y_1, y_2, y_3, y_4;
    public static boolean is_right(){
        if ((y_1==9)||(y_2==9)||(y_3==9)||(y_4==9)) return false;
        if (not_cord(x_1,y_1+1) && Board.board[x_1][y_1+1]!=0) return false;
        if (not_cord(x_2,y_2+1) && Board.board[x_2][y_2+1]!=0) return false;
        if (not_cord(x_3,y_3+1) && Board.board[x_3][y_3+1]!=0) return false;
        if (not_cord(x_4,y_4+1) && Board.board[x_4][y_4+1]!=0) return false;
        return true;
    }
    public static boolean is_left(){
        if ((y_1==0)||(y_2==0)||(y_3==0)||(y_4==0)) return false;
        if (not_cord(x_1,y_1-1) && Board.board[x_1][y_1-1]!=0) return false;
        if (not_cord(x_2,y_2-1) && Board.board[x_2][y_2-1]!=0) return false;
        if (not_cord(x_3,y_3-1) && Board.board[x_3][y_3-1]!=0) return false;
        if (not_cord(x_4,y_4-1) && Board.board[x_4][y_4-1]!=0) return false;
        return true;
    }
    public static boolean is_down(){
        if ((x_1==19)||(x_2==19)||(x_3==19)||(x_4==19)) return false;
        if (not_cord(x_1+1,y_1) && Board.board[x_1+1][y_1]!=0) return false;
        if (not_cord(x_2+1,y_2) && Board.board[x_2+1][y_2]!=0) return false;
        if (not_cord(x_3+1,y_3) && Board.board[x_3+1][y_3]!=0) return false;
        if (not_cord(x_4+1,y_4) && Board.board[x_4+1][y_4]!=0) return false;
        return true;
    }
    public static boolean not_cord(int x,int y){
        if (x==x_1 && y==y_1) return false;
        if (x==x_2 && y==y_2) return false;
        if (x==x_3 && y==y_3) return false;
        if (x==x_4 && y==y_4) return false;
        return true;
    }
    public static void make_cor(){
        switch (type){
            case 1:
                x_1=0;
                y_1=4;
                x_2=0;
                y_2=5;
                x_3=1;
                y_3=4;
                x_4=1;
                y_4=5;
                break;
            case 2:
                x_1=0;
                y_1=5;
                x_2=1; //центр
                y_2=5;
                x_3=2;
                y_3=5;
                x_4=2;
                y_4=4;
                break;
            case 3:
                x_1=0;
                y_1=4;
                x_2=1; //центр
                y_2=4;
                x_3=1;
                y_3=5;
                x_4=2;
                y_4=5;
                break;
            case 4:
                x_1=0;
                y_1=4;
                x_2=1; //центр
                y_2=4;
                x_3=2;
                y_3=4;
                x_4=2;
                y_4=5;
                break;
            case 5:
                x_1=0;
                y_1=4;
                x_2=1; //центр
                y_2=4;
                x_3=2;
                y_3=4;
                x_4=1;
                y_4=5;
                break;
            case 6:
                x_1=0;
                y_1=5;
                x_2=1; //центр
                y_2=5;
                x_3=2;
                y_3=5;
                x_4=3;
                y_4=5;
                break;
            case 7:
                x_1=0;
                y_1=5;
                x_2=1; //центр
                y_2=5;
                x_3=1;
                y_3=4;
                x_4=2;
                y_4=5;
                break;
        }
    }
    public static void set(){
        if (Controller.score==99_999){
            JOptionPane.showMessageDialog(null, txtt, "Тетрис", JOptionPane.INFORMATION_MESSAGE);
            View.condition = false;
            for (int a=0;a<20;a++){
                for (int b=0;b<10;b++){
                    Board.board[a][b]=0;
                }
            }
            Figure.type=current_fig;
            Figure.make_cor();
            View.condition = true;
            Controller.score=0;
        }
        Board.board[x_1][y_1] = type;
        Board.board[x_2][y_2] = type;
        Board.board[x_3][y_3] = type;
        Board.board[x_4][y_4] = type;
    }
    public static void turn(){
        int x_1n,x_2n,x_3n,x_4n,y_1n,y_2n,y_3n,y_4n;
        x_1n=x_2n=x_3n=x_4n=y_1n=y_2n=y_3n=y_4n=0;
        int x_1nn, x_2nn, x_3nn, x_4nn, y_1nn, y_2nn, y_3nn, y_4nn;
        x_1n = x_1-x_2;
        y_1n = y_1-y_2;
        x_2n = x_2-x_2;
        y_2n = y_2-y_2;
        x_3n = x_3-x_2;
        y_3n = y_3-y_2;
        x_4n = x_4-x_2;
        y_4n = y_4-y_2;

        x_1nn = -y_1n;
        y_1nn = x_1n;
        x_2nn = -y_2n;
        y_2nn = x_2n;
        x_3nn = -y_3n;
        y_3nn = x_3n;
        x_4nn = -y_4n;
        y_4nn = x_4n;

        x_1nn -= x_1n;
        y_1nn -= y_1n;
        x_2nn -= x_2n;
        y_2nn -= y_2n;
        x_3nn -= x_3n;
        y_3nn -= y_3n;
        x_4nn -= x_4n;
        y_4nn -= y_4n;

        int x_1f = x_1;
        int x_2f = x_2;
        int x_3f = x_3;
        int x_4f = x_4;
        int y_1f = y_1;
        int y_2f = y_2;
        int y_3f = y_3;
        int y_4f = y_4;
        x_1f += x_1nn + 1;
        x_2f += x_2nn + 1;
        x_3f += x_3nn + 1;
        x_4f += x_4nn + 1;
        y_1f += y_1nn;
        y_2f += y_2nn;
        y_3f += y_3nn;
        y_4f += y_4nn;
        if ( ((-1<x_1f)&&(20>x_1f))&&((-1<x_2f)&&(20>x_2f))&&((-1<x_3f)&&(20>x_3f))&&((-1<x_4f)&&(20>x_4f)) &&
                ((-1<y_1f)&&(10>y_1f))&&((-1<y_2f)&&(10>y_2f))&&((-1<y_3f)&&(10>y_3f))&&((-1<y_4f)&&(10>y_4f))) {

            boolean cond = true;
            if (not_cord(x_1f,y_1f)&&Board.board[x_1f][y_1f]!=0) cond = false;
            else if (not_cord(x_2f,y_2f)&&Board.board[x_2f][y_2f]!=0) cond = false;
            else if (not_cord(x_3f,y_3f)&&Board.board[x_3f][y_3f]!=0) cond = false;
            else if (not_cord(x_4f,y_4f)&&Board.board[x_4f][y_4f]!=0) cond = false;
            if (cond) {
                Board.board[x_1][y_1] = 0;
                Board.board[x_2][y_2] = 0;
                Board.board[x_3][y_3] = 0;
                Board.board[x_4][y_4] = 0;
                x_1 = x_1f;
                x_2 = x_2f;
                x_3 = x_3f;
                x_4 = x_4f;
                y_1 = y_1f;
                y_2 = y_2f;
                y_3 = y_3f;
                y_4 = y_4f;
                Figure.set();
            }
        }
    }
    public static void down(){
        Controller.score++;
        Board.board[x_1][y_1] = 0;
        Board.board[x_2][y_2] = 0;
        Board.board[x_3][y_3] = 0;
        Board.board[x_4][y_4] = 0;
        x_1++; x_2++; x_3++; x_4++;
        Board.board[x_1][y_1] = type;
        Board.board[x_2][y_2] = type;
        Board.board[x_3][y_3] = type;
        Board.board[x_4][y_4] = type;
    }
    public static void right(){
        Board.board[x_1][y_1] = 0;
        Board.board[x_2][y_2] = 0;
        Board.board[x_3][y_3] = 0;
        Board.board[x_4][y_4] = 0;
        y_1++; y_2++; y_3++; y_4++;
        Board.board[x_1][y_1] = type;
        Board.board[x_2][y_2] = type;
        Board.board[x_3][y_3] = type;
        Board.board[x_4][y_4] = type;
    }
    public static void left(){
        Board.board[x_1][y_1] = 0;
        Board.board[x_2][y_2] = 0;
        Board.board[x_3][y_3] = 0;
        Board.board[x_4][y_4] = 0;
        y_1--; y_2--; y_3--; y_4--;
        Board.board[x_1][y_1] = type;
        Board.board[x_2][y_2] = type;
        Board.board[x_3][y_3] = type;
        Board.board[x_4][y_4] = type;
    }
}
