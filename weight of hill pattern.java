import java.io.*;
import  java.util.*;
class UserMainCode{
public int totalHillweight(int input1,int input2,int input3){
 int wr=0;
        
        for(int i=1;i<=input1;i++){
           int r=(input2 + (i-1)*input3);
           wr=wr+r*i;

        } return wr;}}