package h3;

public class Mensch {

	String name = "Richard";
	int gebJahr = 0;
	int alter = 0;

	public void setName(String eingabeName) {
		name = eingabeName;
	}

	public void setGebJahr(int eingabeGebJahr) {
		if (String.valueOf(eingabeGebJahr).length() == 4) { // hier diese doppelten punktopeeratoren und sowas
			gebJahr = eingabeGebJahr; // nur immer checken mit den datentypen das das passt
		} // man macht String. also die methode wo das rauskommt dann valueOf das
		// speichert das als string aber und dann .length macht aus dem string einen int
	} // also die anzahl der digits

	public void setAlter() { // bedenken da steht: NUR unter berücksichtigung  des vierstelligen geburtsjahrs->wenn man denkt bei setgebjahr ist das ja schon das ist falsch es kann ja sein das erst setAlter dann setGebjahr gemacht wird dann muss man eben in setalter nochmal testen!
		if (String.valueOf(gebJahr).length() == 4) {
		alter = 2025 - gebJahr; // was wenn man in dem jahr noch nicht geburstag hatte dann stimmt das nicht
	}
	}

	public String getName() {
		return name;
	}

	public int getGebJahr() {
		return gebJahr;
	}

	public int getAlter() {
		return alter;
	}
}
