import java.io.*;
import java.util.*;
import java.net.*;

public class Server2 {
    public static void main(String args[]) throws Exception{
        ServerSocket ss=new ServerSocket(9000);
        Vector <DataOutputStream> v=new Vector<>();
        while(true){
            Socket s=ss.accept();
            DataInputStream in=new DataInputStream(s.getInputStream());
            DataOutputStream out=new DataOutputStream(s.getOutputStream());
            String name=in.readUTF();
            v.add(out);
            Thread t =new Thread(()->{
                try{
                    while(true){
                        String msg=in.readUTF();
                        for(DataOutputStream o:v){
                            if (o!=out){
                                o.writeUTF(name+":"+msg);
                            }
                        }
                    }
                }
                catch(Exception e){}
            });
            t.start();
        }
        
    }
}
