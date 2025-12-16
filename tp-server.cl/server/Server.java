package server;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;


public class Server {
public static void main(String[] args) {
    ServerSocket s ;
    Socket soc ;
    try {
            s = new ServerSocket(2025);
            soc = s.accept();
            System.out.println("Un Client s'est connecté !");
            soc.close();
            s.close();
    } 
    catch (IOException e) {
            e.printStackTrace();
    }
}
}
