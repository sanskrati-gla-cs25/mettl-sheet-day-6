import java.io.*;
import  java.util.*;
class UserMainCode{
public int isPalindrome(int input1){
int oddcnt=0;
        
        for(int i=0;i<=9;i++){
             int cnt=0;
             int temp=input1;
            while(temp!=0){
                if(temp%10==i){                   
                cnt++;}
                temp=temp/10;
            } if(cnt%2!=0)
        oddcnt++;
        } if(oddcnt<=1)
        return 2;
        else 
        return 1;
}}