package com.example.tet9;
import javax.swing.JOptionPane;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class Controller implements Runnable{
    public static int current_fig=1;
    public static int next_fig=1;
    public static int world=0;
    public static int score=0; //99_999 - max
    public static int speed = 500;
    int maxValue = 7;
    int minValue = 1;
    public static void check_layer(){
        for (int a = 0;a<20;a++){
            for (int b = 0;b<10;b++){
                if (Board.board[a][b]==0) break;
                if (b==9){
                    for (b=0;b<10;b++){
                        Board.board[a][b]=0;
                    }
                    for (; a > 0; a--) {
                        for (b = 0; b < 10; b++) {
                            Board.board[a][b] = Board.board[a - 1][b];
                        }
                    }
                    a = 0;
                    for (b = 0; b < 10; b++) {
                        Board.board[a][b] = 0;
                    }
                }
            }
        }
    }
    public void run(){
        current_fig = minValue + (int)(Math.random()*(maxValue-minValue+1));
        next_fig = minValue + (int)(Math.random()*(maxValue-minValue+1));
        Figure.type=current_fig;
        Figure.make_cor();
        for(;;) {
            Figure.set();
            if (speed>100) speed--;
            if (Figure.is_down()){
                Figure.down();
                Figure.set();
            }
            else {
                check_layer();
                Figure.type = next_fig;
                current_fig = next_fig;
                next_fig = minValue + (int)(Math.random()*(maxValue-minValue+1));
                Figure.make_cor();
                if (!Figure.is_down()) {
                    View.condition = false;
                    JOptionPane.showMessageDialog(null, "Вы проиграли", "Тетрис", JOptionPane.INFORMATION_MESSAGE);
                    if (score>world){
                        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get("c:\\Tetrisme\\world.txt"))){
                            writer.write("");
                            writer.flush();
                        } catch (IOException e) {}
                        try (FileChannel fChan = (FileChannel)
                                Files.newByteChannel(Paths.get("c:\\Tetrisme\\world.txt"),
                                        StandardOpenOption.CREATE,
                                        StandardOpenOption.WRITE)){
                            ByteBuffer buffer = ByteBuffer.allocate(4);
                            buffer.putInt(score);
                            world=score;
                            buffer.rewind();
                            fChan.write(buffer);
                        } catch (IOException e) {}
                    }
                    score=0;
                    speed=500;
                    for (int a=0;a<20;a++){
                        for (int b=0;b<10;b++){
                            Board.board[a][b]=0;
                        }
                    }
                    Figure.make_cor();
                    View.condition = true;
                }
            }
            try {
                Thread.sleep(speed);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
