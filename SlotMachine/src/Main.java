import jdk.dynalink.beans.StaticClass;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // JAVA SLOT MACHINE

        Scanner sc= new Scanner(System.in);
        int balance = 100;
        int bet;
        int payout;
        String[] row;
        String playAgain;
        System.out.println("**********************************");
        System.out.println(" welcome to the java slot machine ");
        System.out.println("    Symbols: 🤖   👾   💀   🐴   ");
        System.out.println("**********************************");

        while (balance>0) {
            System.out.println("current balance is :" + balance);
            System.out.println("place your bet amount : ");
            bet = sc.nextInt();
            sc.nextLine();
            if (bet > balance) {
                System.out.println("INSUFFICIENT FUNDS");
                continue;
            } else if (bet <= 0) {
                System.out.println("bet must be greater than 0");
                continue;
            }
            else {
                balance -= bet;
            }
            System.out.println("Spinnning........");
            row = spinRow();
            printRow(row);
            payout=getPayout(row,bet);

            if(payout>0)
            {
                System.out.println("You won $ "+ payout);
                balance+=payout;
            }
            else{
                System.out.println("Sorry you last this round");
            }
            System.out.println("Do you want to play again? (Y/N) : ");
            playAgain= sc.nextLine().toUpperCase();

            if(!playAgain.equals("Y"))
            {
                break;
            }

        }
        // DECLARE VARIABLES
        // DISPLAY WELCOME MSG
        // PLAY IF BALAMCE>0
        // ENTER BET AMMOUNT
        //     VERIFY IF BET>BALANCE
        //     VERIFY IF BET>0
        //     SUBTRACT BET FROM BALANCE






        // SPIN NOW
        // PRINT NOW
        // GET PAYOUT
        // ASK TO PLAY AGAIN
        // DISPLAY EXIT MSG
        System.out.println("GAME OVER! YOUR FINAL BALANCE IS $ :"+balance);
        sc.close();

    }
    static String[] spinRow(){
            String[] symbols={"🤖",   "👾",   "💀",  "🐴"};
            String[] row= new String[3];
            Random random=new Random();

            for(int i=0;i<3;i++)
            {
                row[i]=symbols[random.nextInt(symbols.length)];
            }
        return row;
    }
    static void printRow(String[] row) {
            System.out.println("**************************");
            System.out.println(" "+String.join(" | ",row));
            System.out.println("**************************");
        }
    static int getPayout(String[] row,int bet){

        if(row[0].equals(row[1]) && row[1].equals(row[2]))
        {
            return switch (row[0])
            {
                case "💀" -> bet*3;
                case "🐴" -> bet*4;
                case "👾" -> bet*5;
                case "🤖" -> bet*2;
                default -> 0;
            };
        }



        return 0;

    }
}