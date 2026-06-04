import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
import java.util.Scanner;

enum Zustand { 
     BEREIT, FEHLVERSUCH_1, FEHLVERSUCH_2, EINGELOGGT, GESPERRT 
}

/**
 * Speichert die aktuelle Seite/Ansicht, damit nicht auf title.getText() 
 * verglichen werden muss (fragil bei Tippfehlern/Änderungen).
 */
enum Seite {
    LOGIN, REGISTRIEREN, KONTO, GESPERRT
}

/**
 * Description
 * @version 1.1 from 04/06/2026
 * @author 
 */
public class LoginAutomat extends JFrame {
  // start attributes
  private Zustand aktuellerZustand = Zustand.BEREIT;
  private BenutzerVerwaltung verwaltung = new BenutzerVerwaltung();
  // Seite-Tracking statt title.getText()-Vergleich
  private Seite aktuelleSeite = Seite.LOGIN;
 
  private JLabel title = new JLabel();
  private JLabel lAutomatenzustand = new JLabel();
  private JButton bLogin = new JButton();
  private JButton bRegistrieren = new JButton();
  private JTextField jTextField2 = new JTextField();
  // FIX: JPasswordField für Passwort-Eingabe (maskiert)
  private JPasswordField jPasswordField3 = new JPasswordField();
  private JLabel lBenutzername = new JLabel();
  private JLabel lPasswort = new JLabel();
  private JTextField statusWindow = new JTextField();
  private JButton bAbmelden = new JButton();
  private JTextField deaStatus = new JTextField();
  private JTextField jTextField1 = new JTextField();
  // end attributes
 
  public LoginAutomat() { 
    // Frame init
    super();
    setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    int frameWidth = 600;
    int frameHeight = 700;
    setSize(frameWidth, frameHeight);
    Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
    int x = (d.width - getSize().width) / 2;
    int y = (d.height - getSize().height) / 2;
    setLocation(x, y);
    setTitle("LoginAutomat");
    setResizable(false);
    Container cp = getContentPane();
    cp.setLayout(null);
    // start components
   
    title.setBounds(16, 80, 448, 90);
    title.setText("Text");
    title.setFont(new Font("Dialog", Font.BOLD, 60));
    cp.add(title);
    lAutomatenzustand.setBounds(16, 16, 311, 44);
    lAutomatenzustand.setText("Automatenzustand");
    lAutomatenzustand.setFont(new Font("Dialog", Font.BOLD, 25));
    cp.add(lAutomatenzustand);
    bLogin.setBounds(352, 488, 216, 56);
    bLogin.setText("Login");
    bLogin.setMargin(new Insets(2, 2, 2, 2));
    bLogin.addActionListener(new ActionListener() { 
      public void actionPerformed(ActionEvent evt) { 
        bLogin_ActionPerformed(evt);
      }
    });
    bLogin.setFont(new Font("Dialog", Font.BOLD, 30));
    cp.add(bLogin);
    bRegistrieren.setBounds(8, 488, 328, 56);
    bRegistrieren.setText("Registrieren");
    bRegistrieren.setMargin(new Insets(2, 2, 2, 2));
    bRegistrieren.addActionListener(new ActionListener() { 
      public void actionPerformed(ActionEvent evt) { 
        bRegistrieren_ActionPerformed(evt);
      }
    });
    bRegistrieren.setFont(new Font("Dialog", Font.BOLD, 30));
    cp.add(bRegistrieren);
    jTextField2.setBounds(8, 304, 560, 48);
    jTextField2.setFont(new Font("Dialog", Font.PLAIN, 30));
    cp.add(jTextField2);
    jPasswordField3.setBounds(8, 408, 560, 48);
    jPasswordField3.setFont(new Font("Dialog", Font.PLAIN, 30));
    cp.add(jPasswordField3);
    lBenutzername.setBounds(8, 248, 240, 52);
    lBenutzername.setText("Benutzername");
    lBenutzername.setFont(new Font("Dialog", Font.BOLD, 30));
    cp.add(lBenutzername);
    lPasswort.setBounds(8, 360, 240, 44);
    lPasswort.setText("Passwort");
    lPasswort.setFont(new Font("Dialog", Font.BOLD, 30));
    cp.add(lPasswort);
    statusWindow.setBounds(8, 184, 560, 40);
    statusWindow.setEditable(false);
    statusWindow.setBackground(Color.WHITE);
    statusWindow.setFocusable(false);
    statusWindow.setFont(new Font("Dialog", Font.PLAIN, 20));
    cp.add(statusWindow);
    bAbmelden.setBounds(344, 240, 224, 56);
    bAbmelden.setText("Abmelden");
    bAbmelden.setMargin(new Insets(2, 2, 2, 2));
    bAbmelden.addActionListener(new ActionListener() { 
      public void actionPerformed(ActionEvent evt) { 
        bAbmelden_ActionPerformed(evt);
      }
    });
    bAbmelden.setVisible(false);
    bAbmelden.setFont(new Font("Dialog", Font.BOLD, 30));
    cp.add(bAbmelden);
    jTextField1.setBounds(288, 16, 280, 40);
    jTextField1.setEditable(false);
    jTextField1.setFocusable(false);
    jTextField1.setText(this.getAktuellerZustand().name());
    jTextField1.setFont(new Font("Dialog", Font.PLAIN, 30));
    cp.add(jTextField1);
    // end components
   
    setVisible(true);
  } // end of public LoginAutomat
 
  // start methods
 
  public static void main(String[] args) {
    LoginAutomat manager = new LoginAutomat();
    Scanner eingabe = new Scanner(System.in);
    int powerstate = 1;
    //int mode = 2;
   
    manager.loginPage();
 
  }// end of main
 
 
  public boolean registrierenAusfuehren(String username, String password) {
    if (jTextField2.getText().isBlank() || new String(jPasswordField3.getPassword()).isBlank()) {
      statusWindow.setText("Bitte Daten eingeben!");
      statusWindow.setBackground(Color.RED);
      return false;
    } // end of if
    if (verwaltung.registrieren(username, password)) {
      statusWindow.setText("Registrierung erfolgreich, Sie koennen sich nun anmelden");
      statusWindow.setBackground(Color.GREEN);
      loginPage();
      return true;
    } else {
      statusWindow.setText("Benutzername bereits vorhanden!");
      statusWindow.setBackground(Color.RED);
      return false;
    }
  }
 
 
  // Eingabe Benutzer in Eingabe Logik Automat Uebersetzer
  public void loginAusfuehren(String username, String password) {
    if (jTextField2.getText().isBlank() || new String(jPasswordField3.getPassword()).isBlank()) {
      statusWindow.setText("Bitte Daten eingeben!");
      statusWindow.setBackground(Color.RED);
    } else if (verwaltung.pruefen(username, password)) {
      verarbeiteEingabe('k');
    } else {
      verarbeiteEingabe('f');
    }
  }
 
  public void abmeldungAusfuehren() {
    verarbeiteEingabe('f');
  }
 
 
  //  DEA Logik - Eingabe -> entspr. Zustandsaenderung
  private void verarbeiteEingabe(char signal) {
   
    switch (this.aktuellerZustand) {
      case BEREIT:
        if (signal == 'k') aktuellerZustand = Zustand.EINGELOGGT;
        else if (signal == 'f') aktuellerZustand = Zustand.FEHLVERSUCH_1;
        break;
      case FEHLVERSUCH_1:
        if (signal == 'k') aktuellerZustand = Zustand.EINGELOGGT;
        else if (signal == 'f') aktuellerZustand = Zustand.FEHLVERSUCH_2;
        break;
      case FEHLVERSUCH_2:
        if (signal == 'k') aktuellerZustand = Zustand.EINGELOGGT;
        else if (signal == 'f') aktuellerZustand = Zustand.GESPERRT;
        break;
      case EINGELOGGT:
        if (signal == 'f') aktuellerZustand = Zustand.BEREIT; 
        break;
      case GESPERRT:
        break;
    }
    jTextField1.setText(aktuellerZustand.name());
  }
 
  public Zustand getAktuellerZustand() 
  { return this.aktuellerZustand; }
 
 
   
  public void kontoPage() {
    title.setText("Konto");
    statusWindow.setBackground(Color.GREEN);
    statusWindow.setText("Sie wurden erfolgreich eingeloggt!");
    bAbmelden.setVisible(true);
    lBenutzername.setVisible(false);
    lPasswort.setVisible(false);
    jTextField2.setVisible(false);
    jPasswordField3.setVisible(false);
    bLogin.setVisible(false);
    bRegistrieren.setVisible(false);
    aktuelleSeite = Seite.KONTO;
  }
  public void loginPage() {
    title.setText("Login");
    if (statusWindow.getText().equals("Registrierung erfolgreich, Sie koennen sich nun anmelden")) {
     
    } else {
      statusWindow.setBackground(Color.GREEN);
      statusWindow.setText("Geben Sie Ihre Daten ein, um sich anzumelden");
    } // end of if-else
    bAbmelden.setVisible(false);
    lBenutzername.setVisible(true);
    lPasswort.setVisible(true);
    jTextField2.setVisible(true);
    jPasswordField3.setVisible(true);
    bLogin.setVisible(true);
    bLogin.setText("Login");
    bLogin.setFont(new Font("Dialog", Font.BOLD, 30));
    bRegistrieren.setVisible(true);
    bRegistrieren.setText("Neu hier? Jetzt registrieren!");
    bRegistrieren.setFont(new Font("Dialog", Font.BOLD, 20));
    aktuelleSeite = Seite.LOGIN;
  }
 
  public void registrierenPage() {
    title.setText("Registrieren");
    statusWindow.setBackground(Color.GREEN);
    statusWindow.setText("Geben Sie Ihre Daten ein, um sich zu registrieren");
    bAbmelden.setVisible(false);
    lBenutzername.setVisible(true);
    lPasswort.setVisible(true);
    jTextField2.setVisible(true);
    jPasswordField3.setVisible(true);
    bLogin.setVisible(true);
    bLogin.setText("Zum Login");
    bLogin.setFont(new Font("Dialog", Font.BOLD, 20));
    bRegistrieren.setVisible(true);
    bRegistrieren.setText("Registrieren");
    bRegistrieren.setFont(new Font("Dialog", Font.BOLD, 30));
    aktuelleSeite = Seite.REGISTRIEREN;
  } 
 
  public void blockedPage() {
    statusWindow.setBackground(Color.RED);
    statusWindow.setText("Zu viele Fehlversuche - GESPERRT");
    title.setText("GESPERRT");
    bAbmelden.setVisible(false);
    lBenutzername.setVisible(false);
    lPasswort.setVisible(false);
    jTextField2.setVisible(false);
    jPasswordField3.setVisible(false);
    bLogin.setVisible(false);
    bRegistrieren.setVisible(false);
    aktuelleSeite = Seite.GESPERRT;
  }
 
 
  public void bLogin_ActionPerformed(ActionEvent evt) {
    // TODO add your code here
    // FIX: Verwende aktuelleSeite statt title.getText().equals(...)
    if (aktuelleSeite == Seite.LOGIN) {
      String user = jTextField2.getText();
      // FIX: Passwort aus JPasswordField lesen
      String pass = new String(jPasswordField3.getPassword());
     
      loginAusfuehren(user, pass);
     
      if (aktuellerZustand == Zustand.EINGELOGGT) {
        kontoPage();
      } else if (aktuellerZustand == Zustand.FEHLVERSUCH_1 || aktuellerZustand == Zustand.FEHLVERSUCH_2) {
        statusWindow.setBackground(Color.RED);
        statusWindow.setText("Benutzername oder Passwort FALSCH");
      } else if (aktuellerZustand == Zustand.GESPERRT) {
        blockedPage();
      }
    } else {
      loginPage();
    } // end of if-else {
   
   
  } // end of bLogin_ActionPerformed
 
   
  public void bRegistrieren_ActionPerformed(ActionEvent evt) {
    // TODO add your code here
    String user = jTextField2.getText();
    String pass = new String(jPasswordField3.getPassword());
    // FIX: Verwende aktuelleSeite statt title.getText().equals(...)
    if (aktuelleSeite == Seite.REGISTRIEREN) {
      registrierenAusfuehren(user, pass);
    } else if (aktuelleSeite == Seite.LOGIN) {
      registrierenPage();
    } // end of if
    // end of if
   
   
  } // end of bRegistrieren_ActionPerformed
   
  public void bAbmelden_ActionPerformed(ActionEvent evt) {
    // TODO add your code here
    abmeldungAusfuehren();
    loginPage();
  } // end of bAbmelden_ActionPerformed
 
// end methods
} // end of class LoginAutomat2