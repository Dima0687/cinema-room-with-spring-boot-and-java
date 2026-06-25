<div align=center>

# Cinema Room Service  
</div>

<p align=center>  
  <img src="./cinema_room_service.png" style="align: center; width: 300px">  
</p>

#   
<details>  
<summary>German</summary>

###

Dieses Projekt ist ein interaktiver und robuster Kino-Sitzplatz-Reservierungsservice, entwickelt mit modernem **Java** und **Spring Boot**. Es stellt eine RESTful-API bereit, die es ermöglicht, Sitzplatzpläne dynamisch abzurufen, Ticketkäufe sicher abzuwickeln, Tickets zu stornieren und sensible Management-Statistiken passwortgeschützt bereitzustellen. Mein Fokus lag auf einer sauberen Schichtenarchitektur, Thread-Sicherheit bei konkurrierenden Zugriffen und einem zentralisierten Fehler-Handling.

<div align=center>

# Features & Highlights  
</div>

* ***Spring Boot REST API:** Bereitstellung von strukturierten und intuitiven HTTP-Endpunkten für die Platzübersicht (`/seats`), den Ticketkauf (`/purchase`), die Ticketrückgabe (`/return`) sowie betriebswirtschaftliche Auswertungen (`/stats`).*

* ***Separation of Concerns (Service-Layer):** Konsequente Auslagerung der gesamten Business-Logik und des Zustand-Managements in eine zentrale `@Service`-Klasse (`CinemaService`).*

* ***Zentrales Fehler-Handling via `@RestControllerAdvice`:** Nutzung eines globalen Exception-Handlers zur automatischen Abfangung von Business-Fehlern (z. B. `CinemaException`, `PasswordException`). Dies eliminiert unsaubere Try-Catch-Blöcke oder manuelle `ResponseEntity`-Verschachtelungen im Controller und sorgt für konsistente JSON-Fehlermeldungen.*

* ***Multi-Threading & Thread-Safety:** Absicherung des Ticketkontingents und der Ticket-Map gegen Race Conditions bei gleichzeitigen Kundenanfragen. Durch den Einsatz von thread-sicheren Datenstrukturen (`ConcurrentHashMap`) und gezielter Block-Synchronisation bleibt der Buchungsprozess jederzeit konsistent.*

* ***Dynamische Sitzplatzverwaltung & Sortierung:** Automatisches Berechnen von Ticketpreisen basierend auf der Sitzreihe sowie dynamisches Wiedereinsortieren stornierter Plätze mittels Java-Comparatoren, um den Raumplan stets strukturiert zu halten.*

<div align=center>

# App Nutzung & Starten
</div>

***Das System läuft als eigenständiger Web-Service auf Basis von Spring Boot. Die Kommunikation erfolgt über Standard-HTTP-Protokolle.***

1. **Sitzplätze abrufen:**
   *Führe einen `GET`-Request auf `/seats` aus, um das aktuelle Kinolayout sowie alle noch verfügbaren Plätze inklusive ihrer Preise zu erhalten.*

2. **Ticket kaufen:** 
   *Sende einen `POST`-Request auf `/purchase` mit den gewünschten Koordinaten im JSON-Format. Bei Erfolg erhältst du eine eindeutige Buchungs-UUID (Token) und dein Ticket.*  
   **Beispiel-Request:**  
   ```json 
   { 
     "row": 3,  
     "column": 5  
   }
   ```

3. **Ticket zurückgeben:**  
   *Sende einen POST-Request auf `/return` mit der beim Kauf erhaltenen `UUID`, um den Sitzplatz wieder freizugeben und das Ticket zu stornieren.*

4. **Management-Statistiken einsehen:**  
   *Ein GET-Request auf `/stats` liefert Kennzahlen zu Einnahmen sowie freien und verkauften Plätzen. Dieser Endpunkt ist geschützt und erfordert die Übergabe des korrekten Passworts als Query-Parameter (z. B. `/stats?password=super_secret`).*

<div align=center>

# Installation & Bauen
</div>

* **Repository klonen:**
  ```Bash  
  git clone git@github.com:Dima0687/cinema-room-with-spring-boot-and-java.git
  ```

* **Projekt starten & nutzen über die IDE (Empfohlen: IntelliJ IDEA):**  
  1. Öffne IntelliJ IDEA und wähle **Open**.  
  2. Navigiere zum geklonten Ordner, wähle die build.gradle.kts aus und öffne sie als Projekt. Warte, bis der automatische Gradle-Sync abgeschlossen ist.  
  3. Stelle sicher, dass dein Projekt-SDK in den Einstellungen auf die passende Java-Version (Java 25) eingestellt ist.  
  4. Navigiere zur Hauptklasse de.eisner.cinemaroomrestservicewithjava.CinemaRoomRestServiceWithJavaApplication und klicke auf den grünen **Play-Button**, um die Spring Boot Anwendung zu starten.  
  5. Der Server fährt nun hoch und ist standardmäßig lokal unter `http://localhost:8080` erreichbar. Du kannst die Endpunkte über deinen Browser, Postman oder cURL testen.

<div align=center>

# Fazit
</div>

Dieses Projekt bot eine fantastische Gelegenheit, das eigene Wissen rund um moderne Software-Architekturen aufzufrischen und zu vertiefen. Die größte Erkenntnis war erneut die enorme Nützlichkeit einer Service-Klasse, die den Zustand verwaltet und die Controller wunderbar sauber hält. Die Arbeit mit `@RestControllerAdvice` hat mir wieder einmal gezeigt, wie professionelles Exception-Handling den Code im Handumdrehen aufräumt. Es war ein durchweg motivierendes Projekt, das mir vor Augen geführt hat, wie gerne und effizient ich mit Spring Boot robuste Web-Services realisiere.

</details>


<details open>
<summary>English</summary>

###

This project is an interactive and robust movie theater seat reservation service, developed using modern **Java** and **Spring Boot**. It provides a RESTful API that enables users to dynamically retrieve seating charts, securely process ticket purchases, cancel tickets, and access sensitive management statistics via a password-protected interface. My focus was on a clean layered architecture, thread safety for concurrent access, and centralized error handling.

<div align=center>

# Features & Highlights  
</div>

* ***Spring Boot REST API:** Provides structured and intuitive HTTP endpoints for the seat overview (`/seats`), ticket purchase (`/purchase`), ticket returns (`/return`), and business analytics (`/stats`).*

* ***Separation of Concerns (Service Layer):** Consistent extraction of all business logic and state management into a central `@Service` class (`CinemaService`).*

* ***Centralized error handling via `@RestControllerAdvice`:** Use of a global exception handler to automatically catch business errors (e.g., `CinemaException`, `PasswordException`). This eliminates messy try-catch blocks or manual `ResponseEntity` nesting in the controller and ensures consistent JSON error messages.*

* ***Multi-Threading & Thread Safety:** Protecting the ticket quota and ticket map against race conditions during simultaneous customer requests. By using thread-safe data structures (`ConcurrentHashMap`) and targeted block synchronization, the booking process remains consistent at all times.*

* ***Dynamic Seat Management & Sorting:** Automatic calculation of ticket prices based on the seat row, as well as dynamic re-sorting of canceled seats using Java comparators to ensure the seating plan remains organized at all times.*

<div align=center>

# Using and Launching the App
</div>

***The system runs as a standalone web service based on Spring Boot. Communication takes place via standard HTTP protocols.***

1. **Retrieve Seats:**
   *Send a `GET` request to `/seats` to retrieve the current theater layout and all available seats, including their prices.*

2. **Buy a ticket:** 
   *Send a `POST` request to `/purchase` with the desired coordinates in JSON format. If successful, you will receive a unique booking UUID (token) and your ticket.*  
   **Example request:**  
   ```json 
   { 
     "row": 3,  
     "column": 5  
   }
   ```

3. **Return a ticket:**  
   *Send a POST request to `/return` with the `UUID` received at the time of purchase to release the seat and cancel the ticket.*

4. **View management statistics:**  
   *A GET request to `/stats` returns metrics on revenue as well as available and sold seats. This endpoint is protected and requires the correct password to be passed as a query parameter (e.g., `/stats?password=super_secret`).*

<div align=center>

# Installation & Building
</div>

* **Clone the repository:**
  ```Bash  
  git clone git@github.com:Dima0687/cinema-room-with-spring-boot-and-java.git
  ```

* **Start and use the project via the IDE (Recommended: IntelliJ IDEA):**  
  1. Open IntelliJ IDEA and select **Open**.  
  2. Navigate to the cloned folder, select `build.gradle.kts`, and open it as a project. Wait until the automatic Gradle sync is complete.  
  3. Make sure your project SDK is set to the correct Java version (Java 25) in the settings.  
  4. Navigate to the main class `de.eisner.cinemaroomrestservicewithjava.CinemaRoomRestServiceWithJavaApplication` and click the green **Play button** to start the Spring Boot application.  
  5. The server will now start up and is accessible locally at `http://localhost:8080` by default. You can test the endpoints using your browser, Postman, or cURL.

<div align=center>

# Conclusion
</div>

This project offered a fantastic opportunity to refresh and deepen my knowledge of modern software architectures. The biggest takeaway was, once again, the enormous usefulness of a service class that manages state and keeps the controllers wonderfully clean. Working with `@RestControllerAdvice` has shown me once again how professional exception handling can clean up code in no time. It was a thoroughly motivating project that reminded me just how much I enjoy building robust web services with Spring Boot—and how efficiently I can do so.

</details>