import javax.swing.JFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOError;
import java.io.IOException;

public class Connect4ClientGUI extends JFrame{
    
    private JButton[] buttons;
    // private JTextField name;
    private JTextField ip_address;
    private JTextField port;
    // private JTextField timer;
    private JButton connection;
    private JLabel[][] board;
    private Color red = Color.RED;
    private Color yellow = Color.YELLOW;
    private Connect4ClientNetworking client;
    private Connect4Game game;

    public static void main(String args[]) {
        Connect4ClientGUI u = new Connect4ClientGUI();
        u.pack();
        u.setVisible(true);
    }

    public Connect4ClientGUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 1000);
        setLocationRelativeTo(null);
        setTitle("Connect Four");

        //setting text fields
        // name = new JTextField(5);
        ip_address = new JTextField(5);
        port = new JTextField(5);
        // timer = new JTextField(5);
        // timer.setEditable(false);
        connection = new JButton("Connect");
        game = new Connect4Game();
        //setting buttons
        //dropper action listener
        DropperActionListener d = new DropperActionListener();
        buttons = new JButton[7];
        for (int i = 0; i < 7; i++) {
            buttons[i] = new JButton("" + (i + 1));
            buttons[i].addActionListener(d);
        }

        //adding action listeners
        ConnectionActionListener c = new ConnectionActionListener();
        connection.addActionListener(c);



        //main panel
        JPanel mainPanel = new JPanel(new BorderLayout());

        //buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        for (JButton button : buttons) {
            buttonPanel.add(button);
        }

        //top panel
        JPanel tpanel = new JPanel(new FlowLayout());
        // tpanel.add(new JLabel("Timer"));
        // tpanel.add(timer);
        // tpanel.add(new JLabel("Name"));
        // tpanel.add(name); 
        tpanel.add(new JLabel("IP Adresss"));
        tpanel.add(ip_address);
        tpanel.add(new JLabel("Port"));
        tpanel.add(port);
        tpanel.add(connection);

        //board panel/bottom panel
        board = new JLabel[6][7];
        JPanel bPanel = new JPanel(new GridLayout(6, 7));
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                board[i][j] = new JLabel(" ");
                board[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK));
                bPanel.add(board[i][j]);
            }
        }

        mainPanel.add(tpanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(bPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    public void coloring(int row, int col, Color c) {
        board[row][col].setOpaque(true);
        board[row][col].setBackground(c);
        board[row][col].repaint();
        

        // if (game.currentPlayer == 'R') {
        //     board[row][col].setBackground(red);
        // }
        // else if (game.currentPlayer == 'Y') {
        //     board[row][col].setBackground(yellow);
        // }

    }

    public void color(int col) {
        int row = game.getRow(col);
        board[row][col].setOpaque(true);
        board[row][col].setBackground(red);
    }
    

    public synchronized void makeMove(int col) {
        if (game.handleMove(col)) {
            colorAll();
        }

        if (game.isWin()) {
            JOptionPane.showMessageDialog(null, "Player " + game.getPlayer() + "wins");

        }
        if (game.isDraw()) {
            JOptionPane.showMessageDialog(null, "DRAW");
        }
    }

    public void colorAll() {

        char[][] tempBoard = game.getBoard();
        for (int i = board.length - 1; i >= 0 ; i--) {
            for (int j = 0; j <= board[i].length - 1; j++) {
                if (tempBoard[i][j] == 'R') {
                    coloring(i, j, red);
                }
                else if (tempBoard[i][j] == 'Y') {
                    coloring(i, j, yellow);
                }
                else {
                    coloring(i, j, null);
                }
            }
        }
    }

    public synchronized void sendColumn(int col) {
        client.writeMove(col);
    }

    private class DropperActionListener implements ActionListener {
        
        public void actionPerformed (ActionEvent e) {
            //
            String actionCommand = e.getActionCommand();
            int col = Integer.parseInt(actionCommand) - 1; 

            // System.out.println("Button: " + actionCommand);
            // System.out.println("col: " + col);

            sendColumn(col);
            // if (game.handleMove(col)) {
            //     //update gui
            //     colorAll();
            // }

            // if (game.isWin()) {
            //     game.resetBoard();
            //     JOptionPane.showMessageDialog(null, "Player " + game.getPlayer() + "wins");
            // }

        }

    }

    private class ConnectionActionListener implements ActionListener {

        public void actionPerformed(ActionEvent e) {
            
            try {
                connection.setText("Disconnect");
                
                // Connect4ClientGUI.this.name.setEditable(false);
                Connect4ClientGUI.this.ip_address.setEditable(false);
                Connect4ClientGUI.this.port.setEditable(false);
                game = new Connect4Game();

                
                // create instance of client networking
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        try {
                        client = new Connect4ClientNetworking(ip_address.getText(), Integer.parseInt(port.getText()), Connect4ClientGUI.this);

                        } catch (IOException ee) {
                            JOptionPane.showMessageDialog(null, "Client Networking failed");

                        }
                    }
                });

            } catch (Exception ee) {
                JOptionPane.showMessageDialog(null, "Connection failed on start, invalid entries");

            }

            connection.removeActionListener(this);
            connection.addActionListener(new DisconnectActionListener());
            pack();
            
        }
    }

    private class DisconnectActionListener implements ActionListener {

        public void actionPerformed(ActionEvent e) {

            connection.setText("Connect");
            
            // Connect4ClientGUI.this.name.setEditable(true);
            Connect4ClientGUI.this.ip_address.setEditable(true);
            Connect4ClientGUI.this.port.setEditable(true);

            connection.removeActionListener(this);
            connection.addActionListener(new ConnectionActionListener());

        }
    }

}