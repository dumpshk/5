import java.net.*;
import java.io.*;
import java.math.*;
class Main {
    public static void main(String[] args) throws Exception{
       BigInteger p= BigInteger.valueOf(7);
       BigInteger q=BigInteger.valueOf(17),e=BigInteger.valueOf(11),
       m=BigInteger.valueOf(11);
       BigInteger n= p.multiply(q);
       BigInteger phi= (p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));
       BigInteger d= e.modInverse(phi);
       BigInteger ct= m.modPow(e,n);
       Socket s= new Socket("localhost",8000);
       DataOutputStream dd= new DataOutputStream(s.getOutputStream());
       System.out.println("Original message: "+m);
       System.out.println("SenT CT: "+ct);
       dd.writeUTF(d.toString());
       dd.writeUTF(n.toString());
       dd.writeUTF(ct.toString());
       dd.close();s.close();
    }
}