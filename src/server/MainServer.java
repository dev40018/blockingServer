package server;

public class MainServer {
    final static int PORT_NUMBER = 23324;
    public static void main(String[] args) {
        System.out.println("Server");
        new BlockingServer().start(PORT_NUMBER);
    }
}