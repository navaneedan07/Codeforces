import java.util.*;
public class CarrotChopdownHard{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
int t=sc.nextInt();
while(t-->0){
int n=sc.nextInt(),m=sc.nextInt();
int[]freq=new int[m+1];
for(int i=0;i<n;i++)freq[sc.nextInt()]++;
int[]pre=new int[m+1];
for(int i=1;i<=m;i++)pre[i]=pre[i-1]+freq[i];
long[]ans=new long[m+1];
for(int x=1;x<=m;x++){
long cur=0;
for(int q=1;q*x<=m;q++){
int l=q*x,r=Math.min(m,(q+1)*x-1);
int cnt=pre[r]-pre[l-1];
cur+=(long)q*cnt;
int p=q+1;
if((p&(p-1))==0){
int k=Integer.numberOfTrailingZeros(p);
long val=cur;
if((long)p*x<=m){
int s=p*x;
val+=(long)(p-1)*(pre[m]-pre[s-1]);
val+=freq[s];
}
ans[k]=Math.max(ans[k],val);
}
}
int q=m/x;
int k=32-Integer.numberOfLeadingZeros(q);
ans[k]=Math.max(ans[k],cur);
}
for(int k=2;k<=m;k++)ans[k]=Math.max(ans[k],ans[k-1]);
for(int k=1;k<=m;k++){
if(k>1)System.out.print(" ");
System.out.print(ans[k]);
}
System.out.println();
}
}
}