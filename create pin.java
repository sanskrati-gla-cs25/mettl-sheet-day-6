import java.io.*;
import  java.util.*;
class UserMainCode{
public int createPin(int input1,int input2,int input3){
int o1=input1%10;
        int o2=input2%10;
        int o3=input3%10;

        int t1=(input1/10)%10;
        int t2=(input2/10)%10;
        int t3=(input3/10)%10;

        int h1=(input1/100)%10;
        int h2=(input2/100)%10;
        int h3=(input3/100)%10;

        int mino=o1;
        if(o2<mino) mino=o2;
        if(o3<mino) mino=o3;

        int mint=t1;
        if(t2<mint) mint=t2;
        if(t3<mint) mint=t3;

         int minh=h1;
        if(h2<minh) minh=h2;
        if(h3<minh) minh=h3;

        int max=o1;
        if(o2>max) max=o2;
        if(o3>max) max=o3;
        if(t1>max) max=t1;
        if(t2>max) max=t2;
        if(t3>max) max=t3;
        if(h1>max) max=h1;
        if(h2>max) max=h2;
        if(h3>max) max=h3;
         
         int pin=max*1000+minh*100+mint*10+mino;
         return pin;

}}