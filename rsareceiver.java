import java.net.*;
import java.io.*;
import java.math.*;
class Main {
    public static void main(String[] args) throws Exception{
        ServerSocket s= new ServerSocket(8000);
        Socket soc=s.accept();
        DataInputStream d= new DataInputStream(soc.getInputStream());
        BigInteger dd= new BigInteger(d.readUTF());
        BigInteger n=new BigInteger(d.readUTF());
        BigInteger ct= new BigInteger(d.readUTF());
        System.out.println("Rec CT: "+ct);
        BigInteger pt=ct.modPow(dd,n);
        System.out.println("Org PT: "+pt);
        d.close();soc.close();
    }
}