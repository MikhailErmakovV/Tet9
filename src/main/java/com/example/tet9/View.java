package com.example.tet9;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import javax.swing.*;
import java.awt.geom.IllegalPathStateException;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Timer;
import java.util.TimerTask;

import static com.example.tet9.Controller.score;
import static com.example.tet9.Controller.world;


public class View extends Application{
    Color[] colors = {Color.YELLOW,Color.BLUE,Color.GREEN,Color.ORANGE,Color.PURPLE,Color.LIGHTBLUE,Color.RED};
    public static boolean condition = true;
    public static void main(String[] args){
        launch(args);
    }
    public void init() throws IOException {
        Path filepath = Paths.get("c:\\Tetrisme\\world.txt");
        if (Files.exists(filepath)){
            try (FileChannel fChan = (FileChannel)
                    Files.newByteChannel(Paths.get("c:\\Tetrisme\\world.txt"),
                            StandardOpenOption.CREATE,
                            StandardOpenOption.READ)){
                ByteBuffer buffer = ByteBuffer.allocate(4);
                fChan.read(buffer);
                buffer.flip();
                world = buffer.getInt();
            }
        } else {
            Files.createDirectory(Paths.get("c:\\Tetrisme"));
            try (FileChannel fChan = (FileChannel)
                Files.newByteChannel(Paths.get("c:\\Tetrisme\\world.txt"),
                        StandardOpenOption.CREATE,
                        StandardOpenOption.WRITE)){
                ByteBuffer buffer = ByteBuffer.allocate(4);
                buffer.putInt(0);
                buffer.rewind();
                fChan.write(buffer);
            }
        }
        Thread thread = new Thread((Runnable) new Controller());
        thread.start();
    }
    public void start(Stage stage) {
        stage.setTitle("Тетрис");
        FlowPane rootNode = new FlowPane();
        stage.setResizable(false);
        Scene myScene = new Scene(rootNode,300,438);
        stage.setScene(myScene);
        Label myLabel = new Label("              ТЕТРИС");
        myLabel.setFont(new Font(26));
        rootNode.getChildren().add(myLabel);
        Canvas myCanvas = new Canvas(300,400);
        GraphicsContext gc = myCanvas.getGraphicsContext2D();

        myScene.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent keyEvent) {
                if (condition) {
                    if (keyEvent.getCode().toString() == "LEFT") {
                        if (Figure.is_left()) Figure.left();
                    }
                    if (keyEvent.getCode().toString() == "RIGHT") {
                        if (Figure.is_right()) {
                            Figure.right();
                        }
                    }
                    if (keyEvent.getCode().toString() == "DOWN") {
                        if (Figure.is_down()) Figure.down();
                    }
                    if (keyEvent.getCode().toString() == "UP") {
                        Figure.turn();
                    }
                    if (keyEvent.getCode().toString() == "Q") {
                        System.exit(0);
                    }
                    if (keyEvent.getCode().toString() == "ENTER") {
                        score = 0;
                        Controller.speed = 500;
                        View.condition = false;
                        for (int a=0;a<20;a++){
                            for (int b=0;b<10;b++){
                                Board.board[a][b]=0;
                            }
                        }
                        Figure.type=Controller.current_fig;
                        Figure.make_cor();
                        View.condition = true;
                    }
                }
            }
        });

        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                myCanvas.getGraphicsContext2D().clearRect(0, 0, myCanvas.getWidth(), myCanvas.getHeight());
                gc.strokeRect(0,0,200,400);
                for (int a=1;a<10;a++){
                    gc.strokeLine(20*a,0,20*a,400);
                }
                for (int a=1;a<20;a++){
                    gc.strokeLine(0,20*a,200,20*a);
                }
                for (int a = 0;a<20;a++){
                    for (int b=0;b<10;b++){
                        if (Board.board[a][b]>0){
                            gc.setFill(colors[Board.board[a][b]-1]);
                            gc.fillRect(b*20, a*20, 20, 20);
                        }
                    }
                }
                switch (Controller.next_fig) {
                    case 1 -> {
                        gc.setFill(colors[0]);
                        gc.fillRect(230, 0, 40, 40);
                    }
                    case 2 -> {
                        gc.setFill(colors[1]);
                        gc.fillRect(220, 0, 20, 40);
                        gc.fillRect(220, 20, 60, 20);
                    }
                    case 3 -> {
                        gc.setFill(colors[2]);
                        gc.fillRect(240, 0, 40, 20);
                        gc.fillRect(220, 20, 40, 20);
                    }
                    case 4 -> {
                        gc.setFill(colors[3]);
                        gc.fillRect(260, 0, 20, 40);
                        gc.fillRect(220, 20, 60, 20);
                    }
                    case 5 -> {
                        gc.setFill(colors[4]);
                        gc.fillRect(240, 0, 20, 40);
                        gc.fillRect(220, 20, 60, 20);
                    }
                    case 6 -> {
                        gc.setFill(colors[5]);
                        gc.fillRect(210, 10, 80, 20);
                    }
                    case 7 -> {
                        gc.setFill(colors[6]);
                        gc.fillRect(220, 0, 40, 20);
                        gc.fillRect(240, 20, 40, 20);
                    }
                }
                gc.setFill(Color.BLACK);
                gc.setFont(new javafx.scene.text.Font("Arial", 10));
                gc.fillText("Нажмите Q, \nчтобы выйти", 201, 50);
                gc.fillText("Нажмите Enter,\nчтобы начать заново", 201, 80);
                gc.fillText("Личный record: "+world, 201, 110);
                gc.save();
                gc.restore();
                gc.setStroke(javafx.scene.paint.Color.BLACK);
                gc.setFont(new javafx.scene.text.Font("Arial", 100));
                gc.save();
                gc.translate(300, 200);
                gc.rotate(-90);
                gc.strokeText(String.valueOf(score), -200, -15);
                gc.restore();
            }
        };
        Timer timer = new Timer();

        timer.scheduleAtFixedRate(task,0,100);
        rootNode.getChildren().addAll(myCanvas);
        stage.show();
    }
    public void stop(){
        JOptionPane.showMessageDialog(null, "Рекордд хранится по адресу: " +
                "c:\\Program Files\\Tetrisme\\World.txt", "Тетрис", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }
}
