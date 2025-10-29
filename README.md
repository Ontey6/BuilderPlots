# 📘 Bau-System Konzept

## 🔹 Grundidee

Jeder Spieler kann mit dem Befehl /bau seinen eigenen Bau-Serverbereich betreten.

Beim ersten Benutzen wird automatisch eine neue Bauwelt für den Spieler erstellt:

Die Grundlage ist eine Kopie der Welt bau.

Der Name der neuen Welt lautet exakt wie der Spielername.

Der Besitzer hat in seinem Bau-Plot Operatorrechte (OP) und kann alles bearbeiten.

Nur der Besitzer darf standardmäßig bauen.

## 🔹 Befehle

### /bau | /bau tp

Teleportiert dich in deine Bauwelt.

Falls du noch keine hast, wird sie automatisch erstellt (aus Vorlage bau).

### /bau add \<name>

Fügt ein Mitglied zu deinem Bau hinzu;
gibt einem anderen Spieler Zugriff auf deine Bauwelt.

Der hinzugefügte Spieler darf mit /bau tp \<dein name> beitreten.

### /bau remove \<name>

Entfernt ein Mitglied von deinem Bau;
nimmt einem Mitglied den Zugriff von deiner Bauwelt.

Der hinzugefügte Spieler darf nicht mehr mit /bau tp \<dein name> beitreten.

### /bau tp \<name>

Teleportiert dich in den Bau von <name>, falls du dort Mitglied bist.

## 🔹 Rechte & Schutz

Besitzer = Vollzugriff in seiner Bauwelt.

Nur Mitglieder dürfen zusätzlich bauen.

Kein anderer Spieler ohne Freigabe kann etwas verändern.