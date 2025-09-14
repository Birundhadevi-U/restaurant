package restaurantmanage;
import java.util.Scanner;
public class RestaurantApp
{	
    public static void main(String[] args) throws InterruptedException
    {
        Scanner sc=new Scanner(System.in);
        Menu menu=new Menu();
        Order order=new Order();
        Payment payment=new Payment();
        System.out.println("Welcome to our Restaurant ");
        boolean ordering=true;
        while(ordering)
        {
            System.out.println("\nChoose Category: 1. Food  2. Beverage");
            int choice=sc.nextInt();
            if(choice==1) menu.displayMenuByCategory("Food");
            else if(choice==2) menu.displayMenuByCategory("Beverage");
            System.out.print("Enter Item ID:");
            int id=sc.nextInt();
            MenuItem item=menu.getItemById(id);
            if(item!=null)
            {
                System.out.print("Enter Quantity:");
                int qty=sc.nextInt();
                order.addItem(item, qty);
                System.out.println("Preparing your"+item.getName()+"...");
                if (item.getCategory().equalsIgnoreCase("Food"))
                {
                    Thread.sleep(10000); 
                } else
                {
                    Thread.sleep(5000); 
                }
                System.out.println(item.getName()+" is Ready!");
            }
            System.out.print("\nDo you want to order more? (yes/no):");
            ordering=sc.next().equalsIgnoreCase("yes");
        }
        order.displayOrder();
        payment.processPayment(order.calculateTotal());
        sc.close();
    }
}
