
import java.net.*;
import java.io.*;
import java.util.*;

class Client2 {
    public static void main(String args[]) throws Exception {
        Socket s=new Socket("localhost",9000);
        Scanner sc=new Scanner(System.in);
        DataInputStream in=new DataInputStream(s.getInputStream());
        DataOutputStream out=new DataOutputStream(s.getOutputStream());

        System.out.println("Enter name");
        String name=sc.nextLine();
        out.writeUTF(name);

        Thread t =new Thread(()->{
            try{
                while(true){
                    System.out.println(in.readUTF());
                }
            }
            catch(Exception e){}
        });
        t.start();
        while(true){
            String msg=sc.nextLine();
            out.writeUTF(msg);
        
        }
    }
}
