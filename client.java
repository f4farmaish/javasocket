import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

class client  {

  public static void main(String[] args) throws IOException {

    Socket s=new Socket("localhost",8080);
    System.out.println("connected to server");
    BufferedReader out;
    String message;
    do{
       out=new BufferedReader(new InputStreamReader(System.in));
      message =out.readLine();
      PrintWriter p=new PrintWriter(s.getOutputStream(),true);
      p.println(message);
      BufferedReader in= new BufferedReader(new InputStreamReader(s.getInputStream()));
      String sm=in.readLine();
      System.out.println("server says:"+sm);


    }while (!message.equals("exit"));

    System.out.println("you are exiting");


  }
}