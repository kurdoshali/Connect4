import java.io.*;
import java.net.Socket;
import java.awt.Component;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import javax.swing.*;

public class Connect4ClientNetworking {
    private Socket socket;
    private BufferedReader br;
    private PrintWriter pw;
    private boolean connected;
    private Connect4ClientGUI gui;

    public Connect4ClientNetworking(String IP_Address, int port, Connect4ClientGUI gui) throws IOException {
        this.gui = gui;

        try {
            socket = new Socket(IP_Address, port);
            pw = new PrintWriter(socket.getOutputStream(), true);
            br = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        } catch (IOException e) {

        }
        ReadingThread rd = new ReadingThread();
        rd.start();
    }

    public boolean isConnected() {
        return connected;
    }

    public void disconnect() {
        try {
            pw.close();
            br.close();
            socket.close(); 

        } catch (IOException e) {

        }
    }

    public void writeMove(int col) {
        pw.println(col);
        pw.flush();
    }

    private class ReadingThread extends Thread {

        public void run() {
            try {
                while (true) {
                    String msg = br.readLine();
                    
                    if (msg == null) {
                        connected = false;
                        disconnect();
                        
                        return;
                    }
                    else {
                        int col = Integer.parseInt(msg);
                        
                        gui.makeMove(col);
                        // gui.color(col);

                    }



                }

            } catch (IOException e) {
                System.out.println("Reading Thread error");
            }
        }
    }
}
