import java.io.*;
import java.util.*;

class second{
    int update(int n)
    {
        return n=n+1;
    }
}

class upDemo
{
    public static void main(String [] args)
    {
        int x,y;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter an int:");
        x= sc.nextInt();

        second obj = new second();
        y = obj.update(x);
        System.out.println("update value: " +y);
    }
}