import java.io.*;
import  java.util.*;
class UserMainCode{
public int isPalindrome(int input1){
int n=input1;
        int r=0;
        while(n!=0){
            r=((r*10)+(n%10));
            n=n/10;

        }
        if(input1==r)
            return 2;
            else
            return 1;}}