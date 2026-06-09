import java.util.InputMismatchException;
import java.util.Scanner;


public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char serverType = 'J';
        System.out.println("Minecraft Server Status Dashboard");
        System.out.println("");

        // Taking Input for Server IP

        System.out.print("Server IP: ");
        String serverIP = sc.nextLine();

        // Taking Input for Server Type(Java/bedrock)

        System.out.print("Server type ['J' for Java / 'B' for Bedrock]: ");
        try {
            serverType = sc.next().charAt(0);
        }
        catch(InputMismatchException e){
            System.out.println("Please Enter a Valid value");
        }
        catch(Exception e){
            System.out.println("Error!!");
        }
        // Converting User Input to uppercase

        serverType = Character.toUpperCase(serverType);

        // Creating status object

        Status status = new Status();

        // If else condition to check for Server Type

        if(serverType == 'J') {
            status.setJavaIP(serverIP);
            System.out.println("Checking Java Server......");
            System.out.println("");
            System.out.println(status.connectAPI());
        } else if (serverType == 'B') {
            status.setBedrockIP(serverIP);
            System.out.println("Checking Bedrock Server......");
            System.out.println("");
            System.out.println(status.connectAPI());
        } else {
            System.out.println("------Please Choose a Valid Server Type------");
        }

        sc.close();

    }
}