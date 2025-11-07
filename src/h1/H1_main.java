package h1;

public class H1_main {
	
	public static void main(String [] args) {
	
		
		//Variablen vom Ue-Blatt
		double guthaben, monEingang;
		int rating;
		boolean warhnhinweis, negativ;
		double betragVomGuthaben = 0;
		
		
		//Beispielwerte
		guthaben=100; monEingang = 200; rating=-2;
		
		//first
		if (guthaben < 0) {
			negativ = true;
		}else{negativ = false;
		}		
		//second
		if (guthaben > 0) {
			rating += 3;
		}
		//third
		if (guthaben == 0) {
			rating += 2;
		}
		
		//fourt
		if (guthaben < 0) 
			//definiere den Betrag umstaendlich
			betragVomGuthaben = guthaben + 2*(-guthaben);
			if (monEingang >= betragVomGuthaben){
				rating += 1;
			}else{ rating -= 1;
			}
			
	//		System.out.println(rating);
		}
		
	}


