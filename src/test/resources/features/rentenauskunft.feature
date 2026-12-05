# language: de
Funktionalität: Rentenauskunft im Webportal
  Als Rentnerin oder Rentner
  möchte ich meine Rentennummer eingeben
  damit ich meinen monatlichen Auszahlungsbetrag sehe.

  Grundlage:
    Angenommen ich bin auf der Startseite der Rentenauskunft

  Szenario: Auszahlungsbetrag zu einer gültigen Rentennummer
    Wenn ich die Rentennummer "R-100234" abfrage
    Dann sehe ich den Namen "Erika Mustermann"
    Und sehe ich den Auszahlungsbetrag "1.245,80 €"

  Szenariogrundriss: Fehlermeldung bei ungültiger oder unbekannter Rentennummer
    Wenn ich die Rentennummer "<nummer>" abfrage
    Dann erscheint die Meldung "<meldung>"

    Beispiele:
      | nummer   | meldung                     |
      | ABC      | Ungültiges Format           |
      | R-12     | Ungültiges Format           |
      | R-000000 | Rentennummer nicht gefunden |
