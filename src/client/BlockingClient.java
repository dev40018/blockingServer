package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class BlockingClient {
    public void start(int portNumber) {
        try(
                var clientSocket = new Socket("localhost", portNumber);
                var scanner = new Scanner(System.in);
                var writer = new PrintWriter(clientSocket.getOutputStream(), true);
                var reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        ){
            System.out.println("Socket Created");
            for (String userInput; !(userInput = scanner.nextLine()).isEmpty();) {
                //get the output stream from console by clientSocket.getOutputStream()
                writer.println(userInput); // new line character would trigger flushing, when user enter a new line, data will be flushed to write it to socket's OutputStream
                //take the information sent by server
                System.out.println("Server -> " + reader.readLine());
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
