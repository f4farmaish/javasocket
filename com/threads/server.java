package com.threads;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.Buffer;

public class server extends Thread{
    Socket s;
    public  server(Socket s){
        this.s=s;
    }
    @Override
    public void run(){
        BufferedReader in;
        String inMessage;
        PrintWriter out;
        do {
            try {
                in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                inMessage = in.readLine();
                System.out.println("client says to server :"+inMessage);
                out=new PrintWriter(s.getOutputStream(),true);
                out.println("server says :"+inMessage);



            }

            catch (IOException e) {}

        }while (true);

    }


    public static void main (String[] arg ) throws IOException {

        ServerSocket ss=new ServerSocket(8080);
        Socket s;
        System.out.println("server started waiting for client");
        int count=1;
        while(true){
            s=ss.accept();
            System.out.printf("client %d connected ",count++ );

            server ser=new server(s);
            ser.start();

        }

    }
}