# Proiect POO - Sistem de Management Servere si Alerte
## Descriere Generala
Am implementat o aplicatie care simuleaza gestiunea unei infrastructuri de servere, organizarea lor in grupuri de resurse si un sistem de monitorizare care trimite alerte utilizatorilor (Admini sau Operatori). Programul citeste date din fisiere .in (comenzi pentru adaugare servere, grupuri, membri sau evenimente) si genereaza log-uri in fisiere .out.

## Design Patterns Folosite
Am ales sa folosesc urmatoarele 4 design pattern-uri:

1. **Singleton**\
   L-am folosit in clasa Database. Mi s-a parut cea mai buna solutie pentru ca am nevoie de o singura instanta a bazei de date in tot programul, care sa retina serverele si grupurile. Astfel, ma asigur ca datele incarcate la inceput in `loadServers` si `loadGroups` sunt aceleasi cu cele folosite ulterior in loadListeners.

2. **Builder**\
   Am aplicat acest pattern in clasele `Server` si `Location`. E super util pentru ca aceste entitati au multi parametri (hostname, cores, ram, etc.), iar Builder-ul imi permite sa creez obiectul pas cu pas. De asemenea, tot aici fac si validarile: daca lipseste IP-ul sau tara, arunc o exceptie direct din metoda `build()`.

3. **Factory**\
   L-am folosit in `UserFactory` pentru a instantia obiectele de tip `User`. In loc sa am `new Admin(...)` imprastiat peste tot prin cod, am o singura metoda care primeste rolul si decide ce obiect sa creeze (Admin sau Operator). Asta ma ajuta mult la mentenanta daca mai adaug si alte tipuri de useri pe viitor.

4. **Observer**\
   Acesta a fost cel mai complex de implementat si l-am folosit pentru sistemul de alerte.

    1. **Subject:** Clasa `ResourceGroup` este subiectul care retine o lista de membri (observatori). Cand starea grupului se schimba prin `setLastAlert()`, toti membrii sunt notificati automat.

    2. **Observer:** Clasa `User` si subclasele ei (`Admin`, `Operator`) sunt observatorii. Am folosit modelul de la laborator: observatorul primeste o notificare prin `update()`, apoi interogheaza subiectul pentru a prelua datele despre alerta folosind `subject.getLastAlert()`.

## Principii OOP si Concepte folosite
### Mostenire si Polimorfism
Clasele `Admin` si `Operator` mostenesc `User`. Folosesc polimorfismul in `ResourceGroup.notifyMembers()`, unde apelez `user.update()` fara sa ma intereseze daca in spate e un Admin sau un Operator; fiecare reactioneaza in felul lui (Adminul vede mai multe detalii tehnice).

### Error Handling
Am creat exceptii custom (`LocationException`, `UserException`, `MissingIpAddressException`) pentru a trata cazurile de date invalide sau campuri lipsa. Folosesc blocuri `try-catch` in `Main` pentru a scrie mesajele de eroare in fisierele .out, astfel incat programul sa nu crape daca o linie din fisier e gresita.

### Incapsulare
Toate campurile claselor sunt `private` sau `protected`, iar accesul la ele se face prin `getteri` si `setteri`.

### Coding Style
Am incercat sa dau nume intuitive metodelor (ex: `addMemberIntoResourceGroup`, `notifyMembers`). Fiecare metoda face un singur lucru: `loadServers` doar parseaza si adauga servere, `Database` doar tine datele, etc.