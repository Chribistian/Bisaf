package h2;

public class H2_main {

	public static void main(String [] args) {
		
		//Schaltjahre
		int jahr;
		boolean schalt;
		//example values
		jahr = 200; schalt = false;
		
		if (jahr % 4 == 0) {
			if (jahr % 100 != 0) {
					schalt = true;
				}else{ 
					schalt = false;
						}
			if (jahr % 400 == 0) {
				schalt = true;
				}
		}else{
			schalt = false;
			}
		
//		System.out.println("Es ist "+schalt+", dass das Jahr "+ jahr + " ein Schaltjahr ist.");
		}
	}	
