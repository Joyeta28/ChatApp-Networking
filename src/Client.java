import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;
import java.util.Scanner;

public class Client {
    private Socket clientSocket;
    private BufferedReader in;
    private PrintWriter out;
    Scanner sc= new Scanner(System.in);
    Client(){
        try {
            clientSocket = new Socket("192.168.1.4",5000);
            out = new PrintWriter(clientSocket.getOutputStream(),true);
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            write();
            read();
        }
        catch (IOException e){
            e.printStackTrace();
        }

    }
    public void write(){
        Thread sender = new Thread(new Runnable() {
            @Override
            public void run() {
                while (true){

                String msg;
                msg = sc.nextLine();
                out.println(msg);
                }
            }
        });
        sender.start();
    }
    public void read(){
        Thread reciever = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    String msg ;
                    while ((msg = in.readLine())!=null){
                        System.out.println("Server : "+msg);
                    }
                    System.out.println("Server closed");
                    out.close();
                    clientSocket.close();
                }
                catch (IOException e){
                    e.printStackTrace();
                }
            }
        });
        reciever.start();
    }

    public static void main(String[] args){
         new Client();
    }
}
