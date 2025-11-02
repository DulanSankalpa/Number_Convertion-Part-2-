import java.util.*;
class dulan{
	public static void InvalidOption(){
		System.out.println("Invalid Option/try Again.."); 
	}
	public static void HexsaDecimalConveter(){
		Scanner input=new Scanner(System.in);
		L11:do{
				clearConsole();
				System.out.println("+-----------------------------------+");
				System.out.println("|     Hexadecimal Conveter          |");
				System.out.println("+-----------------------------------+");
				System.out.println();
				System.out.print("Enter a Hexadecimal Number: ");
				String hex = input.next().toUpperCase(); 
				System.out.println();
				
				String chenu = hex;
				
				
				if (!chenu.matches("[0-9A-F]++")) {
				System.out.println("\tInvalid Hexadecimal Number!");
				continue L11; 
				}
				
				int decimal = 0;
				for (int i = hex.length() - 1, j = 0; i >= 0; i--, j++) {
					char ch = hex.charAt(i);
					int value;

					if (ch >= '0' && ch <= '9') {
						value = ch - '0';       
					} else {
						value = ch - 'A' + 10;  
					}

					decimal += value * Math.pow(16, j);
				}

				System.out.println("\tDecimal Number: " + decimal);
				
				String octal = "";
				int temp = decimal;
				if (temp == 0) octal = "0";
				while (temp > 0) {
					int remainder = temp % 8;
					octal = remainder + octal;
					temp /= 8;
				}

				System.out.println("\tOctal Number: " + octal);
				
				String binary = "";
				String[] hexToBin = {
					"0000","0001","0010","0011",
					"0100","0101","0110","0111",
					"1000","1001","1010","1011",
					"1100","1101","1110","1111"
				};

				for (int i = 0; i < hex.length(); i++) {
					char ch = hex.charAt(i);
					int value;
					if (ch >= '0' && ch <= '9') {
						value = ch - '0';
					} else {
						value = ch - 'A' + 10;
					}
					binary += hexToBin[value];
				}

				System.out.println("\tBinary Number: " + binary);
				
				
				
			L12:do{
					System.out.println();
					System.out.print("Do You Want To The HomePage (Y/N) : ");
					char check = input.next().charAt(0);
					if (check == 'Y' || check == 'y')
					{
						break L11;
						
					}else if(check == 'N' || check == 'n'){
						
						break L12;
						
					}else{
						System.out.println("Wront Input/Try Again....");
					}
					
				}while(true);
			   }while(true);
	}
	public static void Octalconveter(){
		Scanner input=new Scanner(System.in);
		L7:do{
			clearConsole();
			System.out.println("+-----------------------------------+");
			System.out.println("|          Octal Conveter          |");
			System.out.println("+-----------------------------------+");
			System.out.println();
			System.out.print("Enter an a Octal Numbers : ");
			String name = input.next();
			String chenu = name;
			System.out.println();
			
			
			if (!chenu.matches("[0,1,2,3,4,5,6,7]+")) {
			System.out.println("\tInvalid Ocal Number!");
			return; 
			}
			
			int dec = 0;
			for (int i = name.length() - 1, j = 0; i >= 0; i--, j++) {
				char ch = name.charAt(i);
				int num = ch - '0'; 
				dec += num * Math.pow(8, j); 
			}
			System.out.println("\tDecimal Number: " + dec);
			
			String binary = "";
			int temp = dec;
			if (temp == 0) binary = "0";
			while (temp > 0) {
				int remainder = temp % 2;
				binary = remainder + binary;
				temp /= 2;
			}

			System.out.println("\tBinary Number: " + binary);
			
			
			String hex = "";
			char[] hexChars = "0123456789ABCDEF".toCharArray();
			int tem = dec;
			while (tem > 0) {
				int remainder = tem % 16;
				hex = hexChars[remainder] + hex;
				tem /= 16;
			}
			System.out.println("\tHexadecimal Number: " + hex);
			
			
			L10:do{
				System.out.println();
				System.out.print("Do You Want To The HomePage (Y/N) : ");
				char check = input.next().charAt(0);
				if (check == 'Y' || check == 'y')
				{
					break L7;
					
				}else if(check == 'N' || check == 'n'){
					
					break L10;
					
				}else{
					System.out.println("Wront Input/Try Again....");
				}
				
			}while(true);
		}while(true);
	}
	public static void Binaryconveter(){
		Scanner input=new Scanner(System.in);
		L5:do{
			System.out.println("+-----------------------------------+");
			System.out.println("|          Binary Conveter          |");
			System.out.println("+-----------------------------------+");
			System.out.println();
			
			clearConsole();
			System.out.print("Input Binary Number : ");
			String name=input.next();
			System.out.println();
			
			if (!name.matches("[01]+")) {
			System.out.println("\tInvalid Binary Number!");
			return; 
			}

			int dec=0;
			for (int i = name.length()-1,j=0; i >=0; i--,j++)
			{
				char ch=name.charAt(i);
				int num = ch-48;
				dec+=Math.pow(2,j)*num;
			}
			System.out.println("\tDecimal Number : "+dec);
			
			String temp="";
			int oct=dec;
			while(oct>0){
				int remender = oct%8;
				temp=remender+temp;
				oct/=8;
				
			}
			System.out.println("\tOctal Number : "+temp);
			
			
			String hex = "";
			int tempry = dec;
			char[] hexChars = "0123456789ABCDEF".toCharArray();
			while (tempry > 0) {
				int remainder = tempry % 16;
				hex = hexChars[remainder] + hex;
				tempry /= 16;
			}
			System.out.println("\tHexaDecimal Number : "+hex);
			
			
			L6:do{
				System.out.println();
				System.out.print("Do You Want To The HomePage (Y/N) : ");
				char check = input.next().charAt(0);
				if (check == 'Y' || check == 'y')
				{
					break L5;
					
				}else if(check == 'N' || check == 'n'){
					
					break L6;
					
				}else{
					System.out.println("Wront Input/Try Again....");
				}
				
			}while(true);
		  }while(true);
		
	}
	public static void DecimalConveter(){
		Scanner input=new Scanner(System.in);
		L1:do{
			clearConsole();
			System.out.println("+-----------------------------------+");
			System.out.println("|          Decial Conveter          |");
			System.out.println("+-----------------------------------+");
			System.out.println();
			System.out.print("Input Valid Decimal Number : ");
			int num = input.nextInt();
			System.out.println();
			
			int temp=num;
			String bistri="";
			do{
				bistri=temp%2+bistri;
				temp/=2;
			}while(temp!=0);
			
			temp=num;
			String Octstri="";
			do{
				Octstri=temp%8+Octstri;
				temp/=8;
			}while(temp!=0);
			
			int na=num;
			String hexstri = "";
			do{
				int remender = na%16;
				if(remender<10){
					hexstri=remender+hexstri;
				}else{
					hexstri=(char)(remender+55)+hexstri;
				}
				na/=16;
			}while(na!=0);
			
			System.out.println("\tBinary Number : "+bistri);
			System.out.println("\tOctal Number : "+Octstri);
			System.out.println("\tHexaDecimal Number : "+hexstri);
			System.out.println();
		L4:do{
				System.out.println();
				System.out.print("Do You Want To The HomePage (Y/N) : ");
				char check = input.next().charAt(0);
				if (check == 'Y' || check == 'y')
				{
					break L1;
					
				}else if(check == 'N' || check == 'n'){
					
					break L4;
					
				}else{
					System.out.println("Wront Input/Try Again....");
				}
				
			}while(true);
		   }while(true);

	}
	public static void main(String args[]){
	Scanner input=new Scanner(System.in);
	L1:do{
		clearConsole();
		System.out.println("\t\t\t\t\t __   ______             __");
			System.out.println("\t\t\t\t\t|  \\ /      \\           |  \\");
			System.out.println("\t\t\t\t\t \\$$|  $$$$$$\\  ______  | $$  _______");
			System.out.println("\t\t\t\t\t|  \\| $$   \\$$ |      \\ | $$ /       \\");
			System.out.println("\t\t\t\t\t| $$| $$        \\$$$$$$\\| $$|  $$$$$$$");
			System.out.println("\t\t\t\t\t| $$| $$   __  /      $$| $$| $$");
			System.out.println("\t\t\t\t\t| $$| $$/  \\|  $$$$$$$| $$| $$_");
			System.out.println("\t\t\t\t\t| $$ \\$$    $$ \\$$    $$| $$ \\$$     \\");
			System.out.println("\t\t\t\t\t \\$$  \\$$$$$$   \\$$$$$$$ \\$$  \\$$$$$$$");
			System.out.println("\n");

			System.out.println("  _   _                       _                       _____                                          _");
			System.out.println(" | \\ | |                     | |                     / ____|                                        | |");
			System.out.println(" |  \\| |  _   _   _ __ ___   | |__     ___   _ __   | |        ___    _ __   __    __   ___   _ __  | |_    ___   _ __");
			System.out.println(" | . ' | | | | | | '_ ' _  \\ | '_ \\   / _ \\ | '|  | |       / _ \\  | '_ \\  \\ \\  / /  / _ \\ | '| | _|  / _ \\ | '_|");
			System.out.println(" | |\\  | | || | | | | | | | | |) | |  _/ | |     | |___  | () | | | | |  \\ \\/ /  |  __/ | |    | |  |  __/ | | ");
			System.out.println(" || \\|  \\,| || || || |./   \\| ||      \\|  \\/  || ||   \\/    \\| ||     \\|  \\| |_|");
			System.out.println("========================================================================================================================");

		 System.out.println("\t[1] Decimal Conveter");
		 System.out.println("\t[2] Binary Conveter");
		 System.out.println("\t[3] Octal Conveter");
		 System.out.println("\t[4] HexaDecimal Conveter");
		 System.out.println("\t[5] Exit");
		 System.out.println();
		 System.out.print("Enter Option > ");
		 int op = input.nextInt();
		L2:switch(op){
			 case 1:{
				DecimalConveter();
				break;
				}
			case 2:{
				Binaryconveter();
				break;
				}
			case 3:{
				Octalconveter();
				break;
			  }
			case 4:{
				HexsaDecimalConveter();
				break;
				}
				
			case 5:
					break L1;
			default :
					InvalidOption();
			 
		 }
		}while(true);

	} 
	public static void clearConsole(){
		try{
			final String os=System.getProperty("os.name");
			if(os.contains("Windows")){
				new ProcessBuilder("cmd","/c","cls").inheritIO().start().waitFor();
			}else{
				System.out.print("\033[H\033[2J");
				System.out.flush();
			}
		}catch(final Exception e){
			e.printStackTrace();
			//Handle any exceptions.
		}
	}		
}
