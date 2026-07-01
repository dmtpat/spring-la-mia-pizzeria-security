# spring-la-mia-pizzeria-security

Abbiamo sviluppato tutte le pagine per gestire la nostra pizzeria :
- elenco pizze, 
- dettagli singola pizza, 
- creazione, 
- modifica, 
- cancellazione, 
- offerte speciali, 
- ingredienti

…ma vogliamo che chiunque possa effettuare queste operazioni? **Sicuramente no!**


Quindi inseriamo __l’autenticazione__ in modo che solo gli utenti registrati possano accedere a queste pagine.

### Creiamo le entity necessarie e popoliamo a mano i dati degli utenti nel database.

Sono previsti due ruoli : 
- **USER**
- **ADMIN**

Chi avrà assegnato come ruolo:
- **USER** potrà accedere solo alla pagina index e a quella di dettaglio.
- **ADMIN** potrà fare tutto.
