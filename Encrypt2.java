/* Hruday Mulky
 * Period 7
 * 1/8/26
 * Encrypt2.java
 * Program Description:
 * This program will encrypt the provided sentence.It will do so using a 
 * Caeser cipher, shifting each letter by the number of times the user specifies
 * until the sentence returns to normal.
 * Working on:
 * Nested loops, String methods
  * Pseudocode:
 * import Scanner
 * class header
 * 	declare private string line and int shift
 * 	constructor
 * 		Initialize line to null and shift to -1
 * 	main
 * 		create instance of class called start
 * 		use start to call rotate
 * 	rotate
 * 		print 3 BLs
 * 		Print the introdution to the program
 * 		call getString
 *		D&I int loop as 0
 * 		create a do while loop it runs when loop*shift%26 is not 0
 * 			call encryptString
 * 			call printString, sending in loop
 *			increment loop by 1
 * 		Print 3 BLs
 * 	getString
 * 		D&I scanner reader
 * 		Ask the user for the sentence
 * 		read the line using nextLine and save it to line
 *		ask user for the shift value
 *		read using nextInt and save it to shift
 * 	encryptString
 * 		D&I int length as the length for line
 * 		D&I int ascii as -1
 * 		D&I String extraLine as null
 *		D&I boolean capitalOrNot
 * 		create a for loop where int loopNo starts at 0, increments by 1 each time, and
 * 		runs when loop is lesser than length
 * 			Declare char characterChecking
 * 			initialize it to char at index loopNo of String line
 * 			save ascii as the int value of characterChecking
 *			initialize capitalOrNot as ascii<91
 * 			create an if statement that checks if the ascii is in the ranges for the letters
 * 				increment ascii by shift
 *				while(ascii>90&&capitalOrNot)
 *					decrease ascii by 26
 *				while(ascii>122&&!capitalOrNot)
 *					decrease ascii by 26
 *				while(ascii<65&&capitalOrNot)
 *					increase ascii by 26
 *				while(ascii<97&&!capitalOrNot)
 *					increase ascii by 26
 * 			increment extraLine by char value of ascii
 * 		save line as extraLine
 * 	printString
 * 		Print the loop no along with the sentence
 */
import java.util.Scanner;//import Scanner
public class Encrypt2//class header
{
	private String line;//D&I private String line
	private int shift;//D&I private int shift
	public Encrypt2()//contructor
	{
		line="";//Initialize line as null
		shift=-1;//Initialize shift as -1
	}
	public static void main(String[] args)//main
	{
		Encrypt2 start = new Encrypt2();//create instance of class called start
		start.rotate();//use start to call rotate
	}
	public void rotate()//rotate
	{
		System.out.print("\n\n\n");//print 3BLs
		System.out.println("Welcome to Encrypt2.java. This program will encrypt the provided sentence.\n"+
		"It will do so using a Caeser cipher, shifting each letter by the number of times the user specifies\n"+
		"until the sentence returns to normal.");//introduce user to program
		getString();//call getString
		int loop=0;//D&I int loop as 0
		do//do while loop
		{
			loop++;//increment loop
			encryptString();//call encryptString
			printString(loop);//call printString sending in loop
		}while(((loop*shift)%26)!=0);//while the loop*shift%26 is not 0
		System.out.print("\n\n\n");//print 3 BLs
	}
	public void getString()//getString
	{
		Scanner read = new Scanner(System.in);//D&I scanner read
		System.out.println("\nInput the sentence you wish to encrypt:");//Ask user for sentence
		line=read.nextLine();//save it to line
		System.out.print("\nInput the number of digits by which the letter shifts:\t");//Ask user for shift no
		shift=read.nextInt();//save it to shift
	}
	public void encryptString()//encryptString
	{
		int length=line.length();//D&I int length as the length of line
		int ascii=-1;//D&I int ascii as -1
		String extraLine="";//D&I string extraLine as null
		boolean capitalOrNot;//D&I boolean capitalOrNot 
		for(int loopNo=0; loopNo<length;loopNo++)//create as for loop where int loopNo, starting at 0, incrementing each time, 
		{//and it runs when loopNo is lesser than length
			char characterChecking;//D&I char characterChecking
			characterChecking=line.charAt(loopNo);//Initialize characterChecking as the char of line at index loopNo
			ascii=(int)(characterChecking);//ascii is the int value of characterChecking
			capitalOrNot=ascii<91;//capitalOrNot is if ascii is lesser than 91
			if((ascii>64&&ascii<91)||(ascii>96&&ascii<123))//if ascii value match the values of the letters
			{
				ascii+=shift;//shift is added to ascii
				while(ascii>90&&capitalOrNot)//while the ascii is greater than 90 and the letter was capital
				{
					ascii-=26;//subtract 26 from ascii
				}
				while(ascii>122&&!capitalOrNot)//while ascii is greater than 122 and the letter was not capital
				{
					ascii-=26;//subtract 26 from ascii
				}
				while(ascii<65&&capitalOrNot)//while ascii is lesser than 65 and the letter was capital
				{
					ascii+=26;//add 26 to ascii
				}
				while(ascii<97&&!capitalOrNot)//while ascii is lesser than 97 and the letter was not a capial
				{
					ascii+=26;//add 26 to ascii
				}
			}
			extraLine+=""+(char)(ascii);//add the character value of ascii to extraLine
		}
		line=extraLine;//line's value becomes extraLine
	}
	public void printString(int runNo)//printString
	{
		System.out.println("\nEncryption no: "+runNo);//Print the loop no as well as the line
		System.out.println(line);
	}
}
