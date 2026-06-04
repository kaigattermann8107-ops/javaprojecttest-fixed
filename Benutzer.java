public class Benutzer {
    private String username;
    private String password;

    //Datenpaket als Value
    public Benutzer(String username, String password) {
        this.username = username;   
        // Steht zwar schon in der HashMap, aber sinnvoll zur Identifikation, um das Datenpaket für andere Methoden zu verwenden
        this.password = password;
    }

    //Datenextraktion aus Paket Benutzer
    public String getUsername() { return username; }
    public String getPassword() { return password; }
}