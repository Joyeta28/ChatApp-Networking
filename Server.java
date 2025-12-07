import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Server {

        private ServerSocket serverSocket;
        private Socket clientSocket;
        private BufferedReader in;
        private PrintWriter out;
        Scanner sc = new Scanner(System.in);

        Server() {
            try {
                serverSocket = new ServerSocket(5000);
                System.out.println("Secver is ready to accept connection");
                clientSocket = serverSocket.accept();
                System.out.println("Connected");
                in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                out = new PrintWriter(clientSocket.getOutputStream(),true);
                read();
                write();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        public void read(){
            Thread recieve = new Thread(new Runnable() {
                String msg;
                @Override
                public void run() {
                    try{
                        while ((msg=in.readLine())!= null && !msg.equalsIgnoreCase("quit") ){
                            System.out.println("Client : "+msg);
                        }
                        System.out.println("Client Disconnected");
                        out.close();
                        clientSocket.close();
                        serverSocket.close();
                        in.close();
                        out.close();
                    }
                   catch (IOException e){
                        e.printStackTrace();
                   }
                }
            });
            recieve.start();
        }
        public void write(){
        Thread sender = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                     while (!clientSocket.isClosed()){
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
     new Server();
}
}

