import java.awt.BorderLayout;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;
import java.util.Scanner;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JScrollPane;

public class Client extends JFrame{
    private Socket clientSocket;
    private BufferedReader in;
    private PrintWriter out;


    
    Client(){
        try {
            clientSocket = new Socket("192.168.1.4",5000);
            
            out = new PrintWriter(clientSocket.getOutputStream(),true);
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            //CreateGUI();
            write();
            read();
        }
        catch (IOException e){
            e.printStackTrace();
        }

    }

  
 
    public void read(){
        Thread reciever = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    String msg ;
                    while ((msg = in.readLine())!=null && !msg.equalsIgnoreCase("quit")){
                        System.out.println("Server : "+msg);
                    }
                    System.out.println("Server closed");
                    clientSocket.close();
                    in.close();
                    out.close();
                }
                catch (IOException e){
                    e.printStackTrace();
                }
            }
        });
        reciever.start();
    }
    public void write(){
        Thread sender = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                     while (!clientSocket.isClosed()){
                    Scanner sc= new Scanner(System.in);
                    String msg;
                    msg = sc.nextLine();
                    out.println(msg);
                    if(msg.equalsIgnoreCase("quit")){
                        clientSocket.close();
                        in.close();
                        out.close();
                    }
                }
            }
                catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
        sender.start();
    }
    public static void main(String[] args){
         new Client();
    }
}