package h2;

public class h2_Main {
	
	public static void main(String[] args) {
		
		int jahr = 400;
		boolean schalt = false;

		/* 
		Ein Jahr ist ein Schaltjahr, falls die Jahreszahl durch 4 teilbar ist, außer,
		es ist ein Jahr, das durch 100 teilbar ist. Ausnahmen sind in diesem Fall aber wiederum
		Jahre, die durch 400 teilbar sind: das sind dann wieder Schaltjahre
		*/

		if (jahr % 400 == 0) {
            schalt = true;
        } else if (jahr % 100 == 0) {
            schalt = false;
        } else if (jahr % 4 == 0) {
            schalt = true;
        } else {
            schalt = false;
        }

		System.out.println("Ist das Jahr " + jahr + " ein Schaltjahr? " + schalt);

		}

}
