/* Hruday Mulky
 * Period 7
 * 1/6/26
 * Encrypt.java
 * Program Description:
 * This program will encrypt the provided sentence.It will do so using a 
 * Caeser cipher, shifting each letter by 2 times until the sentence returns to normal
 * Working on:
 * Nested loops, String methods
 * Pseudocode:
 * import Scanner
 * class header
 * 	declare private string line
 * 	constructor
 * 		Initialize line to null
 * 	main
 * 		create instance of class called start
 * 		use start to call rotate13Times
 * 	rotate13Times
 * 		print 3 BLs
 * 		Print the introdution to the program
 * 		call getString
 * 		create a for loop where int loop starts at 1, increments by 1 each time, and
 * 		runs when loop is lesser than or equal to 13
 * 			call encryptString
 * 			call printString, sending in loop
 * 		Print 3 BLs
 * 	getString
 * 		D&I scanner reader
 * 		Ask the user for the sentence
 * 		read the line using nextLine and save it to line
 * 	encryptString
 * 		D&I int length as the length for line
 * 		D&I int ascii as -1
 * 		D&I String extraLine as null
 * 		create a for loop where int loopNo starts at 0, increments by 1 each time, and
 * 		runs when loop is lesser than length
 * 			Declare char characterChecking
 * 			initialize it to char at index loopNo of String line
 * 			save ascii as the int value of characterChecking
 * 			create an if statement that checks if the ascii is in the ranges for the letters
 * 				increment ascii by 2
 * 				create an if statement that checks if the ascii is not in the ranges for the letters
 * 					decrement ascii by 26
 * 			increment extraLine by char value of ascii
 * 		save line as extraLine
 * 	printString
 * 		Print the loop no along with the sentence
 */
import java.util.Scanner;//import Scanner
public class Encrypt//class header
{
	private String line;//D&I private string line
	public Encrypt()//constructor
	{
		line="";//Initialize line to null
	}
	public static void main(String[] args)//main
	{
		Encrypt start = new Encrypt();//create instance of class called start
		start.rotate13Times();//call rotate13Times using start
	}
	public void rotate13Times()//rotate13Times
	{
		System.out.print("\n\n\n");//print 3 BLs
		System.out.println("Welcome to Encrypt. This program will encrypt the provided sentence.\n"+
		"It will do so using a Caeser cipher, shifting each letter by 2 times until the sentence returns"+
		" to normal");//tell user what the program does
		getString();//call getString
		for(int loop=1; loop<=13;loop++)//create a for loop that runs 13 times
		{
			encryptString();//call encryptString
			printString(loop);//call printString sending in loop
		}
		System.out.print("\n\n\n");//print 3 BLs
	}
	public void getString()//getString
	{
		Scanner read = new Scanner(System.in);//d&I scanner read
		System.out.println("\nInput the sentence you wish to encrypt");//ask user for the sentence
		line=read.nextLine();//read it and save it to line
	}
	public void encryptString()//encryptString
	{
		int length=line.length();//D&I int length as length of line
		int ascii=-1;///D&I int ascii
		String extraLine="";//D&I String extraLine
		for(int loopNo=0; loopNo<length;loopNo++)//for loop that runs until the loop reached the last index
		{
			char characterChecking;//D&I char characterChecking
			characterChecking=line.charAt(loopNo);//Initialize character as the character at loopNo index
			ascii=(int)(characterChecking);//ascii is the int value of characterChecking
			if((ascii>64&&ascii<91)||(ascii>96&&ascii<123))//ifascii vale matches letter's ascii value
			{
				ascii+=2;//increase it by 2
				if(!((ascii>64&&ascii<91)||(ascii>96&&ascii<123)))//if the ascii values no longer match
				{
					ascii-=26;//decrease ascii by 26
				}
			}
			extraLine+=""+(char)(ascii);//save the char of ascii to extraLine
		}
		line=extraLine;//line becomes extraLine
	}
	public void printString(int runNo)//printString
	{
		System.out.println("\nEncryption no: "+runNo);//Print the loop no and the sentence
		System.out.println(line);
	}
}
