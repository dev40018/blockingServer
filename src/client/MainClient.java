package client;

public class MainClient {
    final static int PORT_NUMBER = 23324;
    public static void main(String[] args) {
        System.out.println("Client");
        new BlockingClient().start(PORT_NUMBER);
    }
}
