package h1;

public class h1_Main {

	public static void main(String[] args) {
		
	    double guthaben = -100;
	      double monEingang = 200;
	    int rating = -2;
	    boolean Warnhinweis = false;
	    boolean negativ;

	    /* Ist der Wert von guthaben echt kleiner als 0, so muss der Wert von negativ auf true
	gesetzt werden, sonst auf false.*/
	    if (guthaben < 0) {
	        negativ = true;
	    } else {
	        negativ = false;
	    }

	    /*
	• Ist der Wert von guthaben echt größer als 0, so wird auf den Startwert von rating der
	Wert 3 addiert. */
	    if (guthaben > 0) {
	        rating = rating + 3;
	    }

	    /*
	• Ist der Wert von guthaben gleich 0, so wird auf den Startwert von rating der Wert 2
	addiert. */
	    if (guthaben == 0) {
	        rating = rating + 2;
	    }

	    /*
	• Ist der Wert von guthaben echt kleiner als 0, und der Wert von monEingang im Betrag
	größer als oder gleich dem Betrag des Wertes von guthaben, so wird auf den Startwert
	von rating der Wert 1 addiert. */
	    if (guthaben < 0) {
	    	if	(monEingang >= (-guthaben)) {
	        rating = rating + 1;
	        }
	    }

	    /*
	• Ist der Wert von guthaben echt kleiner als 0, und ist der Wert von monEingang im Betrag
	kleiner als der Betrag des Wertes von guthaben, so wird vom Startwert von rating der
	Wert 1 subtrahiert. */
	    
	    if (guthaben < 0) {
	    	if (monEingang < (-guthaben)) {
	        rating = rating - 1;
	    	}
	    }

	    /*
	• Ist der Wert von guthaben echt kleiner als 0, der Wert von monEingang im Betrag kleiner
	als der Wert von guthaben im Betrag und der Wert von rating ist negativ, dann wird
	warnhinweis auf true gesetzt, ansonsten auf false. */
	    if (guthaben < 0) {
	    	if (monEingang < (-guthaben)) {
	    		if	(rating < 0) {
	    			Warnhinweis = true;
	    		} 
	    		else {
	    			Warnhinweis = false;
	    		}
	    	}
	    }


	    System.out.print("monatl. Eingang: " + monEingang + " , Guthaben von: " + guthaben + " ergibt Rating: " + rating + "...");
	    System.out.print(" Die Variable negativ ist: " + negativ + " und der Warnhinweis ist: " + Warnhinweis);
	}

}
