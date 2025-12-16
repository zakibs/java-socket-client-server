package client;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
public class Client{
public static void main(String[] args) {
    Socket s1;
    try {
            s1 = new Socket(InetAddress.getLocalHost(),2025);
            s1.close();
    } 
    catch (UnknownHostException e) {
            e.printStackTrace();
    } 
    catch (IOException e) {
            e.printStackTrace();
    }
    }
}
