import java.util.Scanner;

public class Main{
    public static void main(String[] args ){
        Scanner sc= new Scanner(System.in);

        String [] names = new String[1000];//accommodate 1000 names
        double [] balances = new double[1000];//accommodate 1000 balances

        int size = 100;//account number begins as 100;
        boolean running = true;
    
     while (running){
            System.out.println("Welcome to our mini Java Bank! Please select an option:");
            System.out.println("1. Create a new account");
            System.out.println("2. Deposit money");
            System.out.println("3. Withdraw money");
            System.out.println("4. Check balance");
            System.out.println("5. Show all accounts");
            

            System.out.println("Enter your choice (1-5): ");  }
            int option = sc.nextInt();
            sc.nextLine(); //Clear the buffer


            switch (option){
                 case 1:
                    System.out.println("Enter your name: ");
                    names[size] = sc.nextLine();

                    System.out.println("Enter your initial deposit: ");
                    balances[size] = sc.nextDouble();

                     System.out.println("Account created! Your account number is: " + size);
                    System.out.println("Your balance is: " + balances[size]);
                    System.out.println("Your name is: " + names[size]);
                    size++;
                    break;

                    case 2:
                        
             }
     }

 }

}
