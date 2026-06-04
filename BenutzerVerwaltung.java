import java.util.HashMap;

public class BenutzerVerwaltung {
    // Die HashMap speichert jetzt den Namen als Schlüssel und das Benutzer-Objekt als Wert
  private HashMap<String, Benutzer> datenbank = new HashMap<>();
 
  public BenutzerVerwaltung() {
    // Testdaten anlegen
    datenbank.put("admin", new Benutzer("admin", "geheim123"));
  }
 
  public boolean registrieren (String username, String password) {
    if (datenbank.containsKey(username)) {
      return false;
    };
    datenbank.put(username, new Benutzer(username, password)); 
    // Datenpaket vom Username ist vom Datentyp 'Benutzer'
    return true;
   
    // end of if-else
  } 
    
    // Diese Methode übernimmt die Prüfung
  public boolean pruefen(String username, String password) {
    if (datenbank.containsKey(username)) {
      Benutzer b = datenbank.get(username);
      return b.getPassword().equals(password);
    }
    return false;
  }
}