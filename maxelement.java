public class maxelement {
    public static void main(String[] args) {
        int A[]={2,4,5,7,6,31,22,1};
        int max1,max2;
        max1=max2=A[0];

        for (int i = 0; i < A.length; i++) {
          if(A[i]>max1)
          {
            max2=max1;
            max1=A[i];
          }
          else if(A[i]>max2)
          {
            max2=A[i];
          }
            
        }
        System.out.println("Laregest Elemnt is: "+max1);
        System.out.println("Second largest Element is: "+max2);
        

    }
}
