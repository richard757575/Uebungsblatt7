package h2;

import java.util.Arrays;

//prints wegmachen und die methoden in main damit die ausgeführt werden-> abgabe/test bereitmachen HABE SCHON MIT GEMINI GETESTET
public class H2_main {
	public static void main(String[] args) {

		int[] a = { 2, 7, 1, 9 };
		int[] b = { 2, 7, 1, 9 };
		int start = 3;
		int end = 2;

		change(a, b, start, end);
	}
	// methoden aus anderen klassen mit punktoperator klasse.methoden(attribute und
	// sowas genau so)
	// man musste nachlesen wie das array package heißt und was die methoden machen
	// wie die funktionieren
	// zb copyOfRange() da muss man aufpassen der anfangsindex ist inklusiv aber der
	// endindex nicht zb da muss man aufpassen und das wirklich lesen bzw chat
	// fragen

	// alle fälle testen also von end start usw das mit tabelle
	// equals statt compare???
	// was soll zurückgegeben werden wenn keiner der fälle stimmt?oder dann methode
	// abbrechen?

	public static int[] change(int[] a, int[] b, int start, int end) {
		int[] c = {};

		if (end > start && Arrays.compare(a, b) != 0) {
			c = Arrays.copyOfRange(a, 0, a.length);
		}

		if (end > start && Arrays.compare(a, b) == 0) {
			int[] sortedA = Arrays.copyOfRange(a, 0, a.length);
			Arrays.sort(sortedA);
			c = Arrays.copyOfRange(sortedA, start, end); //bei copyOfRange ist zb die Zelle end nicht mehr dabei!aber start schon

		}

		return c;
	}

}
