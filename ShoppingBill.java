import java.util.Scanner;
public class ShoppingBill
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int id;
        double gst=0,quantity=0,cost,bill=0,discount=0,discountAmount=0,discountedBill=0,finalBill=0;
        while(true)
        {
            System.out.println();
            System.out.println("MENU");
            System.out.println("Product ID    Product           Price");
            System.out.println("1             Rice            Rs. 60/kg");
            System.out.println("2             Sugar           Rs. 45/kg");
            System.out.println("3             Milk        Rs. 30/packet");
            System.out.println("4             Bread       Rs. 40/packet");
            System.out.println("5             Oil         Rs. 150/litre");
            System.out.println("6             Checkout              ___");
            System.out.println();
            System.out.print("Enter product id: ");
            id=sc.nextInt();
                if(id>=1 && id<=5){
                    System.out.print("Enter quantity of product: ");
                    quantity=sc.nextDouble();
                
                if(quantity<=0){
                System.out.println("Invalid quantity");  
                continue;
                }        
                } 
                 switch(id)
            {
                case 1->{
                    cost=quantity*60;
                    bill+=cost;
                    System.out.println("Item cost: Rs."+cost);
                }
                case 2->{
                    cost=quantity*45;
                    bill+=cost;
                    System.out.println("Item cost: Rs."+cost);
                }
                case 3->{
                    cost=quantity*30;
                    bill+=cost;
                    System.out.println("Item cost: Rs."+cost);
                }
                case 4->{
                    cost=quantity*40;
                    bill+=cost;
                    System.out.println("Item cost: Rs."+cost);
                }
                case 5->{
                    cost=quantity*150;
                    bill+=cost;
                    System.out.println("Item cost: Rs."+cost);
                }
                case 6->{

                    if(bill==0)
                    System.out.println("No items purchased");
                    else{
                        System.out.println();
                        System.out.println("FINAL BILL");
                    System.out.println("Total purchase: Rs. "+bill); 
                    if(bill<500)
                    discount=0;
                    else if(bill<1000){
                        discount=5;
                    }
                    else if(bill<2000){
                        discount=10;
                    }
                    else{
                        discount=15;
                    }
                    discountAmount=(discount/100)*bill;
                    discountedBill=bill-discountAmount;
                    gst=(5.0/100)*discountedBill;
                    finalBill=discountedBill+gst;                   
                    System.out.println("Discount: "+discount+"%");
                    System.out.println("Discount amount: Rs."+discountAmount);
                    System.out.println("After discount: "+discountedBill);
                    System.out.println("GST(5%): "+gst);
                    System.out.println("Final Payable amount: "+finalBill);
                    }
                    sc.close();
                    return;
                }
                default-> System.out.println("Invalid id");
            }
            
            
        }
    }
}