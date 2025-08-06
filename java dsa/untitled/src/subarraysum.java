import java.util.*;
public class subarraysum {
    public static void main(String[]rgs){
        Scanner s= new Scanner (System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
            a[i]=s.nextInt();
        int mas=a[0];
        int csum=a[0];
        int temp=0;
        int start =0;
        int end=0;

        for(int i=1;i<n;i++){
            if(a[i]<csum+a[i])
                csum=a[i];
            else
                csum+=a[i];
            if (csum > mas) {
                mas = csum;
                start = temp;
                end = i;
            }
        }
        int a2[]=Arrays.copyOfRange(a,start,end);
        System.out.print(Arrays.toString(a2));
    }
}
