package server;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.Executors;

public class BlockingServer {

    public void start(int portNumber) {
        //create a server socket that is accessible only on the server listening for connection attempts from other clients or sockets
        try(var serverSocket = new ServerSocket(portNumber)){
            try(var executor = Executors.newVirtualThreadPerTaskExecutor()){
                while (true){
                    //it's going to block and wait for a client to come in, its Stream Socket by default meaning its supporting TCP/IP
                    System.out.println("Waiting For clients");
                    //iterate to look for client sockets
                    Socket clientSocket = serverSocket.accept();
                    //when we get a new client, submit it into a virtual thread
                    executor.submit(() ->{
                        System.out.println("Client Connected");
                        try {
                            showClientInfo(clientSocket);
                        } catch (IOException e) {
                            System.out.println(e.getMessage());
                        }
                    });

                }
            }


        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }

    private void showClientInfo(Socket clientSocket) throws IOException {
        //after clientSocket is
        var clientIP = clientSocket.getInetAddress().getHostAddress();
        var clientPort = clientSocket.getPort();
        //get the input from client in byte format, take it as InputStreamReader to convert it into chars and then wrap it around BufferReader to read accumulated data
        // you should close the InputStream after your job is done
        try(
                var clientInput = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                var output = new PrintWriter( clientSocket.getOutputStream(), true);
                ){
            //reading Inputs line by line
            for(String inputLine; (inputLine = clientInput.readLine()) != null;){
                System.out.println("Client IP: " + clientIP +" Client Port: "+clientPort+" ->: " + inputLine);
                //write some data back to client by first get clientSocket.getOutputStream() and then wrap it around PrintStream
                output.println(new StringBuilder(inputLine).reverse());
            }
        }


    }
}
