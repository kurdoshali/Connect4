import java.io.*;
import java.net.*;
import java.util.*;

import javax.swing.*;

public class Connect4Server {
    private ServerSocket serverSock;
    private Connect4ConnectedClient player1;
    private Connect4ConnectedClient player2;

    private int turn;
    private int turn2;

    public static void main(String[] args) {
        int port = Integer.parseInt(args[0]);
        Connect4Server server = new Connect4Server(port);
        server.serve();
    }

    public Connect4Server(int port) {
        try {
            serverSock = new ServerSocket(port);


        } catch (IOException e) {
            System.out.println("server constructor error");
        }
    }

    public void serve() {
        while (true) {
            try {
                Socket player1Socket = serverSock.accept();
                player1 = new Connect4ConnectedClient(player1Socket);
                player1.start();
                
                Socket player2Socket = serverSock.accept();
                player2 = new Connect4ConnectedClient(player2Socket);
                player2.start();
                

            } catch (IOException e) {
                System.out.println("serve error");
            }
        }
    }

    public synchronized void enqueueMove(int col, Connect4ConnectedClient player) {
        // if (player == player1) {
        //     System.out.println("enqueue: " + col);
        //     player2.sendMessage(col);
        // }
        // else {
        //     System.out.println("enqueue2: " + col);
        //     player1.sendMessage(col);

        // }
        if (player == player1) {
            turn++;
        }
        else {
            turn = 0;
        }

        if (player == player2) {
            turn2++;
        }
        else {
            turn2 = 0;
        }
        
        if (turn < 2 && turn2 < 2) {
            
            player1.sendMessage(col);
            player2.sendMessage(col);
        }
        

    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    private class Connect4ConnectedClient extends Thread {
        Socket socket;
        BufferedReader br;
        PrintWriter pw;
        

        public Connect4ConnectedClient(Socket socket) {
            
            try {

                this.socket = socket;
                pw = new PrintWriter(socket.getOutputStream());
                br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                
            
            } catch (IOException e) {
                System.out.println("95 error");
            }
        }

        public void run() {
            try {
                while (true) {
                    String msg = br.readLine();
                    
                    if (msg == null) {
                        break;
                    }
                    int col = Integer.parseInt(msg);
                    enqueueMove(col, this);

                }
                
            } catch (IOException e) {
                System.out.println("run error");
            }
        }

        public void sendMessage(int col) {
            
            pw.println(col);
            pw.flush();
        }

        public boolean isValid() {
            return true;
        }
    }

}
