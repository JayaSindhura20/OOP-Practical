import java.util.Scanner;
public class Totalbill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int g,m,b;
	Scanner x = new Scanner (System.in);
    System.out.println("Enter the  bill: ");
    b=x.nextInt();
    System.out.println("Enter the GST charges: ");
    g=x.nextInt();
    System.out.println("Enter the maintainance charges:  ");
    m=x.nextInt();
    int finalbill = g+m+b;
    if(finalbill > 1000) {
    	System.out.println("After Discount the bill is: "+finalbill % 10);
    }else {
    	System.out.println("After Discount the bill is: "+finalbill % 5);
    }
	}
}
