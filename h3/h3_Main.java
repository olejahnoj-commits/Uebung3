package h3;

public class h3_Main {

	public static void main(String[] args) {

			/* Die int-Variable max: Gibt an, wie viele Personen maximal einen Fixplatz erhalten dürfen.
			• Die int-Variable fix: Gibt an, wie viele Personen bereits einen Fixplatz für die Veranstaltung erhalten haben.
			• Die int-Variable wartend: Gibt an, wie viele Personen sich noch auf der Warteliste für
			einen Fixplatz befinden.
			• Die boolean-Variablen istVoll: Ist auf den Wert true zu setzen, falls keine weiteren
			Fixplätze mehr vergeben werden können. Ansonsten hat sie den Wert false. */

			    int max = 30;
			    int fix = 25;
			    int wartend = 10;
			    boolean istVoll;

			    /* Sind noch Fixplätze frei und noch Personen auf der Warteliste, so wird so vielen Personen
			ein Fixplatz zugewiesen, bis entweder keine Fixplätze mehr frei sind oder keine Personen
			mehr auf der Warteliste stehen.*/

			    while (fix < max && wartend > 0) {
			        fix++;
			        wartend--;
			    }

			    /* • Am Ende des Programms müssen die Werte von fix, wartend und istVoll den Gegebenheiten angepasst sein. Haben beispielsweise keine weiteren Personen einen Fixplatz
			    erhalten, so entspricht der Wert von fix weiterhin seinem Startwert.*/
			    

			    istVoll = (fix >= max);
			    
			    System.out.println("Fixplätze vergeben: " + fix);
			    System.out.println("Personen auf Warteliste: " + wartend);
			    System.out.println("Ist die Veranstaltung voll?: " + istVoll);
			}
	}
