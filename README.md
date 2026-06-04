# javaprojecttest-fixed

Minimal korrigierte Version des ursprünglichen `javaprojecttest` Repositories.

## Änderungen (nur 2 Fixes)

### 1. Passwort-Feld maskiert (`JPasswordField`)
```java
// Vorher (Zeile 29):
private JTextField jTextField3 = new JTextField();

// Nachher:
private JPasswordField jPasswordField3 = new JPasswordField();

// Auslesen mit:
String pass = new String(jPasswordField3.getPassword());
```
Verhindert Schulter-Spionage — Passwort wird bei der Eingabe mit `•` maskiert.

### 2. Robustes Seiten-Tracking via `enum`
```java
// Neu: Enum statt String-Vergleich
private enum Seite { LOGIN, REGISTRIEREN, KONTO, GESPERRT }
private Seite aktuelleSeite = Seite.LOGIN;

// In bLogin_ActionPerformed / bRegistrieren_ActionPerformed:
// Vorher (fehleranfällig bei Tippfehlern/Änderungen):
if (title.getText().equals("Login")) { ... }

// Nachher (typosicher, refactoring-sicher):
if (aktuelleSeite == Seite.LOGIN) { ... }
```

---

## Kompilieren & Starten

```bash
git clone https://github.com/kaigattermann8107-ops/javaprojecttest-fixed.git
cd javaprojecttest-fixed
javac *.java
java LoginAutomat
```

## Standard-Zugang

| Benutzername | Passwort |
|--------------|----------|
| `admin`      | `geheim123` |

---

## Struktur

```
javaprojecttest-fixed/
├── Benutzer.java              // Unverändert (Datenklasse)
├── BenutzerVerwaltung.java    // Unverändert (HashMap + Plaintext-PW)
├── LoginAutomat.java          // 2 Fixes: JPasswordField + Seite-Enum
└── README.md                  // Diese Datei
```

---

## Hinweis

Dies ist eine **minimal korrigierte Version** des Originals — keine Architektur-Änderungen, keine neuen Dependencies, keine Build-Tools. Nur die zwei Sicherheits-/Robustheits-Fixes.

Für eine vollständige Neuimplementierung mit BCrypt, MVC, Tests, Maven etc. siehe: [login-automat](https://github.com/kaigattermann8107-ops/login-automat)