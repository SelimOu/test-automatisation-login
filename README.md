Selenium Java login test (JUnit)

Pré-requis:
- Java 11+
- Maven
- Google Chrome installé

Exécution:
Ouvrez PowerShell dans le répertoire du projet (contenant le `pom.xml`) puis lancez:

```powershell
mvn test
```

Notes:
- Ce projet utilise Selenium Manager (fourni avec Selenium >= 4.6) pour gérer automatiquement le driver Chrome.
- Les pages de test sont des fichiers locaux dans `src/test/resources/web/` (login.html et home.html).
