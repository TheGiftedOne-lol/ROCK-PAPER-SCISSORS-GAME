import java.util.Random;
import java.util.Scanner;
public class Main{
public static void main(String[] args) {
    String choice;
    String com;
    String p;
    boolean play=true;
    String[]ra={"rock","paper","scissor"};
    System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    System.out.println("WELCOME PLAYER LETS PLAY ROCK PAPER SCISSORS");
    System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    Scanner sc=new Scanner(System.in);
    Random ran=new Random(); 
    while(play){
    System.out.println("ENTER YOUR CHOICE PLAYER (rock/paper/scissors)");
    choice=sc.nextLine();
    if(!ra[0].equalsIgnoreCase(choice)&&!ra[1].equalsIgnoreCase(choice)&&!ra[2].equalsIgnoreCase(choice)){
    System.out.println("YOU DONT KNOW HOW TO PLAY GET LOST!!!");
    break;
    }
    else{
    com=ra[ran.nextInt(3)];
    System.out.println("Computer choice:"+com);
    if(choice.equalsIgnoreCase(com)){
        System.out.println("CONGRATULATIONS USER YOU WON");
    }
    else{
        System.out.println("GET LOST PLAYER");
    }
    System.out.println("WANNA PLAY AGAIN PLAYER?(yes/no)");
    p=sc.nextLine();
    if(p.equalsIgnoreCase("yes")){
    continue;
    }
    else{
        play=false;
    }

}}
System.out.println("HAVE A GOOD DAY");
}}